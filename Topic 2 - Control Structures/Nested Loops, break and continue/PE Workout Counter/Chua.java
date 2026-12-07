import java.util.Scanner;

public class Chua{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        String exerciseName = input.nextLine();
        System.out.println("Exercise: " + exerciseName);
        int sets = input.nextInt();
        int reps = input.nextInt();
        int totalreps = 0;
        
        for (int i = 1; i <= sets; i++){
            System.out.print("Set " + i + ":");
        
        for (int j = 1; j<= reps; j++){
            System.out.print(" " + j + " ");

        }
        System.out.println("");
        totalreps+=reps;
        }
        System.out.println("Total Reps: " + totalreps);
        input.close();
    }
}