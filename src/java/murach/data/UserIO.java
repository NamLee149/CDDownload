package murach.data;

import java.io.*;
import java.util.*;
import murach.business.*;

public class UserIO {


    // Đọc user theo email từ file EmailList.txt
    public static User getUser(String email,String filepath) {
        File file = new File(filepath);
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Tách dữ liệu theo dấu ;
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String fileEmail = parts[0];
                    String userName = parts[1];
                    String password = parts[2];

                    // Nếu email trong file trùng với email truyền vào
                    if (fileEmail.equalsIgnoreCase(email)) {
                        User user = new User();
                        user.setEmail(fileEmail);
                        user.setUserName(userName);
                        user.setPassword(password);
                        return user;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Nếu không tìm thấy user
        return null;
    }
    
   public static void add(User user, String path) {
        try (PrintWriter out = new PrintWriter(new FileWriter(path, true))) {
            out.println(user.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


