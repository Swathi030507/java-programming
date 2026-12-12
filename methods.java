public  class methods{
    public static void main(String[] args) {
        int[] a={10,20,30};
        System.out.println("Method 1:");
        for (int i =0; i <a.length; i++){
            System.out.println(a[i]);
        }
        int[]b=new int[3];
        b[0]=56;
        b[1]=89;
        b[2]=90;
        System.out.println("Method 2:");
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);   
        }
    }
}
