package pizza_shop;

public class Main {

	public static void main(String[] args) {
		
		pizza basepizza = new pizza(true);
//		      basepizza.add_extratopings();
//		      basepizza. add_extrachees();
//		      basepizza.takeaway();
//		      basepizza.getbill();
		Deluxpizza dp =new Deluxpizza(true);
		           dp.takeaway();
		           dp.getbill();
		          
		
	}

}


 /*         there is two pizza normal pizza and duluxpizza  
  * 
  *         the noraml pizza has two varient veg and non veg both has differ price
  *         we have choice that add extra topings or chees these has some extra charge
  *          
  *         the dulux pizza has two varient veg and non veg
  *         the dulux pizza come defaultly by extra chees and topings like readymade pizza
  *         
  *         there is option for take away this extra charge 
  *         bill that show what we have ordered
  *         
  *          */
