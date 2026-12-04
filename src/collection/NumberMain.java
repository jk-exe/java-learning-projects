package collection;

import java.util.function.Predicate;

public class NumberMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NumbersGenericInterface<Integer> obj = new NumberImpl<>(); 
		NumbersGenericInterface<Double> obj1 = new NumberImpl<>();

		System.out.println(obj1.checkOdd(20.0));
		System.out.println(obj1.checkOdd(15.0));
		System.out.println(obj.checkOdd(12));
		
		NumberCompareGeneric on = new NumberCompareGeneric();
		System.out.println(on.checkGreater(1, 2));
		
		Predicate<Integer> p = new Predicate<Integer>() {

		    @Override
		    public boolean test(Integer num) {
		        return num % 2 == 0;
		    }
		};

		System.out.println(p.test(10)); // true

	}

}
