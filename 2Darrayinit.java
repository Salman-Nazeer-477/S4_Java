class arrayinit2D {
    public static void main(String[] args){
        int a[][] = {{0, 0 , 0, 0},
                     {0, 1 , 2, 3},
                     {0, 2 , 4, 6},
                     {0, 3 , 6, 9}};
        System.out.println("Resultant Matrix");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }
}
