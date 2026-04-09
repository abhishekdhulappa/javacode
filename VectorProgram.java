package firstassignments;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class VectorProgram
{
	public static void main(String[] args) {
	Vector <Integer> i = new Vector <Integer> ();
	i.addElement(10);
	i.addElement(20);
	i.addElement(30);
	i.addElement(40);
	System.out.println(i);
	
	Iterator<Integer> s = i.iterator();
	while(s.hasNext())
	{
		System.out.println(s.next());
	}
	ListIterator<Integer> t = i.listIterator();
	while(t.hasNext())
	{
		System.out.println(t.next());
	}
	Enumeration<Integer> e = i.elements();
	
	while(e.hasMoreElements())
	{
		System.out.println(e.nextElement());
	}
}
}