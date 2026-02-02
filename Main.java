import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String [] args){
        int arr[]={1,20,3,4};
//         System.out.println(Arrays.toString(arr));
// Arrays.sort(arr);
// System.out.println(Arrays.toString(arr));

List<Integer> list = new ArrayList<>();

for(int i :arr){
    list.add(i);
}
System.out.println(list.size());


for(int i=0;i<list.size();i++){

    System.out.println(list.get(i));
    list.set(i,i);

}
System.out.println(list);

        
    }
    
}