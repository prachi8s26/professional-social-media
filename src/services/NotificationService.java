package services;

import entities.Education;
import entities.Member;
import entities.Notification;

public class NotificationService {
    public void sendNotification(Member member, Notification notification) {
        member.update(notification);
    }
}
