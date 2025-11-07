package model;

import java.util.ArrayList;
import java.util.List;

public class Sale {
	private List<SaleItem> items;
	
	public Sale () {
		items = new ArrayList<>();
	}
	
	public boolean addSaleItem (SaleItem item) {
		// Validações
		if (item == null) 
			throw new IllegalArgumentException("Item de venda inválido.");
		
		return items.add(item);	
	}
	
	
	public void addItem(String productDescription, double price, int amount) {
		Product product = new Product(productDescription, price);
		
		SaleItem item = new SaleItem(product, amount);
		
		this.addSaleItem(item);
	} //mudei aq
	
	
	public double getTotalAmount() {
		double totalAmount = 0;
		
		for (SaleItem saleItem : items)
			totalAmount += saleItem.getTotalAmount();
		
		return totalAmount;
	}
	
	public List<SaleItem> getItems() {
		return items;
	}
	
}
