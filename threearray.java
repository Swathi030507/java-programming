public class threearray {
    public static void main(String[] args) {
        int[][][] arr={
            {
                {10,20,58},
                {30,40,54},
                {60,36,35}
            },{
                {50,60,52},
                {70,80,25},
                {26,87,54}
            }
        };
        System.out.println("first block");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println("next block;");
        }
        
    }
}
