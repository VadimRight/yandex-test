package domain;

import java.util.List;

public interface NotificationHistoryService {
    List<Notification> get(int userId);
//    void put(Notification notification);
}
