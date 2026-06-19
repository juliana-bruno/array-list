/*
 * Name: Juliana Bruno
 * Lab: 4
 * Title: StringArrayList.java
 * Description: implements methods of an array class
 * Date: 9/21/25
 */

import java.util.Arrays;

public class StringArrayList<E> implements MyList<E> {

	private E[] theData;
	private static final int INITIAL_CAPACITY = 5;
	private int capacity = 0; //current size of internal array
	private int size = 0; //num of elements on the list
	
	public StringArrayList() {
		theData = (E[])new Object[INITIAL_CAPACITY];
		capacity = INITIAL_CAPACITY;
	}//end of method

	private void reallocate() {
		capacity = capacity * 2;
		theData = Arrays.copyOf(theData, capacity);
		//create a new internal array with double capacity
		//copy existing elements to the new internal array
	}//end of method
	
	@Override
	public void add(int index, E value) {
		if(index <0 || index > size)
			throw new ArrayIndexOutOfBoundsException(index);
		
		if(size >= capacity) {
			//internal array is full
			reallocate();
		}

		//shifting existing elements 
		for (int i = size-1; i>=index; i--) {
			theData[i+1] = theData[i];
			//to make a room for the new element, shifting 
			//starts from the end of the current list
		}
		
		theData[index] = value;
		size++;
	}//end of method
	
	public void traverse() {
		for (int i = 0 ; i < size; i++) {
			System.out.println(i + ": " + theData[i]);
		}
	}//end of method

	@Override
	public void add(E value) {
		if (size < capacity) {
			theData[size] = value; 
			size++;
		}
		else {
			reallocate();
			theData[size] = value; 
			size++;
		}
			

	}//end of method

	@Override
	public E remove(int index) {
		if(index <0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException(index);
		}
		E oldValue = theData[index];
		for(int i=index+1; i<size; i++) {
			theData[i-1] = theData[i];
			//to fill in the gap, shifting should 
			//start at position next to the index
		}
		size--;
		return oldValue;
	}//end of method

	@Override
	public E set(int index, E value) {
		if(index <0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException(index);
		}
		E oldValue = theData[index];
		theData[index] = value;
		return oldValue;
	}//end of method

	@Override
	public E get(int index) {
		if(index <0 || index >= size) {
			throw new ArrayIndexOutOfBoundsException(index);
		}
		return theData[index];
	}//end of method

	public void deleteRange(int fromIndex, int toIndex) {
		//Removes from this list all of the elements whose index is between fromIndex, inclusive, and toIndex, exclusive
		if(fromIndex <0 || toIndex >= size) {
			throw new ArrayIndexOutOfBoundsException(toIndex);
		}
		
		for (int i = fromIndex; i<toIndex; i++) {
			for (int j = fromIndex+1; j<size; j++) {
				theData[j-1] = theData[j];
			}
			size--;
		}
		
	}//end of method
	
	public void deleteAll(E str) {
		//Removes from this list all of its elements whose values are str
		for (int i = size; i > 0; i--) {
			if (str.equals(theData[i])) {
				remove(i);
			}
		}
	}//end of method
	
	public int indexOf(E str) {
		//The method returns the first occurrence of a given element, or returns -1 in case the element is not on the list
		int indexOfElement = -2;		
		
		do {
			for (int i = 0; i < size; i++) {
				if (str.equals(theData[i])) {
					indexOfElement = i;
					break;
				} else {
					indexOfElement = -1;
				}
			}//end of for loop
			
		} while (indexOfElement == -2);
		
		System.out.println("The first occurance of " + str + " is at an index of " + indexOfElement);
		return indexOfElement;
	}//end of method
	
	public int lastIndexOf(E str) {
		//The method returns the last occurrence of a given element, or returns -1 in case the element is not on the list
		int indexOfElement = -1;

		for (int i = 0; i < size; i++) {
			if (str.equals(theData[i])) {
				indexOfElement = i;
			}
		}//end of for loop
		System.out.println("The last occurance of " + str + " is at an index of " + indexOfElement);
		return indexOfElement;

	}//end of method
	
	

}
