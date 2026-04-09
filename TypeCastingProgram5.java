package firstassignments;

public class TypeCastingProgram5 extends Object
{
public static void main(String[] args) 
{
	String name = "Abhi";
	if(name == "Abhi")
	{
		System.out.println("Name is valiadted");
	}
	
	Object t = new TypeCastingProgram5();
	int b = t.hashCode();
	System.out.println(b);
}
}
