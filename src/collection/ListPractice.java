package collection;
import java.util.Scanner;
import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public class ListPractice {
	public static void main(String args[]) {
	
	    //System.out.println(obj.checkEven(10));
		ArrayList<String> studentNames = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("List Practice");
		do {
			System.out.println("Enter name");
			String str = sc.nextLine().trim();
			studentNames.add(str);
			System.out.println("Enter 1 to continue 2 to print and exit");
			int choice = sc.nextInt();
			sc.nextLine();
			if(choice!=1) {
//				for(String s:studentNames) {
//					System.out.println(s);
//				}
				Collections.sort(studentNames);
				Iterator<String> itr = studentNames.iterator();
				while(itr.hasNext()) {
				    System.out.println(itr.next());
				    
				}
				//System.out.println("enter name to remove");
				//String nameToRemove = sc.nextLine().trim();
//				Iterator<String> itr2 = studentNames.iterator();
//
//				while(itr2.hasNext()) {
//				    if(nameToRemove.equalsIgnoreCase(itr2.next())){
//				    	itr2.remove();
//				    }
//				}
				System.out.println("name in forward order");
				ListIterator<String> litr = studentNames.listIterator();
				while(litr.hasNext()) {
					String strName = litr.next();
					if(strName.equalsIgnoreCase("jai")) {
						litr.set("jaikishan");
						strName="jaikishan";
						litr.add("new name");
					}
					System.out.println(strName);
				}
				System.out.println("names in reverse order");
				while(litr.hasPrevious()) {
					String sname = litr.previous();
//					if(sname.equalsIgnoreCase("jai")) {
//						litr.set("jaikishan");
//					}
					System.out.println(sname.toUpperCase());
				}
				System.out.println(studentNames);
				break;
			}
		}while(true);
		
	}

}
