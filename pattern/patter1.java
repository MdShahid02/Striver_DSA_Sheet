package pattern;

public class patter1 
// * * * * *
//  * * * * *
//  * * * * *
//  * * * * *
//  * * * * *

{
	public static void main(String[] args) {
	int n=5;
	for(int i=1;i<=n;i++){
	    for(int j=1;j<=n;j++){
	       System.out.print(" *");;
	    }
	    System.out.println();
	}
    }
    
    public static void pattern2() {
        // *
        // * *
        // * * *
        // * * * *
        // * * * * *

        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
               System.out.print(" *");;
            }
            System.out.println();
        }
        }


       public static void pattern3() {
        // 1
        // 22
        // 333
        // 4444
        // 55555

            int n=5;
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                   System.out.print(i);
                }
                System.out.println();
            }
        }




        public static void pattern4()
        // * * * * * 
        // * * * * 
        // * * * 
        // * * 
        // * 

        

        {
            int n=5;
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n-i+1;j++){
                   System.out.print("* ");;
                }
                System.out.println();
            }
            }

            public static void pattern5() {
            //      *
            //     ***
            //    *****
            //   *******
            //  *********
                int n=5;
                for(int i=1;i<=n;i++){
                    for(int j=1;j<=n-i;j++){
                       System.out.print(" ");
                    }
                        
                    for(int j=1;j<=2*i-1;j++)  {
                        System.out.print("*");
                    }
                    System.out.println();
                
            }
            }
            }







        
        
        
    


