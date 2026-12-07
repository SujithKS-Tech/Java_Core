package collections_class;

import java.util.ArrayList;
import java.util.Collections;

public class example_2 {
public static void main(String[] args) {
	ArrayList<String> words=new ArrayList<String>();
	words.add("C");
	words.add("D");
	words.add("A");
	words.add("E");
	words.add("B");
	System.out.println("without sorting");
     for(String s:words) {
    	 System.out.println(s);
     }
     Collections.sort(words,Collections.reverseOrder());
     System.out.println("After Descending order sorting");
     for(String s:words) {
    	 System.out.println(s);
     }
     Collections.sort(words);
     System.out.println("After Natural sorting");
     for(String s:words) {
    	 System.out.println(s);
     }
 }
}
