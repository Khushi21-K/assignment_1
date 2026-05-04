package com.example.inventoryapi.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationPayload {

    private Long deviceId;
    private String deviceIp;
    private String deviceDetails;
    private String message;
    private LocalDateTime triggeredAt;

    public NotificationPayload(Long deviceId, String deviceIp, String deviceDetails) {
        this.deviceId = deviceId;
        this.deviceIp = deviceIp;
        this.deviceDetails = deviceDetails;
        this.message = "⚠️ Configuration change detected for device: " + deviceIp;
        this.triggeredAt = LocalDateTime.now();
    }
}
