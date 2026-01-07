package kiosksystem;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class UserFileManager {
    public static HashMap<String, String[]> loadUsersWithBalance() {
        HashMap<String, String[]> users = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    users.put(parts[0], new String[]{parts[1], parts[2]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static void saveUser(String username, String password, double balance) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt", true))) {
            bw.write(username + "," + password + "," + balance);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void updateUserBalance(String username, double newBalance) {
        HashMap<String, String[]> users = loadUsersWithBalance();
        if (users.containsKey(username)) {
            String[] data = users.get(username);
            data[1] = String.valueOf(newBalance);
            saveAllUsers(users);
        }
    }

    private static void saveAllUsers(HashMap<String, String[]> users) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("users.txt"))) {
            for (Map.Entry<String, String[]> entry : users.entrySet()) {
                String u = entry.getKey();
                String[] d = entry.getValue();
                pw.println(u + "," + d[0] + "," + d[1]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
