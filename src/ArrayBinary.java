public class ArrayBinary {
    public static void main(String[] args){
        int[] array = {1, 7, 12, 25, 46, 57, 67};
        int searchValue = 25;
        int low = 0, high = array.length - 1, mid = (low + high)/2;
        while (low <= high && array[mid] != searchValue){
            if(array[mid] < searchValue){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
            mid = (low + high)/2;
        }
        if (low > high){
            System.out.println("Value not found.");
        } else {
            System.out.println("Value found in index:" + mid);
        }
    }
}
