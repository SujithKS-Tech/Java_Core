package Set.TreeSet.userdefined;

public class Mobile implements Comparable<Mobile>
{
Integer id;
String name;
Double cost;
public Mobile(int id, String name, double cost) {
	this.id = id;
	this.name = name;
	this.cost = cost;
}
@Override
public String toString() {
	return id+" "+name+" "+cost+" ";
}
//Natural or Ascending Order
@Override
public int compareTo(Mobile anothermobile) {
	return this.id.compareTo(anothermobile.id);
	//Descending order
	//return anothermobile.id-this.id;
//}
//Natural or Ascending Order
//@Override
//public int compareTo(Mobile anothermobile) {
	//return this.name.compareTo(anothermobile.name);
//}
//Descending order
//@Override
//public int compareTo(Mobile anothermobile) {
	//return anothermobile.name.compareTo(this.name);
////Natural or Ascending Order
//@Override
//public int compareTo(Mobile anothermobile){
//return this.cost.compareTo(anothermobile.cost);
//Descending order
//@Override
//public int compareTo(Mobile anothermobile){
//return anothermobile.cost.compareTo(this.cost);
}
}

