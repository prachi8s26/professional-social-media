package entities;

import enums.ConnectionStatus;

import java.time.LocalDateTime;

public class Connection {
    private Member fromMember;
    private Member toMember;
    private LocalDateTime sentAt;
    private LocalDateTime acceptedAt;
    private ConnectionStatus status;

    public Connection(Member fromMember, Member toMember) {
        this.fromMember = fromMember;
        this.toMember = toMember;
        this.sentAt = LocalDateTime.now();
        this.status = ConnectionStatus.PENDING;
    }

    public Member getFromMember() {
        return fromMember;
    }

    public Member getToMember() {
        return toMember;
    }

    public ConnectionStatus getStatus() {
        return status;
    }

    public void setStatus(ConnectionStatus status) {
        this.status = status;
        if(this.status == ConnectionStatus.ACCEPTED){
            this.acceptedAt = LocalDateTime.now();
        }
    }
}
