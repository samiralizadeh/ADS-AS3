import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Task1 t1 = new Task1();
        System.out.println(t1.isPalindrome("A man, a plan, a canal: Panama"));

        Task2 t2 = new Task2();
        System.out.println(Arrays.toString(t2.twoSum(new int[]{2,7,11,15}, 9)));

        Task3 t3 = new Task3();
        System.out.println(t3.threeSum(new int[]{-1,0,1,2,-1,-4}));

        Task4 t4 = new Task4();
        System.out.println(t4.maxArea(new int[]{1,8,6,2,5,4,8,3,7}));

        Task5 t5 = new Task5();
        System.out.println(t5.trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));
    }
}