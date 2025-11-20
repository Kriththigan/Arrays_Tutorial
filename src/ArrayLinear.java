public class ArrayLinear {
    public static void main(String[] args){
        int[] array = {1, 12, 7, 25, 67, 46, 57};
        int searchValue = 25;
        int index = 0;
        while (index < array.length && array[index] != searchValue){
            index++;
        }
        if (index == array.length){
            System.out.println("Value not found");
        } else {
            System.out.println("Value found in index:" + index);
        }
    }
}
