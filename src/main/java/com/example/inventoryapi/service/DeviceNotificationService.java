package com.example.inventoryapi.service;

import com.example.inventoryapi.entity.Device;
import com.example.inventoryapi.model.NotificationPayload;
import com.example.inventoryapi.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceNotificationService {

    @Autowired
    private DeviceRepository deviceRepository;

    // ── Runs automatically every 30 seconds in background ──
    @Scheduled(fixedRate = 30000)
    public void scheduledConfigCheck() {
        List<Device> changedDevices = deviceRepository.findByConfigChangedTrue();

        if (changedDevices.isEmpty()) {
            System.out.println("[Scheduler] No config changes detected.");
            return;
        }

        for (Device device : changedDevices) {
            NotificationPayload payload = new NotificationPayload(
                    device.getId(),
                    device.getDeviceIp(),
                    device.getDeviceDetails()
            );
            System.out.println("[Scheduler] NOTIFICATION TRIGGERED → " + payload.getMessage()
                    + " at " + payload.getTriggeredAt());

            // Reset flag after notification so it doesn't trigger again
            device.setConfigChanged(false);
            deviceRepository.save(device);
        }
    }

    // ── Manual trigger via API call ──
    public List<NotificationPayload> deviceConfigNotification() {
        List<Device> changedDevices = deviceRepository.findByConfigChangedTrue();
        List<NotificationPayload> notifications = new ArrayList<>();

        for (Device device : changedDevices) {
            NotificationPayload payload = new NotificationPayload(
                    device.getId(),
                    device.getDeviceIp(),
                    device.getDeviceDetails()
            );
            notifications.add(payload);

            // Reset config_changed flag after sending notification
            device.setConfigChanged(false);
            deviceRepository.save(device);
        }

        return notifications;
    }
}
