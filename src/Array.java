
public class Array {
	public static void main(String[] args) {
		//basicArray();
		arrayWithCustomObjects();
	}
	private static void arrayWithCustomObjects()
	{
	   
	    Book[] books = new Book[3];
	    books[0] = new Book(1, "Java", 500);
	    books[1] = new Book(2, "Python", 400);
	    books[2] = new Book(3, "C++", 300);

	    
	    for (int i = 0; i < books.length; i++) {
	        books[i].display();
	    }
	}
}

//		int[] numbers = {10,20,30,40,50};
//		System.out.println(numbers[2]);
//	}
//
//}
