package h1;

public class H1_main {
    public static void main(String[] args){

        int[] myArray = {0,1,2,3,5,23,3,3,23,123,312,3,3,21,312};

        int[] tempArray = myArray.clone();


        for(int i = myArray.length; i > 0; i--){
            myArray[myArray.length - i] = tempArray[i-1];
        }

        //for(int i = 0; i < myArray.length; i++){
        //    System.out.print(myArray[i]+", ");
        //}

    }
}