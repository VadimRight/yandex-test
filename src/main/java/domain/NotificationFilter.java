package domain;

import java.util.ArrayList;
import java.util.List;

public class NotificationFilter {
    UserSettingsService userSettingsService;
    NotificationHistoryService notificationHistoryService;

    public NotificationFilter(UserSettingsService userSettingsService, NotificationHistoryService notificationHistoryService) {
        this.notificationHistoryService = notificationHistoryService;
        this.userSettingsService = userSettingsService;
    }

    public List<Notification> filter(int senderId, List<Notification> msgs) {
        List<Integer> ids = userSettingsService.get(senderId).getIds();
        List<NotificationType> filterSettings = userSettingsService.get(senderId).getType();
        List<Notification> result = new ArrayList<>();
        for (Notification message : msgs) {
            for (NotificationType wantedType : filterSettings) {
                if (message.type.equals(wantedType) && !ids.contains(senderId)) {
                    result.add(message);
                }
            }
        }
        return  result;
    }

    //TO-DO filter history
}