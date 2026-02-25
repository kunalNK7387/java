class Main {
    public static void main(String[] args) {
       float marks[]={12.2f,154.4f,124.5f,100.0f};
       float sum=0;
       
       for(int i=0;i< marks.length;i++){
           sum = sum + marks[i];
       }
       
       System.out.println(sum);
    }
}