package BackTracking;

import java.util.Scanner;

public class NqueenPractice {
    static boolean issafe(char[][] arr,int row ,int col){
        // verticallysafe

       for(int i=row-1;i>=0;i--){
           if(arr[i][col]=='Q') return false;
       }

       // leftdiasafe
        int i=row;
       int j=col;
       while (i>=0 &&j>=0){
           if(arr[i][j]=='Q') return false;
           i--;
           j--;
       }
        // rightdiasafe
     i=row;
       j=col;
        while (i>=0 &&j<arr.length){
            if(arr[i][j]=='Q') return false;
            i--;
            j++;
        }
        return true;
    }
    static void nqueen(char[][] arr,int row){
        if(row== arr.length){
            print(arr);
            return;
        }
        for(int j=0;j< arr.length;j++){
            if(issafe(arr,row,j)){
                arr[row][j]='Q';
                nqueen(arr,row+1);
                arr[row][j]='.';
            }
        }
    }
   static void print(char[][] arr){
       System.out.println("_____________________Chess Board_______________________");
       for (int i=0;i<arr.length;i++){
           for(int j=0;j< arr.length;j++){
               System.out.print(arr[i][j]+" ");
           }
           System.out.println();
       }

   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size");
        int n=sc.nextInt();
        char[][] chessboard=new char[n][n];
        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                chessboard[i][j]='.';
            }
        }
        nqueen(chessboard,0);


    }
}
