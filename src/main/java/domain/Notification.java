package domain;

public class Notification {
    int id;
    int recieverId;
    String message;
    NotificationType type;

    public Notification(int id, int recieverId, String message, NotificationType type) {
        this.id = id;
        this.recieverId = recieverId;
        this.message = message;
        this.type = type;
    }

}
///*
//Компания предоставляет сервис массовой рассылки уведомлений для других бизнесов.
//К вам обратился product owner с задачей создать систему фильтрации уведомлений с учетом предпочтений пользователей.
//
//## Определения
//
//Уведомление:
//- id уведомления
//- тип уведомления (EMAIL, SMS, PUSH)
//- получатель (id пользователя)
//- текст сообщения
//
//Получатель может иметь настройки предпочтений:
//- разрешенные каналы уведомлений (список типов)
//- заблокированные отправители (список id отправителей)
//
//История отправленных уведомлений:
//- список уведомлений, отправленных пользователю
//
//## Важно
//Настройки пользователей и история уведомлений предоставляются другими компонентами системы.
//Вам необходимо спроектировать контракты для получения этих данных.
//Реализацию хранения делать не нужно.
//
//## Задача
//Написать систему фильтрации уведомлений, которая:
//- на вход получает список уведомлений для фильтрации и id отправителя
//- исключает уведомления, не соответствующие предпочтениям получателя
//- предотвращает повторную отправку: если уведомление с таким же id уже было отправлено конкретному пользователю за последние 24 часа, оно не должно быть отправлено снова (защита от дублирования)
//- возвращает отфильтрованный список уведомлений, готовых к отправке.
//
//Отправка уведомлений не входит в вашу задачу - другая команда займется отправкой отфильтрованного списка.
//Ваша задача - только фильтрация.
//*/
//class NotificationFilter {
//    UserSettingsService userSettingsService;
//    NotificationHistoryService notificationHistoryService;
//
//    public ??? filter(??? senderId, List<???> msgs) {
//        // TODO implement
//    }
//}
//
//interface UserSettingsService {
//    // TODO any functions
//}
//
//interface NotificationHistoryService {
//    // TODO any functions
//}
//
////Мой код
//package domain;
//
//import java.util.List;
//
//public class FilterSettings {
//    List<NotificationType> type;
//    List<Integer> unwantedUserId;
//
//    public FilterSettings(List<NotificationType> type, List<Integer> ids) {
//        this.type = type;
//        this.unwantedUserId = ids;
//    }
//
//    public List<NotificationType> getType() {
//        return type;
//    }
//    public List<Integer> getIds() {
//        return unwantedUserId;
//    }
//}
//package domain;
//
//public class Notification {
//    int id;
//    int recieverId;
//    String message;
//    NotificationType type;
//
//    public Notification(int id, int recieverId, String message, NotificationType type) {
//        this.id = id;
//        this.recieverId = recieverId;
//        this.message = message;
//        this.type = type;
//    }
//
//}
//package domain;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class NotificationFilter {
//    UserSettingsService userSettingsService;
//    NotificationHistoryService notificationHistoryService;
//
//    public NotificationFilter(UserSettingsService userSettingsService, NotificationHistoryService notificationHistoryService) {
//        this.notificationHistoryService = notificationHistoryService;
//        this.userSettingsService = userSettingsService;
//    }
//
//    public List<Notification> filter(int senderId, List<Notification> msgs) {
//        List<Integer> ids = userSettingsService.get(senderId).getIds();
//        List<NotificationType> filterSettings = userSettingsService.get(senderId).getType();
//        List<Notification> result = new ArrayList<>();
//        for (Notification message : msgs) {
//            for (NotificationType wantedType : filterSettings) {
//                if (message.type.equals(wantedType) && !ids.contains(senderId)) {
//                    result.add(message);
//                }
//            }
//        }
//        return  result;
//    }
//
//    //TO-DO filter history
//}
//package domain;
//
//import java.util.List;
//
//public interface NotificationHistoryService {
//    List<Notification> get(int userId);
////    void put(Notification notification);
//}
//package domain;
//
//public enum NotificationType {
//    EMAIL, SMS, PUSH;
//}
//package domain;
//
//public interface UserSettingsService {
//    FilterSettings get(int userId);
//}
//package testDomain;
//
//import domain.Notification;
//import domain.NotificationHistoryService;
//import domain.NotificationType;
//
//import java.util.List;
//
//public class NotificationHistoryServiceTestImpl implements NotificationHistoryService  {
//    @Override
//    public List<Notification> get(int userId) {
//        return List.of(new Notification(1, 2, "Test1", NotificationType.EMAIL), new Notification(2, 3, "Test2", NotificationType.SMS));
//    }
//}
//package testDomain;
//
//
//import domain.Notification;
//import domain.NotificationFilter;
//import domain.NotificationHistoryService;
//import domain.NotificationType;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import org.mockito.Mock;
//
//import java.util.List;
//
//public class testNotificationFilter {
//
//    @Test
//    public void testNotificationFilter() {
//        NotificationHistoryService notificationHistoryService = new NotificationHistoryServiceTestImpl();
//        List<Notification> notifications = notificationHistoryService.get(1);
//        UserSettingsServiceImpl userSettingsService = new UserSettingsServiceImpl();
//        NotificationFilter notificationFilter = new NotificationFilter(userSettingsService, notificationHistoryService);
//        List<Notification> result = List.of(new Notification(1, 1, "Test", NotificationType.EMAIL));
//        assertEquals(notificationFilter.filter(2,  result), List.of());
//
//    }
//
//}
//package testDomain;
//
//import domain.FilterSettings;
//import domain.NotificationType;
//import domain.UserSettingsService;
//
//import java.util.List;
//
//public class UserSettingsServiceImpl implements UserSettingsService {
//    @Override
//    public FilterSettings get(int userId) {
//        return new FilterSettings(List.of(NotificationType.EMAIL, NotificationType.SMS), List.of(2, 3));
//    }
//}
//
