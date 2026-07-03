import java.util.ArrayList;
import java.util.List;


interface Subscriber {
    void update(String message);
}


class User implements Subscriber {
    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received notification: " + message);
    }
}

class Channel {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    public void uploadVideo(String title) {
        System.out.println("New Video Uploaded: " + title);

        for (Subscriber s : subscribers) {
            s.update("New video: " + title);
        }
    }
}


public class ObserverPattern {
    public static void main(String[] args) {

        Channel channel = new Channel();

        User u1 = new User("Devesh");
        User u2 = new User("Rahul");
        User u3 = new User("Priya");

        channel.subscribe(u1);
        channel.subscribe(u2);

        channel.uploadVideo("Observer Pattern in Java");

        System.out.println();

        channel.unsubscribe(u2);

        channel.subscribe(u3);

        channel.uploadVideo("Strategy Pattern in Java");
    }
}