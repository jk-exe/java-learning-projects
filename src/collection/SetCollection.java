package collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
public class SetCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EvenNumber ev = new EvenImpl();
		System.out.println(ev.checkEven(12));
		Set<String> skills = new HashSet<>();
		Set<String> skills2 = new HashSet<>();
		String skillsArray[]={"java","Php","Jquery","Angular","Mysql","Qdrant"};
		String skillsArray2[]={"Mongo Db","Mysql","Oracle","Qdrant"};
		for(String s : skillsArray){
			skills.add(s);
		}
		for(String s2 : skillsArray2){
			skills2.add(s2);
		}
		System.out.println("Traversal of Set Collection");
		for(String k:skills) {
			System.out.println(k);
		}
		//System.out.println("Merging two set array");
		//skills.addAll(skills2);
		System.out.println("Traversal using iterator");
		Iterator<String> itr = skills.iterator();
		while(itr.hasNext()) {
			String sname = itr.next();
			System.out.println(sname);
		}
		System.out.println("Common Skills");
		//skills2.retainAll(skills);
		System.out.println(skills2);
		skills2.removeAll(skills);
		System.out.println("After removing all matching elements");
		System.out.println(skills2);
		
		
	}

}
