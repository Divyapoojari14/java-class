class MaxExample{
    public static int max(int a, int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }
    public static void main(String[]args){
        int result = max(15,25);
        System.out.println("Largest number is:"+result);
    }
}