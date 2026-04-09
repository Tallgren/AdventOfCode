package AoC2025.Day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SecretEntrance2 {
    /* Dial 0-99
        L10 = rotate 10 to left
        R10 = rotate 10 to right
        can rotate around e.g; 95 + R10 = 5
        Dial starts at 50
        Password = number of times dial POINTS AT 0
     */

    int dial = 50;
    int password = 0;
    
    public SecretEntrance2() {
      
        try {
                BufferedReader reader = new BufferedReader(new FileReader("src/AoC2025/Day1/input.txt"));
                String line = reader.readLine();

                while (line != null) {
                    char direction = line.charAt(0);
                    int rotation = Integer.parseInt(line.substring(1));
                    
                    rotation = checkFullRotations(rotation);
                    
                    
                    performRotation(direction, rotation);
                    
                    dial = (((dial%100) + 100) %100);
                    if (dial == 0) password++;


                    //check result
                    System.out.println("dial : " + dial);
                    System.out.println("password = " + password);
                    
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
            if (dial != 0 && rotation > dial) password++;
            dial -= rotation;
        } else if (direction == 'R') {
            if (dial != 0 && rotation > 100 - dial) password++;
            dial += rotation;
        }
    }

    //checks for full rotations and removes them
    public int checkFullRotations(int rotation) {
        password += rotation/100;
        return rotation % 100;
    }

    public static void main(String[] args) {
        new SecretEntrance2();
    }
}
