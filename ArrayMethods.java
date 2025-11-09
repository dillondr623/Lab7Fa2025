import java.util.Arrays;
/**
 *  This class is now part a two part application that will show
 *  what arrays are and how to utilize them.
 *  @author Dillon Roberto, droberto@student.sdccd.edu
 *  @version 1.0
 *  @since 08/11/2025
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
    
    /**
     *  Will get and return myArray.
     *  
     *  @return current myArray reference
     */
    public int [] getArray() {
        return myArray;
    }
    
    /**
     *  Creates and returns a copy of myArray.
     *  
     *  @return array containing copy of myArray
     */
    public int [] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }
    
    /**
     *  Finds and returns the index of the last same input value,
     *  or returns -1 if no value matches.
     *  
     *  @param value the value to find a match for
     *  @return last index of same value, or -1 if not found
     */
    public int findLast(int value) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == value) {
                return i;           //returns index if found    
            }
        }
        return -1;                  //value not a match
    }
    
    /**
     *  Finds indices of matched values to input value in myArray
     *  and returns them in an array.
     *  
     *  @param value the value to find a match for
     *  @return array with all indicies of occurances in myArray
     */
    public int[] findAll(int value) {
        int counter = 0;
        
        for (int currentVal : myArray) {
            if (currentVal == value) {
                counter++;
            }
        }
        
        int[] indices = new int[counter];
        int j = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == value) {
                indices[j] = i;
                j++;
            }
        }
        return indices;
    }
    
    /**
     *  Creates a new array that is a copy of an input inArray and
     *  returns the same value in reverse order.
     *  
     *  @param inArray input array
     *  @return reversed array
     */
    public int[] reverseArray(int[] inArray) {
        int[] reverse = new int[inArray.length];
        int j = 0;
        
        for (int i = inArray.length - 1; i >= 0; i--) {
            reverse[j] = inArray[i];
            j++;
        }
        return reverse;
    }
    
    /**
     *  prints an int array, nicely formatted
     *  
     *  @param inArray int array to print
     */
    public void print(int[ ] inArray) {
    System.out.print("{");
    int i;
    // print elements before the last, separated by commas
    for (i = 0; i < inArray.length - 1; i++) {
        System.out.print(inArray[i] + ", ");
    }
    // print last element. Careful here to handle length 0
    if (inArray.length > 0) {
        System.out.print(inArray[i]);
    }
    System.out.println("}");
    }
}