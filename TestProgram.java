/*
 * Name: Juliana Bruno
 * Lab: 4
 * Title: TestProgram.java
 * Description: uses methods to change array lists with strings and integers
 * Date: 9/21/25
 */

public class TestProgram {

	public static void main(String[] args) {

		StringArrayList<String> testList = new StringArrayList<String>();
		testList.add("Alice");
		testList.add("Cher");
		testList.add("David");
		testList.add("Ellen");
		testList.add(1,"Bob");
		testList.remove(1);
		testList.add(4,"Joe");
		testList.set(2, "Hugh");
		testList.add("Grace");
		testList.add("Kyle");
		testList.traverse();
		System.out.println("the element at index 3 is " + testList.get(3));
		
		StringArrayList<Integer> testList2 = new StringArrayList<Integer>();
		testList2.add(1);
		testList2.add(2);
		testList2.add(3);
		testList2.add(4);
		testList2.add(0,5);
		
		testList2.add(6);
		testList2.add(7);
		testList2.remove(5);
		testList2.traverse();

		System.out.println();
		System.out.println("Delete range:");
		testList.deleteRange(3, 5);
		testList.traverse();
		
		
		testList.add("Cher");
		testList.add("Cher");
		testList.add("Cher");
		System.out.println();
		testList.traverse();
		System.out.println();
		System.out.println("Delete all:");
		testList.deleteAll("Cher");
		testList.traverse();
		
		testList.add("Ellen");
		testList.add("Ellen");
		testList.add("Ellen");
		System.out.println();
		testList.traverse();

		System.out.println();
		System.out.println("Index of:");
		testList.indexOf("Ellen");
		testList.indexOf("Juliana");
		
		System.out.println("Last index of:");
		testList.lastIndexOf("Ellen");
		testList.lastIndexOf("Bob");
		
		System.out.println();
		System.out.println("Delete range:");
		testList2.deleteRange(0, 2);
		System.out.println();
		testList2.traverse();
		
		testList2.add(3);
		testList2.add(3);
		testList2.add(3);
		testList2.add(3);
		
		System.out.println();
		testList2.traverse();
		System.out.println();
		System.out.println("Delete all:");
		testList2.deleteAll(3);
		testList2.traverse();
		
		testList2.add(4);
		testList2.add(4);
		testList2.add(4);
		
		System.out.println();
		testList2.traverse();
		System.out.println();
		System.out.println("Index of:");
		testList2.indexOf(4);
		testList2.indexOf(8);

		System.out.println("Last index of:");
		testList2.lastIndexOf(4);
		testList2.lastIndexOf(6);

		
	}
/* Output: 
 * 
 
0: Alice
1: Cher
2: Hugh
3: Ellen
4: Joe
5: Grace
6: Kyle
the element at index 3 is Ellen
0: 5
1: 1
2: 2
3: 3
4: 4
5: 7

Delete range:
0: Alice
1: Cher
2: Hugh
3: Grace
4: Kyle

0: Alice
1: Cher
2: Hugh
3: Grace
4: Kyle
5: Cher
6: Cher
7: Cher

Delete all:
0: Alice
1: Hugh
2: Grace
3: Kyle

0: Alice
1: Hugh
2: Grace
3: Kyle
4: Ellen
5: Ellen
6: Ellen

Index of:
The first occurance of Ellen is at an index of 4
The first occurance of Juliana is at an index of -1
Last index of:
The last occurance of Ellen is at an index of 6
The last occurance of Bob is at an index of -1

Delete range:

0: 2
1: 3
2: 4
3: 7

0: 2
1: 3
2: 4
3: 7
4: 3
5: 3
6: 3
7: 3

Delete all:
0: 2
1: 4
2: 7

0: 2
1: 4
2: 7
3: 4
4: 4
5: 4

Index of:
The first occurance of 4 is at an index of 1
The first occurance of 8 is at an index of -1
Last index of:
The last occurance of 4 is at an index of 5
The last occurance of 6 is at an index of -1

 * 
 */
	
	
	
}
