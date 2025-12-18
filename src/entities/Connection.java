package entities;

import enums.ConnectionStatus;

import java.time.LocalDateTime;

public class Connection {
    private Member fromMember;
    private Member toMember;
    private LocalDateTime sentAt;
    private LocalDateTime acceptedAt;
    private ConnectionStatus status;

    public Connection(Member fromMember, Member toMember, LocalDateTime sentAt) {
        this.fromMember = fromMember;
        this.toMember = toMember;
        this.sentAt = sentAt;
        this.status = ConnectionStatus.PENDING;
    }

    public Member getFromMember(Member member) {
        return fromMember;
    }

    public Member getToMember(Member member) {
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
