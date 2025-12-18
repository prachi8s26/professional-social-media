package observer;

import entities.Notification;

public interface NotificationObserver {
    void update(Notification notification);
}
