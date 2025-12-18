package services;

import entities.Connection;
import entities.Member;
import entities.Notification;
import enums.ConnectionStatus;
import enums.NotificationType;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ConnectionService  {
    private final NotificationService notificationService;
    private final Map<UUID, Connection> connectionRequests = new ConcurrentHashMap<>();

    public ConnectionService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public UUID sendRequest(Member fromMember, Member toMember) {
        Connection connection = new Connection(fromMember, toMember);
        UUID requestId = UUID.randomUUID();
        connectionRequests.put(requestId, connection);
        System.out.printf("%s sent a connection request to %s.%n", fromMember.getName(), toMember.getName());
        Notification notification = new Notification(toMember.getId(), NotificationType.CONNECTION_REQUEST, fromMember.getName() + " wants to connect with you. Request ID: " + requestId.toString());
        return requestId;
    }

    public void acceptRequest(UUID requestId) {
        Connection request = connectionRequests.get(requestId);
        if(request != null && request.getStatus()== ConnectionStatus.PENDING) {
            request.setStatus(ConnectionStatus.ACCEPTED);

            Member to = request.getToMember();
            Member from = request.getFromMember();

            to.addConnection(from);
            from.addConnection(to);

            System.out.printf("%s accepted the connection request from %s.%n", to.getName(), from.getName());
            connectionRequests.remove(requestId);
        } else {
            System.out.printf("%s request is invalid.%n", requestId);
        }
    }

}
