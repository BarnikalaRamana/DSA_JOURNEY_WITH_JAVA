// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Arrays;
import java.util.Scanner;
public class Two{
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
               if(nums[i]+nums[j]==target)
               {
                  return new int[]{i,j};
               }
            }
        }
        return new int[]{};
        
    }
}

class Main{
 public static void main(String[] var0) {
      Scanner sc=new Scanner(System.in);
      Two t= new Two();
      System.out.println("enter the number of elements");
      int n=sc.nextInt();
      int[] nums=new int[n];
      System.out.println("enter the Target");
      int tar=sc.nextInt();
      System.out.println("enter the array elements");

      for(int i= 0; i<n; i++)
      {
       nums[i]= sc.nextInt();
      }

      int[] res=t.twoSum(nums,tar);
      System.out.println(Arrays.toString(res));
   }
}

