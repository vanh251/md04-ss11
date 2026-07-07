package ra.edu.pharmacyservice;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class MedicineService {

    @Autowired
    private RedissonClient redissonClient;

    @Autowired
    private ProductRepository productRepository;

    public String sellMedicine(Long id) {
        String lockKey = "lock:medicine:" + id;
        RLock lock = redissonClient.getLock(lockKey);

        try {
            boolean isLocked = lock.tryLock(3, 5, TimeUnit.SECONDS);

            if (isLocked) {
                try {
                    Product medicine = productRepository.findById(id).orElse(null);

                    if (medicine != null && medicine.getStockQuantity() > 0) {
                        medicine.setStockQuantity(medicine.getStockQuantity() - 1);
                        productRepository.save(medicine);
                        return "Thanh toán thành công thuốc: " + medicine.getName();
                    } else {
                        return "Sản phẩm đã hết hàng!";
                    }
                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            } else {
                return "Hệ thống đang bận, vui lòng thử lại sau!";
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Lý do gián đoạn, mua hàng thất bại!";
        }
    }
}