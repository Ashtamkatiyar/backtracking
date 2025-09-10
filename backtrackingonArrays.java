package BackTracking;

public class backtrackingonArrays {
    static void backtrack(int indx,int[] arr){
        if(indx==arr.length) return;
        arr[indx]=indx+1;
        backtrack(indx+1,arr);
        arr[indx]=indx-2;

    }
    public static void main(String[] args) {
        int[] arr=new int[5];
        backtrack(0,arr);
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
