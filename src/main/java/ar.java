public class ar {
    public static void main(String[] args){


    int[] x = {1,2,3,4,6,7};
    int target = 5;

    for(int i=0; i < x.length;i++ ){
        for (int j=0; j< x.length; j++){
            if (x[i]+x[j] == target){
                System.out.println(x[i]+ " + "  + x[j]+" = "+ target);
            }
        }
    }

    }
}
