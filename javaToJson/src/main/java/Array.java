


package org.techtribe.data;

    public int[] sortArray(int[] array) {

        int [] sortedArray = array.clone();

        for (int index = 0; index < sortedArray.length; index++) {
            int smallest = sortedArray[index];
            for (int count = index+1; count < sortedArray.length; count++) {
                if (sortedArray[count] < smallest) {
                    smallest = sortedArray[count];
                    sortedArray[count] = sortedArray[index];
                    sortedArray[index] = smallest;
                }
            }
        }
        return sortedArray;
    }


    public int[] arrayIsSquared(int[] array) {

        int [] squaredArray = array.clone();
        for (int index = 0; index < squaredArray.length; index++) {
            squaredArray[index] *= squaredArray[index];
        }
        return squaredArray;
    }

    public int [] arrayIsSquaredAndSorted(int[] array) {
        int [] squaredArray = array.clone();
        return arrayIsSquared(sortArray(array));
    }
}

public class Array {




}
