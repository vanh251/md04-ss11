package ra.edu.pharmacyservice;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class AlertPublisher {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public void publishAlert(AlertMessage alert) {
        try {
            // Biến Object thành chuỗi JSON
            String json = objectMapper.writeValueAsString(alert);
            // Bắn vào kênh Redis (ví dụ: pharmacy-alerts)
            stringRedisTemplate.convertAndSend(alert.getTopicListen(), json);
            System.out.println("[PHARMACY-SERVICE] Đã bắn thông báo vào kênh: " + alert.getTopicListen());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
