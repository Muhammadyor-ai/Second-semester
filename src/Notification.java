import java.util.Date;

public class Notification {
    protected int notificationId;
    protected Date createdOn;
    protected String content;
    private Person person;
    public Notification(int notificationId, Date createdOn, String content, Person person) {
        this.notificationId = notificationId;
        this.createdOn = createdOn;
        this.content = content;
        this.person = person;
    }
    public boolean send() {
        System.out.println("Notification ID: " + notificationId + "\nIt is created on: " + createdOn + "\nNotification: " + content);
        return true;
    }
}
class EmailNotification extends Notification{
    private String email;
    public EmailNotification(int notificationId, Date createdOn, String content, Person person, String email) {
        super(notificationId, createdOn, content, person);
        this.email = email;
    }
    @Override
    public boolean send() {
        System.out.println("Email notification ID: " + notificationId + "\nIt is created on: " + createdOn + "\nEmail notification: " + content + "\nSend to an email: " + email);
        return true;
    }
}
class PostalNotification extends Notification{
    private Address address;
    public PostalNotification(int notificationId, Date createdOn, String content, Person person, Address address) {
        super(notificationId, createdOn, content, person);
        this.address = address;
    }
    @Override
    public boolean send() {
        System.out.println("Postal ID: " + notificationId + "\nIt is created on: " + createdOn + "\nPostal notification: " + content + "\nSend to an address: " + address);
        return true;
    }
}
class SmsNotification extends Notification{
    private String email;
    public SmsNotification(int notificationId, Date createdOn, String content, Person person, String email) {
        super(notificationId, createdOn, content, person);
        this.email = email;
    }
    @Override
    public boolean send() {
        System.out.println("SMS ID: " + notificationId + "\nIt is created on: " + createdOn + "\nSMS notification: " + content + "\nSend to an email: " + email);
        return true;
    }
}