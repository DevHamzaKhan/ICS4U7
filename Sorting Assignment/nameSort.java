/*
 * Name: nameSort
 * Author: Hamza Khan
 * Description: Parallel array sorting based on last names 
 * Date: September 10, 2026
 */
public class nameSort {
    public static void main(String[] args) {
        String[] first_name={"Joe", "Bob", "Frank", "Hans"};
        String[] last_name={"Smith","Seger","Sinatra","Schultze"};
        int[] height_in_cm={169, 158, 201, 199};

        for (int i = height_in_cm.length; i > 1; i--){
            for (int j = 0; j < i-1; j++){
                if (last_name[j].compareTo(last_name[j+1]) > 0) {
                    int temp = height_in_cm[j];
                    height_in_cm[j] = height_in_cm[j+1];
                    height_in_cm[j+1] = temp;
                         
                    String temp1 = last_name[j];
                    last_name[j] = last_name[j+1];
                    last_name[j+1] = temp1;
                    
                    temp1 = first_name[j];
                    first_name[j] = first_name[j+1];
                    first_name[j+1] = temp1;
                }
            }
        }
        for (int i = 0; i < height_in_cm.length; i++){
            System.out.println("Score: " + height_in_cm[i] + ", First Name: " + first_name[i] + ", Last Name: " + last_name[i]);
        }
    }
}