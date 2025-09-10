package BackTracking;

import java.util.Scanner;

public class Nqueens {
    static int count;
    static boolean issafe(char[][] arr,int row ,int col){
        // vertically safe
        boolean verticalsafe=true;
        for(int i=row;i>=0;i--){
            if(arr[i][col]=='Q') verticalsafe= false;

        }

        // leftdiagonaly safe
        boolean leftdiasafe =true;
        int i=row;
        int j=col;
          while (i>=0 && j>=0){
            if(arr[i][j]=='Q') {leftdiasafe = false; break;}

            i--;
            j--;
        }
        // rightdiagonaly safe
        boolean rightdiasafe =true;
         i=row;
         j=col;
        while (i>=0 && j< arr.length){
            if(arr[i][j]=='Q') {rightdiasafe = false;
            break;}
            i--;
            j++;
        }
        return  verticalsafe && leftdiasafe && rightdiasafe;
    }
    static void nqueen(char[][] arr,int row){

        if(row==arr.length){
            System.out.println("_________Chess Board______________");
            count++;
            print(arr);
            return;
        }
        // column varry
        for(int j=0;j<arr.length;j++){
            if(issafe(arr,row,j)){
            arr[row][j]='Q';
            // phle next row me jate rho
            nqueen(arr,row+1);
            arr[row][j]='.';
            }
        }
    }
    static void print(char[][] arr){
       for(int i=0;i< arr.length;i++){
           for(int j=0;j< arr.length;j++){
               System.out.print(arr[i][j]+" ");
           }
           System.out.println();
       }
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        System.out.println("Enter chess board size");
        int n=sc.nextInt();
        char[][] chessboard=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                chessboard[i][j]='.';
            }
        }
         count=0;
        nqueen(chessboard,0);
        System.out.println();
        System.out.println("Total solution = " +count);
    }
}
