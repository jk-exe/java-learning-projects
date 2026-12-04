package Lambda;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.*;
public class LambdaMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//LambdaInterFace lmb = (a,b)->(a+b);
		LambdaInterFace lmb = (a,b)->{
			return a+b;
		};
		System.out.println(lmb.add(5, 9));
		
		SeriesLambda lobj = (n)->{
			List<Integer> list = new ArrayList();
			for(int i = 1;i<=n;i++) {
				list.add(i*2);
			}
			return list;
		};
		//System.out.println(lobj.EvenNumbrList(51));
		List<Integer> st = lobj.EvenNumbrList(11);
		for(Integer t:st) {
			System.out.println(t);
		}
		NumberInterface nm = new NumberInterface() {
			public int checkEven(int n) {
				return n%2==0 ? 1 : 0;
			}
			public int multiply(int x) {
				return x*x;
			}
			
		};
		
		System.out.println(nm.multiply(12));
		System.out.println(nm.checkEven(152)); 
		
		List<Integer> str = Arrays.asList(1,2,3,4,5,6,7);
		Stream<Integer> strOff = Stream.of(3,2,5,8,12);

		List<Integer> evenNumbers = str.stream()
		        .filter(n -> n % 2 == 0)
		        .collect(Collectors.toList());
		List<Integer> oddNumbers = str.stream()
									.filter(n->n%2==1)
									.collect(Collectors.toList());
		//List<Integer> addOne=strOff.map(n->n+1)
				//.collect(Collectors.toList());
		List<Integer> addOnlyEven = strOff.map(n->{
				if(n%2==0) 
				{
					n=n+2;
				}  else 
				{
				    n=n+3;
				}
				return n;
		}).collect(Collectors.toList());
		
		List<String> nameList = Arrays.asList("jai","arun","sohan");
		nameList.stream()
		.filter(n->n.length()>3).forEach(n->System.out.println(n));
		System.out.println("Upper case names");
		nameList.stream().map(n->n.toUpperCase()).forEach(n->System.out.println(n));
		List<String> unames = nameList.stream()
		        .map(n -> n.toUpperCase())
		        .collect(Collectors.toList());System.out.println(evenNumbers);
		  for(String s:unames){
			  System.out.println(s);
		  }
//		System.out.println(oddNumbers);
//		System.out.println(addOnlyEven);
		  	
		  System.out.println("Find greater number from 40");
		List<Integer> numbers = Arrays.asList(12, 25, 30, 45, 50, 65, 70, 85);
		numbers.stream().filter(n->n>40).forEach(n->System.out.println(n));
		List<Integer> gnum = numbers.stream().filter(n->n>40).collect(Collectors.toList());
		System.out.print(gnum);
		
		List<String> nameList1 = Arrays.asList("jai","arun","sohan","rajpal das","gonu jha","tony stark");
		List<String> nameUp= nameList1
				.stream()
				.sorted(Comparator.reverseOrder())
				.filter(n->n.length() > 4)
				.map(n->n.toUpperCase())
				.collect(Collectors.toList());
		System.out.println(nameUp);
		System.out.println("Remove Duplicae Ids");
		List<Integer> ids = Arrays.asList(101, 102, 101, 103, 104, 102, 105, 103);
		ids.stream().distinct().forEach(n->System.out.println(n));
		List<Integer> distinctIds = ids.stream().distinct().collect(Collectors.toList());
		System.out.println(distinctIds);
	}

}
