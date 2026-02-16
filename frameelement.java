import java.util.*;
public class frameelement {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the  umber of rows");
        int r=sc.nextInt();
        System.out.println("enter the number of columns");
        int c=sc.nextInt();
        int arr[][]=new int[r][c];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(i==0 || j==0 || i==2 || j==2){
                    sum=sum+arr[i][j];
                }
            }
        }
        System.out.println(sum);

    }
}
