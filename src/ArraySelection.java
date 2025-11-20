public class ArraySelection {
    public static void main(String[] args){
        int[] array = {1, 12, 7, 25, 67, 46, 57};
        int minIndex, temp;
        for(int start = 0; start < array.length - 1; start++){
            minIndex = start;
            for(int i = start + 1; i <= array.length - 1; i++){
                if(array[i] < array[minIndex]){
                    minIndex = i;
                }
            }
            temp = array[start];
            array[start] = array[minIndex];
            array[minIndex] = temp;
        }
    }
}
