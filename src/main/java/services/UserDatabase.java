package services;

import java.util.ArrayList;
import models.Administrator;

public class UserDatabase {

    // The staff accounts that may log in. Dummy data only.
    private static final ArrayList<Administrator> administrators = new ArrayList<>();

    static {
        administrators.add(new Administrator("A001", "Abiro Faith Faustine", "faustine", "pass123"));
        administrators.add(new Administrator("A002", "Ndawula Praise Margaret", "praise", "auth456"));
        administrators.add(new Administrator("A003", "Ssemaganda Travis Benjamin", "travis", "movies789"));
        administrators.add(new Administrator("A004", "Tuyishime Jeanpierre", "j.p", "timer000"));
        administrators.add(new Administrator("A005", "Majaliwa Wilfred", "wilfred", "pass123"));
    }

    public static ArrayList<Administrator> getAdministrators() {
        return administrators;
    }
}