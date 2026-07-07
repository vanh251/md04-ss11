package ra.edu.pharmacyservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class AlertController {

    @Autowired
    private AlertPublisher alertPublisher;

    @PostMapping("/alerts")
    public ResponseEntity<String> sendAlert(@RequestBody AlertMessage alertMessage) {
        alertPublisher.publishAlert(alertMessage);
        return ResponseEntity.ok("Đã gửi thông báo đến kênh : " + alertMessage.getTopicListen());
    }
}