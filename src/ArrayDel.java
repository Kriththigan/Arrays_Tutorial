public class ArrayDel {
    public static void main(String[] args){
        int[] array = {56, 78, 0, 63, 45, 23, 85};
        int num_elements = 7;
        int index_to_delete = 3;
        for (int i = index_to_delete; i < num_elements - 1; i++){
            array[i] = array[i+1];
        }
        num_elements--;
        for(int i=0; i < num_elements; i++){
            System.out.println(array[i]);
        }
    }
}
