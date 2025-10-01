import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class sumOfUniqueElemets{
    public static void main(String [] args){
        Scanner jk=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=jk.nextInt();
        int nums[]=new int[n];
        System.out.print("Enter the elements: ");
        for(int i=0;i<n;i++){
            nums[i]=jk.nextInt();
        }
        System.out.println("The sum of Unique Element is: "+sumOfElements(nums));

    }
    private static int sumOfElements(int nums[]){
         Map<Integer,Integer>map=new HashMap<>();
         int sum=0;

         for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
         }
         for(int num:nums){
            if(map.get(num)==1){
                sum+=num;
            }
         }
         return sum;

    }
 }