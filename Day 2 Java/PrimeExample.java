class PrimeExample{
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[]args){
        int number=17;
        if(isPrime(number)){
            System.out.println(number+"is a Prime number");
        }
        else{
            System.out.println(number+"is not a Prime number");
        }
    }
}