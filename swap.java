class swap{
    public static void main(String[] args) {
        int a = 4;
        int b = 2;
        int temp;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        temp = a;   
        a = b;
        b = temp;       
        System.out.println("After swapping: a = " + a + ", b = " + b);
        
    }
}