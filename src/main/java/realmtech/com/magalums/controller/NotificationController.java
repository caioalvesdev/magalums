package realmtech.com.magalums.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import realmtech.com.magalums.dto.ScheduleNotificationDto;
import realmtech.com.magalums.entity.Notification;
import realmtech.com.magalums.service.CreateNotificationService;
import realmtech.com.magalums.service.DeleteNotificationService;
import realmtech.com.magalums.service.FindByIdNotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final CreateNotificationService createNotificationService;
    private final FindByIdNotificationService findByIdNotificationService;
    private final DeleteNotificationService deleteNotificationService;

    public NotificationController(CreateNotificationService notificationService, FindByIdNotificationService findByIdNotificationService, DeleteNotificationService deleteNotificationService) {
        this.createNotificationService = notificationService;
        this.findByIdNotificationService = findByIdNotificationService;
        this.deleteNotificationService = deleteNotificationService;
    }

    @PostMapping
    public ResponseEntity<Void> scheduleNotification(@RequestBody ScheduleNotificationDto request) {
        createNotificationService.perform(request);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("{notificationId}")
    public ResponseEntity<Notification> getNotification(@PathVariable("notificationId") Long notificationId) {
        var notification = findByIdNotificationService.perform(notificationId);
        return notification.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

    }

    @DeleteMapping("{notificationId}")
    public ResponseEntity<Void> deleteNotification(@PathVariable("notificationId") Long notificationId) {
        deleteNotificationService.perform(notificationId);
        return ResponseEntity.noContent().build();
    }
}
