
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
//public class arrays1 {
//      public static void main(String[] args) {
//          Scanner in = new Scanner(System.in);

          //page 94 exe 1
//      int[]array=new int[10];
//        System.out.println("enter ten numbers");
//        for (int i = 0; i < array.length ; i++) {
//            System.out.println("enter number"+i+":");
//            array[i]=in.nextInt();
//        }
//        System.out.println("the numbers full");
//   exe 2
//        int[]array=new int[10];
//        System.out.println("enter ten numbers");
//        for (int i = 0; i < array.length ; i++) {
//            array [i]=in.nextInt();
//        }
//        System.out.println("the numbers are");
//        for (int i = 0; i < array.length ; i++) {
//            System.out.print(array[i]+",");
//        }
//  exe 3
//        int[]array=new int[10];
//        System.out.print("enter ten numbers");
//        for (int i = 0; i <array.length ; i++) {
//           array[i]=in.nextInt();
//        }
//        System.out.println("the numbers are");
//        for (int i = array.length-1; i >0 ; i--) {
//            System.out.print(array[i]+",");
//        }
//    exe 4
//        int []array={5,55,6,98,1,75,3,45,99,4};
//        System.out.println("the numbers more of 50");
//        for (int i = 0; i < array.length ; i++) {
//            if (array[i]>50)
//                System.out.print(array[i]+",");
//        }
//   exe 5
//        int[]a={8,6,98,52,352,41,6,3,8,7};
//        int[]b=new int[10];
//        for (int i = 0; i < a.length ; i++) {
//            b[a.length-1-i]=a[i];
//        }
//        System.out.println("array are:");
//        for (int i = 0; i < b.length ; i++) {
//            System.out.print(b[i]+",");
//        }
//   exe 6
//        int []array={9,8,7,6,5,4,3,2,1,12};
//        for (int i = 0; i < array.length ; i++) {
//            if (array[i]%2==0){
//                System.out.println("the num:"+array[i]+" index "+i);
//            }
//        }
//exe 7
//        int[]array=new int[10];
//        for (int i = 0; i < array.length ; i++) {
//            array[i]=(int)(Math.random()*51)+50;
//            System.out.print(array[i]+",");
//        }
//  exe 8
//        int[]arr=new int[10];
//        System.out.println("enter num");
//        int num=in.nextInt();
//        for (int i = 0; i < arr.length ; i++) {
//            arr[i]=num+i;
//        }
//        for (int i = 0; i < arr.length ; i++) {
//            System.out.print(arr[i]+",");
//        }
//  exe 9
//    int []arr={3,6,7,87,4,5,8,7,98,45};
//        System.out.println("enter num");
//        int num=in.nextInt();
//        boolean found=false;
//        for (int i = 0; i < arr.length ; i++) {
//            if (arr[i]==num){
//                System.out.println("found"+i);
//                found=true;
//                break;
//            }
//        }
//        if (found==false){
//            System.out.println("not found");
//        }
//   exe 10
//        int[]arr={1,1,1,1,1,2,1,1,1,1};
//boolean found=true;
//        for (int i = 0; i < arr.length ; i++) {
//            if (arr[i]!=arr[0])
//                found=false;
//            break;
//        }
//if (found)
//    System.out.println("the num are equll");
//page 95 exe א
//int arr[]=new int[10];
//        for (int i = 0; i < arr.length ; i++) {
//            System.out.println(arr[i]=((i+1)*10));
//        }
//exe ב
//int arr[] =new int[10];
//        for (int i = 0; i < arr.length ; i++) {
//            System.out.println((i+1)*(i+1));
//        }
//exe ג
//    int arr[]=new int[10];
//        for (int i = 0; i < arr.length ; i++) {
//            if (i%2==0)
//                arr[i]=i+1;
//            else
//                arr[i]=0;
//        }
//        for (int i = 0; i < arr.length ; i++) {
//            System.out.print(arr[i]+" ");
//        }
//exe 1
//    public static int[] eiti(int min, int max) {
//        int arr[] = new int[10];
//        Random rmd = new Random();
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = rmd.nextInt((max - min) + 1) + min;
//
//        }
//        return arr;
//    }
//
//    public static void main(String[] args) {
//        int[] lustig=eiti(1,156);
//        System.out.println(Arrays.toString(lustig));
//exe 2
    public class arrays1 {
              //        public static boolean inf(int[] arr, int n) {
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] == n) {
//                    return true;
//                }
//            }
//            return false;
//        }
//
//        public static void main(String[] args) {
//            int[] lustig = {2, 5, 6, 9, 8, 7, 45, 12, 2};
//            int n = 2;
//
//            if (inf(lustig, n)) {
//                System.out.println("המספר " + n + " נמצא במערך!");
//            } else {
//                System.out.println("המספר " + n + " לא נמצא במערך.");
//            }
//        }
//exe 3
//              public static boolean eiti(int a[], int b[]) {
//                  for (int i = 0; i < a.length; i++) {
//                      boolean exists = false;
//                      for (int j = 0; j < b.length; j++) {
//                          if (a[i] == b[j]) {
//                              exists = true;
//                              break;
//                          }
//                      }
//                      if (exists == false) {
//                          return false;
//                      }
//                  }
//                  return true;
//              }
//
//              public static void main(String[] args) {
//                  int a[]={1,2,3,4};
//                  int b[]={1,2,5,6,7,8};
//                  if (eiti(a,b)) {
//                      System.out.println("The given array is equal to the given element");
//
//                  }
//                  else  {
//                      System.out.println("The given array is not equal to the given element");
//                  }
//              }
//exe 4
public static int[] eiti(int a[],int b[]){{
int count=0;
    for(int i=0;i<a.length;i++){
boolean et=false;
for(int j=0;j<b.length;j++){
    if(a[i]==b[j]){
        et=true;
        break;
    }
}
if(!et){
    count++;
}
        }
    int c[]=new int[count];
    int index=0;
    for(int i=0;i<a.length;i++){
        boolean et=false;
        for(int j=0;j<b.length;j++){
            if(a[i]==b[j]){
                et=true;
                break;
            }
        }
        if(!et){
            c[index]=a[i];
            index++;
        }
    }
    return c;
        }
}
public static void main(String[] args) {
   int a[]={1,2,3,4,5,6,7};

              }









              }




