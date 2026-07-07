package ra.edu.pharmacyservice;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertMessage {
    private String topicListen; // Kênh muốn gửi (VD: pharmacy-alerts)
    private String type;        // Loại thông báo (VD: IMPORT)
    private String message;     // Nội dung
}