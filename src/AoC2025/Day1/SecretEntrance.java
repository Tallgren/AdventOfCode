package AoC2025.Day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SecretEntrance {
    /* Dial 0-99
        L10 = rotate 10 to left
        R10 = rotate 10 to right
        can rotate around e.g; 95 + R10 = 5
        Dial starts at 50
        Password = number of times dial STOPS AT 0
     */

    int dial = 50;
    int password = 0;
    
    public SecretEntrance() {
      
        try {
                BufferedReader reader = new BufferedReader(new FileReader("src/AoC2025/Day1/input.txt"));
                String line = reader.readLine();

                while (line != null) {
                    char direction = line.charAt(0);
                    int rotation = Integer.parseInt(line.substring(1));
                    
                    performRotation(direction, rotation);
                    
                    dial = (((dial%100) + 100) %100);
                    if (dial == 0) password++;

                    //check result
                    //System.out.println(((dial%100) + 100) %100);
                    
                    // read next line
                    line = reader.readLine();
                }
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println(password);
    }            

    //rotate dial
    public void performRotation(char direction, int rotation) {
        if (direction == 'L') {
            dial -= rotation;
        } else if (direction == 'R') {
            dial += rotation;
        }
    }

    public static void main(String[] args) {
        new SecretEntrance();
    }
}
