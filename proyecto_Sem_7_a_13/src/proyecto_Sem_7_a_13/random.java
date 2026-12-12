package proyecto_Sem_7_a_13;

public class random {

		import java.util.Arrays;
		import java.util.concurrent.ThreadLocalRandom;
		
		    public static void quicksort(int[] arr) {
		        quicksort(arr, 0, arr.length - 1);
		    }

		    private static void quicksort(int[] arr, int lo, int hi) {
		        while (lo < hi) {
		            int pivot = arr[ThreadLocalRandom.current().nextInt(lo, hi + 1)];
		            int lt = lo, i = lo, gt = hi;

		        
		            while (i <= gt) {
		                if (arr[i] < pivot) {
		                    swap(arr, lt++, i++);
		                } else if (arr[i] > pivot) {
		                    swap(arr, i, gt--);
		                } else {
		                    i++;
		                }
		            }

		            if (lt - lo < hi - gt) {
		                quicksort(arr, lo, lt - 1);
		                lo = gt + 1;
		            } else {
		                quicksort(arr, gt + 1, hi);
		                hi = lt - 1;
		            }
		        }
		    }

		    private static void swap(int[] arr, int a, int b) {
		        int tmp = arr[a];
		        arr[a] = arr[b];
		        arr[b] = tmp;
		    }

		    public static void main(String[] args) {
		        int[] datos = {5, 3, 8, 1, 9, 3, 7, 2, 5, 5};
		        quicksort(datos);
		        System.out.println(Arrays.toString(datos)); // [1, 2, 3, 3, 5, 5, 5, 7, 8, 9]
		    
	      
		
		    
		
 	
}
