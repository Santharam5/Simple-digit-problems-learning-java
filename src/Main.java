public class Main
{
    // GCD
    public static int gcd(int a, int b){
        while(a>0 && b>0 ){
            if(a>b) a=a%b;
            else b=b%a;
        }
        if(a==0) return b;
        return a;
    }

    public static void main(String[] args) {
        int n1 = 100;
        int n2 = 10;
        System.out.println(gcd(n1,n2));
//        count of sum of numbers
//        int count=0;
//        while(n>0){
//            int r=n%10;
//            count++;
//            n=n/10;
//        }
//        System.out.println(count);
//    }
//        sum of digit
//        int sod=0;
//        while (n>0){
//            int mod=n%10;
//             sod=mod+sod;
//            n=n/10;
//        }
//        System.out.println(sod);
//        reverse number
//        int rev=0;
//        int result=0;
//        while(n>0){
//            rev=n%10;
//            n=n/10;
//            result=(result*10) + rev;
//        }
//        System.out.println(result);

//        palindrome or not problem
//        int rev=0;
//        int result=0;
//        int temp=n;
//        boolean flag=true;
//        while(temp>0){
//            rev=temp%10;
//            temp=temp/10;
//            result=(result*10) + rev;
//        }
//        if(result==n) flag=true;
//        else flag=false;
//        if(flag) System.out.println("Palindrome");
//        else System.out.println("Not palindrome");
//        Armstrong number
//        int temp=n;
//        int rev=0;
//        int sod=0;
//        while(temp>0){
//            rev=temp%10;
//            sod=sod+(rev*rev*rev);
//            temp=temp/10;
//        }
//        if(sod==n) System.out.println("Armstrong number");
//        else System.out.println("Not Armstrong number");
//        print all divisors problem
//        for(int i=1;i<=n;i++){
//            if(n%i==0) System.out.print(i+" ");
//        }



    }

}
