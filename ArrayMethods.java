import java.util.Arrays;

/**
 * ArrayMethods holds an int array and has methods to count, sum, average,
 * search, copy, and reverse it.
 *
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-11-29
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    /**
     * Creates an ArrayMethods object with the default array.
     */
    public ArrayMethods()
    {
    }

    /**
     * Counts the number of values in the array.
     *
     * @return the number of values
     */
    public int count()
    {
        int counter = 0;
        for (int num : myArray)
            counter++;
        return counter;
    }

    /**
     * Adds up all the values in the array.
     *
     * @return the sum of the values
     */
    public int sum()
    {
        int total = 0;
        for (int num : myArray)
            total += num;
        return total;
    }

    /**
     * Calculates the average of the values in the array.
     *
     * @return the average
     */
    public double average()
    {
        return (double) sum() / count();
    }

    /**
     * Finds the largest value in the array.
     *
     * @return the largest value
     */
    public int findMax()
    {
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > max)
                max = myArray[i];
        }
        return max;
    }

    /**
     * Finds the index of the largest value in the array.
     *
     * @return the index of the largest value
     */
    public int findIndexOfMax()
    {
        int maxIndex = 0;
        for (int i = 1; i < myArray.length; i++)
        {
            if (myArray[i] > myArray[maxIndex])
                maxIndex = i;
        }
        return maxIndex;
    }

    /**
     * Prints an int array.
     *
     * @param inArray int array to print
     */
    public void print(int[] inArray)
    {
        System.out.print("{");
        int i;
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }

    /**
     * Finds the last (right most) index of a value.
     *
     * @param key the value to search for
     * @return the last index of key, or -1 if not found
     */
    public int findLast(int key)
    {
        for (int i = myArray.length - 1; i >= 0; i--)
        {
            if (myArray[i] == key)
                return i;
        }
        return -1;
    }

    /**
     * Finds every index where a value appears.
     *
     * @param key the value to search for
     * @return an array of the indexes, or an empty array if not found
     */
    public int[] findAll(int key)
    {
        int matches = 0;
        for (int num : myArray)
        {
            if (num == key)
                matches++;
        }

        int[] indexes = new int[matches];
        int pos = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (myArray[i] == key)
            {
                indexes[pos] = i;
                pos++;
            }
        }
        return indexes;
    }

    /**
     * Returns the array.
     *
     * @return myArray
     */
    public int[] getArray()
    {
        return myArray;
    }

    /**
     * Makes a copy of the array using Arrays.copyOf().
     *
     * @return a copy of myArray
     */
    public int[] copyArray()
    {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Reverses the order of an array.
     *
     * @param inArray the array to reverse
     * @return a new array in reverse order
     */
    public int[] reverseArray(int[] inArray)
    {
        int[] newArray = new int[inArray.length];
        for (int i = 0; i < inArray.length; i++)
            newArray[i] = inArray[inArray.length - 1 - i];
        return newArray;
    }
}