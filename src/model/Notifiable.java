package model;

public interface Notifiable {
    void sendNotification(String message);
    default String channel() { return "Console notification"; }
    static boolean isMessageValid(String message) { return message != null && !message.isBlank(); }
}
