package model;

public interface Notifiable {
    String notice();
    static String deskMessage(int token) { return "Please call token " + token; }
}
