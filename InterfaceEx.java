package Abstraction;

interface Student1
{
	abstract void show();
}
public class InterfaceEx implements Student1
{
	public void show()
	{
		System.out.println("Abstract method from interface is define inside child class");
	}

	public static void main(String[] args) 
	{
		InterfaceEx obj = new InterfaceEx();
		obj.show();
	}

}
