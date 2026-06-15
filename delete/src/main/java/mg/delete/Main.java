package mg.delete;
import mg.delete.config.AppConfig;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("file name: " + AppConfig.get("musique.file"));
        System.out.println("extension: " + AppConfig.get("musique.extension"));
    }
}
