import repo.CsvConnection;

import java.io.*;

public class App {
    public static void main(String[] args) {
        CsvConnection connection = new CsvConnection();
        System.out.println(connection.readAll());
    }
}
