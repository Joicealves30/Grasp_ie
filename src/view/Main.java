package view;

import model.Sale;
import model.SalePresenter;

public class Main {
	public static void main(String[] args) {
		
		
		Sale sale = new Sale();
		
		
		sale.addItem("Pileco Nobre", 30.0, 5);
		sale.addItem("Malta", 45.0, 2);
		
		
		SalePresenter presenter = new ConsoleSalePresenter();
		presenter.show(sale);
	}
}