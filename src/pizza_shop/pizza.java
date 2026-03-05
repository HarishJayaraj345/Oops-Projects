package pizza_shop;

public class pizza {
	private int price;
	private boolean veg;
	
	private int extrachees_price =100;
	private int extratoping_price =150;
	private int backpack_price =20;
	private int basepizza;
	private boolean isextratopinsadded;
	private boolean isextracheesadded;
	private boolean takeaway;
	
	public pizza(boolean veg) {
		this.veg=veg;
		if(this.veg) {
			this.price=300;
		}
		else {
			this.price=500;
		}
		basepizza = this.price;
	}
	
	public void add_extrachees() {
	     isextracheesadded =true;
		this.price +=extrachees_price;
	}
	
	public void add_extratopings() {
		isextratopinsadded=true;
		this.price +=extratoping_price;
		
	}
	public void takeaway() {
		takeaway=true;
		this.price +=backpack_price;
		
	}
	public void getbill() {
		String bill ="";
		System.out.println("pizza base price :" +basepizza);
		if(isextracheesadded) {
			bill +="Extra chees added :" + extrachees_price +"\n";
		}
		if(isextratopinsadded) {
			bill +="Extra chees added :" +  extratoping_price +"\n";
		}
		if(takeaway) {
			bill +="Extra chees added :" + backpack_price +"\n";
		}
		
		bill += "bill :" +this.price ;
		System.out.println(bill);
		 
		
	}
	
}
