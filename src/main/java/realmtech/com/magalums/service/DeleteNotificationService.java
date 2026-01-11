package realmtech.com.magalums.service;

import org.springframework.stereotype.Service;
import realmtech.com.magalums.entity.Notification;
import realmtech.com.magalums.entity.Status;
import realmtech.com.magalums.repository.NotificationRepository;

import java.util.Optional;

@Service
public class DeleteNotificationService {
    public final NotificationRepository notificationRepository;
    public final FindByIdNotificationService findByIdNotificationService;

    public DeleteNotificationService(NotificationRepository notificationRepository, FindByIdNotificationService findByIdNotificationService) {
        this.notificationRepository = notificationRepository;
        this.findByIdNotificationService = findByIdNotificationService;
    }


    public void perform(Long notificationId) {
        Optional<Notification> notification = findByIdNotificationService.perform(notificationId);
        if (notification.isPresent()) {
            notification.get().setStatus(Status.Values.CANCELED.toStatus());
            notificationRepository.save(notification.get());
        };
    }
}
