//Blaise Johnson
//Assignment 2.2
//December 13, 2026

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;





public class Read {
    public static void main(String[] args){

        //creates arrays
        int[] whole = new int[5];
        double[] dubs = new double[5];


        //opens exisiting binary files
        try (FileInputStream file = 
                new FileInputStream("Blaise datafile.dat");
        
            DataInputStream input = 
                new DataInputStream(file)){

            while (input.available() > 0){

                for (int i =0;
                    i < whole.length;
                    i++) {
                        whole[i] = input.readInt();
                    }

                for (int i = 0;
                    i < dubs.length;
                    i++){
                        dubs[i] = input.readDouble();
                    }

                System.out.println("Integers: " + Arrays.toString(whole));
                System.out.println("Doubles: " + Arrays.toString(dubs));
                System.out.println();
            
            }
        
        }catch (IOException e){
            System.out.println("Error!");
        }

    }
    
}
