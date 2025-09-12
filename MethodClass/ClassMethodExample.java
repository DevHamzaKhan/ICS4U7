import java.util.Arrays;
import java.util.Scanner;

public class ClassMethodExample {
    public static int arrMin(int arr[]) {
        int min=arr[0];
        for(int i=1; i<arr.length;i++)
            if(arr[i]<min)
                min=arr[i];
        return min;
    }
    public static int arrSum(int arr[]){
        int sum = 0;
        for(int i=0; i<arr.length ;i++)
            sum += arr[i];
        return sum;
    }
    public static boolean arrIsAllEven(int arr[]) {
        for(int i=0; i<arr.length ;i++)
            if (arr[i]%2!=0)
                return false;
        return true;
    }
    public static boolean arrCouldBeArithmetic(int arr[]) {
        Arrays.sort(arr);
        return isArith(arr);
    }
    public static boolean isArith(int arr[]) {
        int diff=0;
        if (arr.length==0)
        return false;
        else if (arr.length>1){
        diff=arr[1]-arr[0];
        for(int i=1; i<arr.length-1;i++) {
        if(arr[i+1]-arr[i]!=diff)
        return false;
        }
        } else {
            return true;
        }
        return true;
    }

    public static void main(String[] args) {
        //input
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter numbers, separated by commas:");
        String strVal=sc.nextLine();
        String strArr[]=strVal.split(",");
        int len=strArr.length;
        int intArr[]= new int[len];
        for(int i=0; i<len;i++) {
            intArr[i]=Integer.parseInt(strArr[i]);
        }
        //output
        System.out.println("Array is:");
        for(int i=0; i<len;i++) {
            System.out.print(intArr[i]+" ");
        }
        int myMin=arrMin(intArr);
        System.out.println("\nMinimum value is "+myMin);
        if(isArith(intArr)==false)
            System.out.println("It is not an arithmetic sequence");
        else
            System.out.println("It is an arithmetic sequence");
        System.out.println("The sum of the array is "+arrSum(intArr));
        if(arrIsAllEven(intArr)==true)
            System.out.println("All numbers are even");
        else
            System.out.println("Not all numbers are even");
        if(arrCouldBeArithmetic(intArr)==true)
            System.out.println("The array could be an arithmetic sequence");
        else
            System.out.println("The array could not be an arithmetic sequence");
    }  
}

