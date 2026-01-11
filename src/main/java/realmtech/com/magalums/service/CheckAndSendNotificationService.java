package realmtech.com.magalums.service;

import org.springframework.stereotype.Service;
import realmtech.com.magalums.entity.Notification;
import realmtech.com.magalums.entity.Status;
import realmtech.com.magalums.repository.NotificationRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Consumer;

@Service
public class CheckAndSendNotificationService {
    public final NotificationRepository notificationRepository;
    public final FindByIdNotificationService findByIdNotificationService;

    public CheckAndSendNotificationService(NotificationRepository notificationRepository, FindByIdNotificationService findByIdNotificationService) {
        this.notificationRepository = notificationRepository;
        this.findByIdNotificationService = findByIdNotificationService;
    }


    public void perform(LocalDateTime dateTime) {
        List<Notification> notifications = notificationRepository
                .findByStatusInAndDateTimeBefore(List.of(Status.Values.PENDING.toStatus(), Status.Values.ERROR.toStatus()), dateTime);

        notifications.forEach(sendNotification());
    }

    private Consumer<Notification> sendNotification() {
        return notification -> {
            notification.setStatus(Status.Values.SUCCESS.toStatus());
            notificationRepository.save(notification);
        };
    }
}
