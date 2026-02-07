package compeshive;
class Account
{
	double balance;
	double interest;
	Account(double balance,double interest)
	{
		this.balance=balance;
		this.interest=interest;
	}
	public void calculate() {
		// TODO Auto-generated method stub
		double interest1=(balance+interest)/100;
		balance+=interest1;
		System.out.println("Total interest added "+interest1);
		System.out.println("Total Balace: "+balance);
	}
}
class savings extends Account
{

	savings(double balance, double interest) {
		super(balance, interest);
		// TODO Auto-generated constructor stub
	}
	void calucate()
	{
		double interest1=(balance*interest)/100;
		interest1+=50;
		balance+=interest;
		
		System.out.println("Savings Account Interest :" +interest1);
		System.out.println("Total balnce: "+balance);
	}
}
class currentaccount extends Account
{
	currentaccount(double balance, double interest) {
		super(balance, interest);
		// TODO Auto-generated constructor stub
	}
	void Calucalte()
	{
		double interest1=(balance+interest)/100;
		balance+=interest1;
		System.out.println("Total interest added "+interest1);
		System.out.println("Total Balace: "+balance);
	}
}
public class comp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("---Account---");
		Account acc=new Account(1000,5);
		acc.calculate();
		System.out.println("---savings---");
		savings sav=new savings(3000,4);
		sav.calculate();
		System.out.println("---currentaccount---");
		currentaccount cacc=new currentaccount(1000,5);
		cacc.calculate();
	}

}
