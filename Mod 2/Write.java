//Blaise Johnson
//Assignment 2.2
//December 13, 2026


import java.io.DataOutputStream; //writes java data types
import java.io.FileOutputStream; //opens/creates files
import java.io.IOException; //error handling 
import java.util.Arrays;
import java.util.Random;


public class Write{
    public static void main (String[] args){
        int[] whole = new int[5]; //array for 5 whole numbers
        double[] dubs = new double[5]; //array for 5 doubles 


        Random rando = new Random(); //random number generator



        //puts numbers in whole array
        for (int i = 0; 
            i < whole.length;
            i++){
                whole[i] = rando.nextInt(100) + 1;
            }


        //puts numbers in double array
        for (int i = 0;
            i < dubs.length;
            i++){
                dubs[i] = rando.nextDouble() * 100;
            }


        //shows whole array
        System.out.println(Arrays.toString(whole));
        System.out.println(Arrays.toString(dubs));



        try(FileOutputStream file = 
            new FileOutputStream("Blaise datafile.dat", true);
        
        
            DataOutputStream output = 
                new DataOutputStream(file)){

            //writes whole numbers
            for (int i = 0;
                i < whole.length;
                i++){
                    output.writeInt(whole[i]);
                }
            //writes doubles
            for (int i = 0; 
                i < dubs.length;
                i++){
                    output.writeDouble(dubs[i]);
                }

            System.out.println("Saved!");

        }
        catch(IOException e){
            System.out.println("Error!");

        }
    }
}
