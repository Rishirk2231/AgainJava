package AgainJava;

public class Arrays {

	public void arrayone() {

		int arr[] = {10,20,30,40,50,60};

		System.out.println(arr[2]);   // 30
		System.out.println(arr.length);  //6


		System.out.println("For loop");
		//For loop
		for(int i=0; i<arr.length; i++) {

			System.out.println(arr[i]);
		}

		System.out.println("Reverse For loop");
		//Reverse traversal
		for(int i=arr.length-1; i>=2; i--) {

			System.out.println(arr[i]);
		}

		System.out.println("Enhanced For loop");
		// Enhanced for loop
		for(int k: arr) {

			System.out.println(k);
		}	

		System.out.println("In words below and its task");
	}



	public void arrayoneanother() {

		String arr1[] = {"R","I","S","H","I"};

		System.out.println(arr1.length);
		System.out.println(arr1[1]);

		//For loop
		for(int i=0; i<arr1.length; i++) {

			System.out.println(arr1[i]);
		}

		//Reverse For loop
		for(int i=arr1.length-1; i>=0; i--) {

			System.out.println(arr1[i]);
		}

		//Enhance For loop
		for(String h : arr1) {

			System.out.println(h);
		}

	}

	public void arraytwo() {

		System.out.println("Two-Dimensional array");

		int arr[][] = {{10,20,30},{40,50,60,70},{70,80,90}};

		System.out.println(arr[2][1]);
		System.out.println(arr.length);
		System.out.println(arr[1].length);

		System.out.println("Normal for loop");
		//For loop
		for(int i=0; i<arr.length; i++) {

			for(int j=0; j<arr[i].length; j++) {

				System.out.println(arr[i][j]);
			}	
		}

		System.out.println("Reverse for loop");
		//Reverse loop
		for(int i=arr.length-1; i>=0; i--) {

			for(int j=arr[i].length-1; j>=0; j--) {

				System.out.print(arr[i][j] + " ");
			}	
			System.out.println();
		}		
	}

	public void anothertwo() {

		System.out.println("Two - dimensional array in char");

		char[][] aarr = {
				{'a', 'b', 'c'},
				{'d', 'e', 'f', 'g', 'h'},
				{'i', 'j', 'k', 'l', 'm', 'n', 'o'},
				{'p', 'q', 'r', 's', 't', 'u', 'v', 'w'}
		};

		for(int i =0; i<aarr.length; i++) {

			for(int j=0; j<aarr[i].length; j++) {

				System.out.print(aarr[i][j]+ " ");
			}
			System.out.println();
		}

		System.out.println("Reverse loop");

		for(int i=aarr.length-1; i>=0; i--) {

			for(int j=aarr[i].length-1; j>=0; j--) {

				System.out.print(aarr[i][j]+ " ");
			}
			System.out.println();
		}

		System.out.println("Enhance for loop");

		for(char[] c : aarr) {
			
               System.out.println(c);
		}

	}


	public static void main(String[] args) {


		Arrays a = new Arrays();
		a.arrayone();
		a.arrayoneanother();
		a.arraytwo();
		a.anothertwo();
	}

}
