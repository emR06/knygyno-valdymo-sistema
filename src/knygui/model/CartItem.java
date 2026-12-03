package knygui.model;

import javafx.beans.property.FloatProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CartItem{
	private int itemID;
	private int bookID;
	private FloatProperty price;
	private StringProperty title;
	private static IntegerProperty quantity = new SimpleIntegerProperty(1);
	
	public CartItem(int iid, int bid, float price, String title) {
		this.itemID = iid;
		this.bookID = bid;
		this.price = new SimpleFloatProperty(price);
		this.title = new SimpleStringProperty(title);
	}
	
	public CartItem() {
		this(0, 0, 0, null);
	}
	
	//getters
	public int getItemID() {
		return itemID;
	}
	public int getBookID() {
		return bookID;
	}
	public float getPrice() {
		return price.get();
	}
	public String getTitle() {
		return title.get();
	}
	//setters
	public void setItemID(int id) {
		this.itemID = id;
	}
	public void setBookID(int id) {
		this.bookID = id;
	}
	public void setPrice(float p) {
		this.price.set(p);
	}
	public void setTitle(String titl) {
		this.title.set(titl);
	}
	//property getters
	public StringProperty cartTitleProperty() {
		return title;
	}
	public FloatProperty priceProperty() {
		return price;
	}
	public IntegerProperty quantityProperty() {
		return quantity;
	}
}
