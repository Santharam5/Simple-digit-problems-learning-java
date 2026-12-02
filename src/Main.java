public class Main
{
    public static void main(String[] args) {
        int n=5;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=0;i<=n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
        for(int i=n;i>=0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        for(int k=0;k<n;k++){
            for(int j=0;j<n-k+1;j++){
                // space
                System.out.print(" ");
            }
            for(int j=0;j<2*k+1;j++){
                //star
                System.out.print("*");
            }
            for(int j=0;j<n-k+1;j++){
                // space
                System.out.print(" ");
            }
            System.out.println();
        }

        for(int i=n;i>=0;i--){
            for(int j=0;j<n-i+1;j++){
                // space
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                //star
                System.out.print("*");
            }
            for(int j=0;j<n-i+1;j++){
                // space
                System.out.print(" ");
            }
            System.out.println();
        }

        for(int rows=1;rows<=2*n-1;rows++){
            int stars=rows;
            if(rows>n) stars=2*n-rows;
            for(int columns=1;columns<=stars;columns++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int rows=1;rows<=2*n-1;rows++){
            int stars=rows;
            if(rows>n) stars=2*n-rows;
            for(int columns=1;columns<=stars;columns++){
                System.out.print(rows);
            }
            System.out.println();
        }
        for(int rows=0;rows<n;rows++){
            int start=0;
            if (rows%2==0) start=1;
            for(int j=0;j<=rows;j++){
                System.out.print(start);
                start=1-start;
            }
            System.out.println("");
        }
        int space=2*(n-1);
        for(int rows=1;rows<=n;rows++){
            //numbers
            for(int j=1;j<=rows;j++){
                System.out.print(j);
            }
            //spaces
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            //numbers
            for (int j=rows;j>=1;j--){
                System.out.print(j);
            }
            System.out.println("");
            space-=2;
        }
        int increment= 1;
        for(int rows=0;rows<n;rows++){

            for(int j=0;j<=rows;j++){

                System.out.print(increment+" ");
                increment+=1;
            }
            System.out.println();
        }
        for(int i=0;i<n;i++){
            for(char alpha='A';alpha<='A'+i;alpha++){
                System.out.print(alpha);
            }
            System.out.println();
        }
        for(int i=0;i<n;i++){
            for(char alpha='A';alpha<='A'+i;alpha++){
                System.out.print(alpha);
            }
            System.out.println();
        }
    }
}
