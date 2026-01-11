package realmtech.com.magalums.service;

import org.springframework.stereotype.Service;
import realmtech.com.magalums.entity.Notification;
import realmtech.com.magalums.repository.NotificationRepository;

import java.util.Optional;

@Service
public class FindByIdNotificationService {
    public final NotificationRepository notificationRepository;

    public FindByIdNotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public Optional<Notification> perform(Long notificationId) {
        return notificationRepository.findById(notificationId);
    }
}
