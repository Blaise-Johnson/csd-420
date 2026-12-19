//Blaise Johnson
//Assignment 3.2
//December 20,2026




import java.util.ArrayList;
import java.util.Random;

public class NoDupes{
    public static void main(String[] args){

        ArrayList <Integer> original = new ArrayList<>(); //makes OG array list

        Random random = new Random();


        for (int i = 0; i < 50; i++){ //gets random numbers
            original.add(random.nextInt(20) + 1);
        }

        //prints original list
        System.out.println("---------");
        System.out.println("OG List: ");
        System.out.println("---------");
        System.out.print(original);
        System.out.println(" ");


        //calls method to remove dupes
        ArrayList<Integer> dupesBeGone = noDupes(original);

        //displays list with no duplicates
        System.out.println("---------------");
        System.out.println("No Duplicates: ");
        System.out.println("---------------");
        System.out.println(dupesBeGone);
    }

    
    public static <E> ArrayList<E> noDupes(ArrayList<E> list){

        //New arraylist for no dupes
        ArrayList<E> anotherOne = new ArrayList<>();


        //loops through original list checking for duplicates 
        for (E element: list){
            if(!anotherOne.contains(element)){
                anotherOne.add(element);
            }
        }

        return anotherOne;
    }
}