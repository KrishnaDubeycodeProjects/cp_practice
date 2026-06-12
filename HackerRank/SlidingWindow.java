package HackerRank;
import java.util.Scanner;
    public class SlidingWindow {
        public static void main(String[] args) {
            int max=0;
            int[] arr;
            int[] subarr;
            int[] arr1;
            Scanner sc=new Scanner(System.in);
            System.out.println("enter integer value: ");
            int k=sc.nextInt();
            System.out.println("enter size of array :");
            int size=sc.nextInt();
            arr=new int[size];
            subarr=new int[k];
            arr1=new int[size-k+1];
            System.out.println("enter values in array");
            for(int i=0;i<size;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<size-k+1;i++){
                for(int j=0;j<k;j++){
                    subarr[j]=arr[i+j];
                    if(subarr[j]>max){
                        max=subarr[j];
                    }

                }
                arr1[i]=max;
            }
            for(int i=0;i<size-k+1;i++){
                System.out.println(arr1[i]+" ");
            }
            sc.close();
        }
    }
