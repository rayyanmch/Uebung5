package h2;

public class H2_main {
    public static void main(String[] args) {

        int n = 24211;
        int digits = 0;

        int[] a = new int[9];

        int teiler = 10;
        while(n > 0) {
            if(n%teiler==0){
                teiler*=10;
                digits++;
            } else {
                a[9-((int)Math.log10(teiler))]++;
                n = n - (teiler/10);
            }
        }
        digits++;

        //System.out.println(digits);
        //System.out.print("|");
        //for(int i=0;i<a.length;i++){
        //    System.out.print(a[i]+"|");
        //}
    }
}
