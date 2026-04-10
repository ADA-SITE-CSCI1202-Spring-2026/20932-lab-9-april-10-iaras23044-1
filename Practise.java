public class Practise {
    public static void main(String[] args) {
        Integer[] intArr = {1, 2, 3, 4, 5};
        Double[] doubleArr = {1.2, 2.1, 3.5, 4.2, 5.5};
        String[] stringArr = {"Rashid", "Murad", "Miri", "Xeyal", "Nazim"};

        Integer[] evenIntArr = {1, 2, 3, 4, 5, 6};
        Double[] evenDoubleArr = {1.2, 2.1, 3.5, 4.2, 5.5, 6.6};
        String[] evenStringArr = {"Rashid", "Murad", "Miri", "Xeyal", "Nazim", "Resad"};

        printArray(intArr);
        printArray(doubleArr);
        printArray(stringArr);

        System.out.println("Printing intArr from index 1 to 3:");
        printArray(intArr, 1, 3);
        
        System.out.println("\nPrinting doubleArr from index 0 to 4:");
        printArray(doubleArr, 0, 4);
        
        System.out.println("\nPrinting stringArr from index 2 to 2:");
        printArray(stringArr, 2, 2);

        System.out.println("\nTesting exception - invalid range:");
        try {
            printArray(intArr, -1, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        
        try {
            printArray(intArr, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        
        try {
            printArray(intArr, 4, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("intArr middle: " + getMiddleElement(intArr));
        System.out.println("doubleArr middle: " + getMiddleElement(doubleArr));
        System.out.println("stringArr middle: " + getMiddleElement(stringArr));
        System.out.println("evenIntArr middle: " + getMiddleElement(evenIntArr));
        System.out.println("evenDoubleArr middle: " + getMiddleElement(evenDoubleArr));
        System.out.println("evenStringArr middle: " + getMiddleElement(evenStringArr));
        

        Integer[] emptyArr = {};
        try {
            System.out.println("Middle of emptyArr: " + getMiddleElement(emptyArr));
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        System.out.println("Max of intArr: " + getMaxElement(intArr));
        System.out.println("Max of doubleArr: " + getMaxElement(doubleArr));
        System.out.println("Max of stringArr: " + getMaxElement(stringArr));
        
    }

    public static <T>void printArray(T[] arr){
        for (T el : arr){
            System.out.println(el + " ");
        }
    }

    public static <T>void printArray(T[] arr, int lowerIndex, int upperIndex){
        if (arr == null){
            throw new IllegalArgumentException("Array cannot be null");
        }

        if (lowerIndex < 0 || lowerIndex >= arr.length){
            throw new IllegalArgumentException(String.format("Lower index %d is out of bounds. Valid range: 0 to %d", lowerIndex, arr.length - 1));
        }

        if (upperIndex < 0 || upperIndex >= arr.length){
            throw new IllegalArgumentException(String.format("Upper index %d is out of bounds. Valid range: 0 to %d", upperIndex, arr.length - 1));

        }

        if (lowerIndex > upperIndex){
            throw new IllegalArgumentException(String.format("Lower index (%d) cannot be greater than upper index (%d)", lowerIndex, upperIndex));
        }

        for (int i = lowerIndex; i <= upperIndex; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

     public static <T> T getMiddleElement(T[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        int middleIndex = arr.length / 2;
        return arr[middleIndex];
    }

    public static <T extends Comparable<T>> T getMaxElement(T[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        T max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }
        return max;
    }
}
