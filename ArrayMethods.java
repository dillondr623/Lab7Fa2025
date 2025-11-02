import java.util.Arrays;
/**
 *  This class is one part of a two part application that will show
 *  what arrays are and how to utilize them.
 *  @author Dillon Roberto, droberto@student.sdccd.edu
 *  @version 1.0
 *  @since 01/11/2025
 */
public class ArrayMethods {
    //this array will demonstrate the various methods in this part
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     *  Counts the number of values in myArray, using an enhanced
     *  for loop.
     *
     *  @return the number of values in myArray
     */
    public int count() {
        int count = 0;
        
        //enhanced for loop will cycle through each value
        for (int value : myArray) {
            count++;                //each cycle add to a counter
        }
        
        return count;
    }

    /**
     *  Calculate the sum of all of the values in myArray.
     *
     *  @return sum of of all values in array
     */
    public int sum() {
        int total = 0;
        
        for (int value : myArray) {
            total += value;         //adds value to each previous 
        }
        
        return total;
    }

    /**
     *  Calculates the average of the values in myArray.
     *
     *  @return the average as a double
     */
    public double average() {
        //first converts sum() and count() to double types
        double sumOfValues = sum();
        double numOfValues = count();
        return sumOfValues / numOfValues;
    }

    /**
     *  Finds the maximum value in myArray.
     *
     *  @return the largest value in myArray
     */
    public int findMax() {
        int max = myArray[0];
        
        for (int value : myArray) {
            if (value > max) {
                max = value;
            }
        }
        
        return max;
    }
    
    /**
     *  Finds the index of the maximum value in myArray. If the 
     *  maximum occurs multiple times, the first(left-most) index
     *  is returned.
     *
     *  @return index of the largest value in myArray
     */
    public int findIndexOfMax() {
        int max = myArray[0];
        int indexOfMax = 0;

        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
                indexOfMax = i;     //stays at first occurance
            }
        }
        
        return indexOfMax;
    }
}