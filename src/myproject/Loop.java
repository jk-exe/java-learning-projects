package myproject;

public class Loop {
	
	int a = 0;
	int b = 0;
	//this(12,13);
	Loop(int x){
		this.a= x;
	}
	Loop(int a,int b){
		this.a=a;
		this.b=b;
	}
	public int add(){
		return this.a + this.b; 
	}
	public int sub() {
		return this.a - this.b;
	}
	int mul() {
		return this.a * this.b;
	}
	int divide() {
		return this.a/this.b;
	}
	
	
}
