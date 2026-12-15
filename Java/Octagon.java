public class Octagon{
    public static void main(String[] args) {
        
        int Size = 12;

        for (int count = 0; count < Size; count ++){
            //System.out.print("*");
            for (int counter = 0; counter < count; counter++){
                for (int counts =0 counts < counter; counts++){
                System.out.print("*");
                };
            }
            System.out.println();
        }
    }
}