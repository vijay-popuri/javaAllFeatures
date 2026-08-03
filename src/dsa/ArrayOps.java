package dsa;

public class ArrayOps {

	public static void main(String ar[]) {
		int a[] = new int[100];

		a[0] = 1;
		a[1] = 2;
		a[2] = 3;
		a[3] = 5;

//		addElementFirst(a, 5, 3);
//		addElementEnd(a, 4,3);
//		addElementAtPos(a, 9, 3, 2);
//		deleteFirst(a, 3);
//		deleteEnd(a,3);
//		deleteAtPosition(a, 2, 4);
	}

	public static void addElementFirst(int a[], int ele, int size) {
		size++;
		for (int i = size; i >= 1; i--) {
			a[i] = a[i - 1];
		}
		a[0] = ele;
		for (int i = 0; i < size; i++) {
			System.out.print(a[i] + " ");
		}

	}

	public static void addElementEnd(int a[], int ele, int size) {
		System.out.println(size + "size is ");
		a[size] = ele;
		size++;
		for (int i = 0; i < size; i++) {
			System.out.print(a[i] + " ");
		}

	}

	public static void addElementAtPos(int a[], int ele, int size, int pos) {
		size++;
		for (int i = size - 1; i >= pos - 1; i--) {
			a[i] = a[i - 1];
		}
		a[pos - 1] = ele;
		for (int i = 0; i < size; i++) {
			System.out.print(a[i] + " ");
		}

	}

	public static void deleteFirst(int a[], int size) {
		for (int i = 0; i < size; i++) {
			a[i] = a[i + 1];
		}
		size--;

		for (int i = 0; i < size; i++) {
			System.out.print(a[i] + " ");
		}

	}

	public static void deleteEnd(int a[], int size) {
		size--;
		for (int i = 0; i < size; i++) {
			System.out.print(a[i] + " ");
		}

	}

	public static void deleteAtPosition(int a[], int pos, int size) {
		for (int i = pos - 1; i < size; i++) {
			a[i] = a[i + 1];
		}
		size--;
		for (int i = 0; i < size; i++) {
			System.out.print(a[i] + " ");
		}

	}

}
