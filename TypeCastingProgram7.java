package firstassignments;

public class TypeCastingProgram7 extends Object
{
public static void main(String[] args) 
{
	String name = "Abhi";
	if(name == "Abhi")
	{
		System.out.println("Name is valiadted");
	}
	
	Object t = new TypeCastingProgram7();
	int b = t.hashCode();
	System.out.println(b);
	
	TypeCastingProgram7 r = (TypeCastingProgram7) t;
	System.out.println(r);
}
}
