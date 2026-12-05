public class Fibonacci {

    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        return fib(n-1) + fib(n-2);
    }

    public static int fibM(int n){
        int storage[] = new int[n+1];
        for(int i=0;i <= n;i++){
            storage[i] = -1;
        }
        return fibM(storage, n);
    }
    private static int fibM(int storage[],int n){
        if(n==0 || n==1){
            storage[n] = n;
            return storage[n];
        }
        if(storage[n] != -1){
            return storage[n];
        }
        return fibM(storage, n-1) + fibM(storage, n-2);
    }

    public static int fibDP(int n){
        int storage[] = new int[n+1];
        storage[0] = 0;
        storage[1] = 1;
        for(int i=2;i <=n;i++){
            storage[i] = storage[i-1] + storage[i-2];
        }
        return storage[n];
    }

    public static void main(String[] args){
        int n = 43;
        System.out.println(fibDP(n));
        System.out.println(fibM(n));
        System.out.println(fib(n));
    }
}
