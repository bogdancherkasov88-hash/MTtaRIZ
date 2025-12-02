class Lab2
{
    public static void main(String[] args) 
    {
        int height = 5;
        int rows = 5;
        int cols = 5;

        tree_gen tree = new tree_gen(height);
        array_gen array = new array_gen(rows, cols);

        tree.print();
        System.out.print("\n");
        
        array.printArray();
        System.out.print("\n");
    }
}