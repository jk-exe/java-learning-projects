package collection;

public class NumberImpl<T extends Number>  implements NumbersGenericInterface<T> {
	public String checkOdd(T n) {
		String s = "";
		if(n.intValue() % 2 != 0) {
			s = "Odd";
		}else {
			s="Even";
		}
		return s;
	}

}
