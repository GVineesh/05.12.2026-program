
class Notification {
    String recipient, message;

    Notification(String r, String m) {
        recipient = r;
        message = m;
    }

    void send() {
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m, String s, boolean a) {
        super(r, m);
        subject = s;
        attachment = a;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("EMAIL");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String r, String m, String p, int l) {
        super(r, m);
        phone = p;
        limit = l;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phone, s.limit);
    }

    void send() {
        System.out.println("SMS");

        String msg = message;

        if (msg.length() > limit) {
            msg = msg.substring(0, limit);
        }

        System.out.println("Phone: " + phone);
        System.out.println("Message: " + msg);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String r, String m, String d, String p) {
        super(r, m);
        deviceId = d;
        priority = p;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        System.out.println("PUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class Inheritance9 {
    public static void main(String[] args) {

        EmailNotification e = new EmailNotification(
            "Arun", "Welcome to our college",
            "Welcome", true
        );

        SMSNotification s = new SMSNotification(
            "Arun", "Welcome to our college",
            "9876543210", 10
        );

        PushNotification p = new PushNotification(
            "Arun", "Welcome to our college",
            "DEV123", "High"
        );

        // Sending through all three channels
        e.send();
        System.out.println();

        s.send();
        System.out.println();

        p.send();
        System.out.println();

        // Resending as copies
        EmailNotification eCopy = new EmailNotification(e);
        SMSNotification sCopy = new SMSNotification(s);
        PushNotification pCopy = new PushNotification(p);

        System.out.println("Copies created successfully!");
    }
}
