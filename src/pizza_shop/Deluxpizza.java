package pizza_shop;

public class Deluxpizza extends pizza{

	public Deluxpizza(boolean veg) {
		super(veg);
		super.add_extrachees();
		super.add_extratopings();
	}

	@Override
	public void add_extrachees() {
	}

	@Override
	public void add_extratopings() {
	}

}
