package firstassignments;

public class TypeCastingProgram6 extends Object
{
public static void main(String[] args) 
{
	String name = "Abhi";
	if(name == "Abhi")
	{
		System.out.println("Name is valiadted");
	}
	
	Object t = (Object) new TypeCastingProgram6();
	int b = t.hashCode();
	System.out.println(b);
}
}

