package h3;

public class H3_main {
    public static void main(String[] args) {

        int[][] a = {
                {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        int input = 67676;

        for (int i = 0; i < 15; i++){
            while((input-a[0][i])>=0){
                a[1][i]++;
                input-=a[0][i];
            }
        }

        /*for(int i = 0; i < a.length; i++){
            System.out.println("");
            for(int j = 0; j < a[1].length; j++){
                System.out.print(a[i][j] + " ");
            }
        }*/

    }

}
