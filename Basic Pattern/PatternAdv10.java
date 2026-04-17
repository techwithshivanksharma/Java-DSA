public class PatternAdv10 {

    public static void main(String[] args) {

        int n=7;
        
        for(int i=0;i<4;i++){
            for(int j=0; j<n;j++){
                if(j <= i || j >= n-i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println(" ");
        }
        for(int i=3;i>=0;i--){
            for(int j=0; j<n;j++){
                if(j <= i || j >= n-i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println(" ");
        }
    }
}