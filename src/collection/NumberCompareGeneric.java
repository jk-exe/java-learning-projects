package collection;

public class NumberCompareGeneric <T extends Comparable<T>>{
	public T checkGreater(T a, T b) {
		if(a.compareTo(b) < 0 ) {
			return b;
		}
		return a;
	}

}
