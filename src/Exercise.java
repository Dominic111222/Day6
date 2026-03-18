import java.util.Arrays;

//public class Exercise {
//public static void main(String[] args) {
//	int[] arr = {10, 20, 30,30,20};
//	int n = arr.length;
//	
//	int[] rev = new int[n];
//
//	for (int i = 0; i < n; i++) {
//	    rev[i] = arr[n - 1 - i];
//	}
//	for (int i = 0; i < n; i++) {
//	    System.out.print(rev[i] + " ");
//	}
//	System.out.println();
//	System.out.println("Reversed Array"+Arrays.toString(rev));
//}
//}
//	        int first = Integer.MIN_VALUE;
//	        int second = Integer.MIN_VALUE;
//
//	        for (int num : arr) {
//	            if (num > first) {
//	                second = first;   
//	                first = num;    
//	            } 
//	            else if (num > second && num != first) {
//	                second = num;
//	            }
//	        }
//	        System.out.println("Second Largest: " + second);
//	    }
//	}

	
//	import java.util.HashMap;
//
//	public class FindDuplicates {
//	    public static void main(String[] args) {
//	        int[] arr = {10, 20, 10, 30, 20, 10};
//
//	        HashMap<Integer, Integer> map = new HashMap<>();
//	        for (int num : arr) {
//	            map.put(num, map.getOrDefault(num, 0) + 1);
//	        }
//
//	       
//	        for (int key : map.keySet()) {
//	            if (map.get(key) > 1) {
//	                System.out.println(key + " occur " + map.get(key) + " times");
//	            }
//	        }
//	    }
//	}

public class Exercise {
	public static void main(String[] args) {

int[] arr = {10, 20, 30, 40, 50};
int n = arr.length;

int last = arr[n - 1];
for (int i = n - 1; i > 0; i--) {
    arr[i] = arr[i - 1];
}


arr[0] = last;


for (int num : arr) {
    System.out.print(num + " ");
}
	}
}


//import java.util.Arrays;
//
//public class Exercise {
//    public static void main(String[] args) {
//
//        int[] arr = {10, 20, 30, 25};
//
//        int secondLargest = Arrays.stream(arr)
//                .boxed()                 // int → Integer
//                .distinct()              // remove duplicates
//                .sorted((a, b) -> b - a) // descending order
//                .skip(1)                 // skip largest
//                .findFirst()             // get second largest
//                .orElse(-1);             // default if not found
//
//        System.out.println("Second Largest: " + secondLargest);
//    }
//}