package realmtech.com.magalums.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import realmtech.com.magalums.service.CheckAndSendNotificationService;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
public class MagaluTaskScheduler {

    private static final Logger logger = LoggerFactory.getLogger(MagaluTaskScheduler.class);
    private final CheckAndSendNotificationService checkAndSendNotificationService;

    public MagaluTaskScheduler(CheckAndSendNotificationService checkAndSendNotificationService) {
        this.checkAndSendNotificationService = checkAndSendNotificationService;
    }

    @Scheduled(fixedDelay = 1, timeUnit = TimeUnit.MINUTES)
    public void checkTasks() {
        var dateTime = LocalDateTime.now();
        logger.info("Running at {}", dateTime);
        checkAndSendNotificationService.perform(dateTime);
    }
}
