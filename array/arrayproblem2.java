public class arrayproblem2 {
    /*public static void main(String[] args) {
        int num = 25;
        int arr[] = {15,45,25,55};
        
        boolean found = false;
        
        for(int value : arr){
            if(num == value){
                found = true;
                break;
            }
        }
        
        if(found){
            System.out.println("Present");
        } else {
            System.out.println("Not Present");
        }
    }
        //problem 2
   public static void main(String[] args) {
       float marks[]={12.2f,154.4f,124.5f,100.0f};
       float sum=0;
       
       for(int i=0;i< marks.length;i++){
           sum = sum + marks[i];
       }
       
       System.out.println("avrage of marks" +sum/marks.length);
    }
   //problem 3 reverse arr
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int reversed[] = new int[arr.length];
        for(int i=0;i< arr.length;i++){
            reversed[i]=arr[arr.length-1-i];
        }
        for(int i=0;i< arr.length;i++){
            System.err.println(reversed[i]+"");
        }
           /// another logic
            
    public static void main(String[] args) {
        
        int arr[] = {10, 20, 30, 40};
        
        int start = 0;
        int end = arr.length - 1;
        
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            
            start++;
            end--;
        }
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
    }
   //problem 4
   public static void main(String[] args) {
       int arr[]={1,5,4,2};
       int max=arr[0];
       for(int i=0;i< arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
       }
       System.err.println(""+max);
   }
  //problem 5
  public static void main(String[] args) {
      int arr[]={4,5,7,8,1,2};
      int min=arr[0];
      for (int i = 0; i < arr.length; i++) {
          if(arr[i]<min){
            min=arr[i];
          }
      }
      System.err.println(""+min);
  }
 //problem 5 short arr
   
    public static void main(String[] args) {

        int arr[] = {4,5,7,8,1,2};
        int temp;

        for(int i=0;i< arr.length -1;i++){
            for(int j=0;j< arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
   //Count how many elements are even and odd
   public static void main(String[] args) {
       int arr[]={1,2,3,4,5,6};
       int count = 0;
       int n=arr.length;
       //int add=0;
       for(int i=0;i< n;i++ ){
        if(arr[i]%2==0){
            count ++;
        }

        }
       
       System.out.println("even="+count);
       System.out.println("odd="+ (n-count));
   }
  //
  public static void main(String[] args) {
      int arr[]={1,4,57,8,9,54,7};
      int n=5;
      for(int i=0;i< arr.length;i++){
        if(n==arr[i]){
            System.err.println("found");
        }
      }
  }
//problem 6= Find the second largest element.
public static void main(String[] args) {
    int arr[]={1,2,4,5,6};
    int max=arr[0];
    for(int i=0;i< arr.length;i++){
        if(arr[i]>max){
            max=arr[i-1];
        }
    }
    System.out.println(""+max);
}
//Check if array is sorted or not.
public static void main(String[] args) {
    int arr[]={1,4,5,2,6};
    boolean shorted=true;
    for(int i=0;i< arr.length;i++){
        
            if(arr[i]>arr[i+1]){
                shorted=false;
                break;
            }     
    }if(shorted){
        System.out.println("shorted");
    }else{
        System.out.println("not");
    }
}*/
public static void main(String[] args) {
    int arr[]={1,2,5,3,2,4,2};
    int count=0;
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
        if(arr[i]==arr[j]){
            count++;   
        }
        }
    }
    System.out.println(""+count);
}

}
