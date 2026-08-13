package nonstaticinitializer;

public class Customer
{
int cid;
String sname="Hii";
//IIB-1
{
	System.out.println(1+1);
}
//IIB-2
{
	System.out.println(5-1);
}
//constructor
Customer(int cid,String sname){
	this.cid=cid;
	this.sname=sname;

}

}
