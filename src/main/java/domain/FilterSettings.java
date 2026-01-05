package domain;

import java.util.List;

public class FilterSettings {
    List<NotificationType> type;
    List<Integer> unwantedUserId;

    public FilterSettings(List<NotificationType> type, List<Integer> ids) {
        this.type = type;
        this.unwantedUserId = ids;
    }

    public List<NotificationType> getType() {
        return type;
    }
    public List<Integer> getIds() {
        return unwantedUserId;
    }
}
