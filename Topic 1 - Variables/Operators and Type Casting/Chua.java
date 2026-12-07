public class Chua { 
    public static void main(String [] args) { 
        
        int totalseconds = 4000;
        int hours = totalseconds / 3600;
        int minutes = totalseconds % 3600 / 60;
        int seconds = totalseconds % 60;
        
        double average = (double) (85 + 90 + 78) / 3;
      
        
        boolean isTrue = 4000 % 2 == 0;
        
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec ");
        System.out.println("Average of 85, 90, 78 = " + average);
        System.out.println("Is 4000 even?" + isTrue);
        
    }
}