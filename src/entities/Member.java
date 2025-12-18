package entities;

import observer.NotificationObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Member implements NotificationObserver {
    private final UUID id;
    private final String name;
    private final String email;
    private Profile profile;
    private final List<Member> connections = new ArrayList<>();
    private final List<Notification> notifications = new ArrayList<>();

    private Member(UUID id, String name, String email, Profile profile) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.profile = profile;
    }

    public UUID getId() {return id;}
    public String getName() {return name;}
    public String getEmail() {return email;}
    public Profile getProfile() {return profile;}
    public List<Member> getConnections() {return connections;}

    public void addConnection(Member connection) {connections.add(connection);}

    public void displayProfile(){
        System.out.println("\n--- Profile for " + name + " (" + email + ") ---");
        profile.display();
        System.out.println("  Connections: " + connections.size());
    }

    public void viewNotifications() {
        System.out.println("\n--- Notifications for " + name);
        if(notifications.isEmpty()){
            System.out.println("No new notifications");
        }

        for(Notification notification : notifications){
            if(!notification.isRead()){
                System.out.println(notification);
                notification.markAsRead();
            }
        }
    }

    @Override
    public void update(Notification notification) {
        this.notifications.add(notification);
        System.out.printf("Notification pushed to %s: %s%n", this.name, notification.getContent());
    }

    public static class Builder {
        private UUID id;
        private String name;
        private String email;
        private Profile profile = new Profile();

        public Builder(String name, String email) {
            this.id = UUID.randomUUID();
            this.name = name;
            this.email = email;
        }

        public Builder withSummary(String summary) {
            this.profile.setSummary(summary);
            return this;
        }

        public Builder addExperience(Experience experience) {
            this.profile.addExperience(experience);
            return this;
        }

        public Builder addEducation(Education education) {
            this.profile.addEducation(education);
            return this;
        }

        public Member build() {
            return new Member(id, name, email, profile);
        }
    }



}
