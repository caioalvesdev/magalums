package realmtech.com.magalums.service;

import org.springframework.stereotype.Service;
import realmtech.com.magalums.dto.ScheduleNotificationDto;
import realmtech.com.magalums.repository.NotificationRepository;

@Service
public class CreateNotificationService {
    private final NotificationRepository notificationRepository;

    public CreateNotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

   public void perform(ScheduleNotificationDto request) {
        notificationRepository.save(request.toNotification());
   }
}
