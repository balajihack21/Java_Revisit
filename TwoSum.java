import java.util.Arrays;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {

        return new int[]{-1,-1};
        
    }

    public static void main(String[] args) {
        TwoSum t=new TwoSum();
        int arr[]={1,2,3,4};
        int res[]=t.twoSum(arr,5);
        System.out.println(Arrays.toString(res));
    }
}
