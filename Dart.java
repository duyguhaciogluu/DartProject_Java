import java.util.Scanner;

public class Dart {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Dart Game");
        System.out.println("Enter the number of darts to be thrown");
        int number = scn.nextInt();
        System.out.println("");
        
        int i=1;
        int region_a = 0;
        int region_b = 0;
        int region_c = 0;
        int region_d = 0;
        int region_e = 0;
        int region_f = 0;
        int region_undecided = 0;
        
        while(number>=i){
        int random_x = (int) ((Math.random() * 2.01 - 1) * 10);
        int random_y = (int) ((Math.random() * 2.01 - 1) * 10);
                    
        double x = random_x / 10.0;
        double y = random_y / 10.0;
        
        System.out.println("Dart " + i + ":");   
        System.out.println("Coordinates: (" + x + "," + y + ")" );

        if(x>0 && y>0 && x+y<1){
            System.out.println("Region: A");
             region_a++;
        }
        else if(x>0 && y>0 && x+y>1){
            System.out.println("Region: B");
            region_b++;
        }
        else if(x<0 && y>0){
            System.out.println("Region: C");
            region_c++;
        }
        else if(x<0 && y<0 && x<y){
            System.out.println("Region: D");
            region_d++;
        }
        else if(x<0 && y<0 && x>y){
            System.out.println("Region: E");
            region_e++;
        }
        else if(x>0 && y<0){
            System.out.println("Region: F");
            region_f++;
        }       
        else{
            System.out.println("Undecided"); 
            region_undecided++;
        }
        i++;
        }  
        System.out.println("");
        System.out.println("Region statistics:");
        double statistic_a = (region_a / (number / 1.0)) * 100;
        double statistic_b = (region_b / (number / 1.0)) * 100;
        double statistic_c = (region_c / (number / 1.0)) * 100;
        double statistic_d = (region_d / (number / 1.0)) * 100;
        double statistic_e = (region_e / (number / 1.0)) * 100;
        double statistic_f = (region_f / (number / 1.0)) * 100;
        double statistic_undecided = (region_undecided / (number / 1.0)) * 100;
        
            System.out.println("Region A: "+region_a+" darts(" +statistic_a+ " %)");
            System.out.println("Region B: "+region_b+" darts(" +statistic_b+ " %)");
            System.out.println("Region C: "+region_c+" darts(" +statistic_c+ " %)");
            System.out.println("Region D: "+region_d+" darts(" +statistic_d+ " %)");
            System.out.println("Region E: "+region_e+" darts(" +statistic_e+ " %)");
            System.out.println("Region F: "+region_f+" darts(" +statistic_f+ " %)");
            System.out.println("Undecided: "+region_undecided+" darts(" +statistic_undecided+ " %)");
    
}
}
    
    

