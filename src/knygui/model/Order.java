package knygui.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Order {
	private final IntegerProperty receiptIDProp;
	private final StringProperty clientName;
	private final StringProperty clientSurname;
	private final IntegerProperty number;
	private int receiptID;
	private int custID;
	
	public Order(String name, String surname, int phone, int rid, int cid) {
		this.receiptIDProp = new SimpleIntegerProperty(rid);
		this.clientName = new SimpleStringProperty(name);
		this.clientSurname = new SimpleStringProperty(surname);
		this.number = new SimpleIntegerProperty(phone);
		this.receiptID = rid;
		this.custID = cid;
	}
	
	public Order() {
		this(null, null, 0, 0, 0);
	}
	
	//getters
	public IntegerProperty getRIDprop() {
		return receiptIDProp;
	}
	public StringProperty getClientNameProp() {
		return clientName;
	}
	public StringProperty getClientSurnameProp() {
		return clientSurname;
	}
	public int getReceiptID() {
		return receiptID;
	}
	public int getCustID() {
		return custID;
	}
	public String getClientName() {
		return this.clientName.get();
	}
	public String getClientSurname() {
		return this.clientSurname.get();
	}
	public int getNumber() {
		return this.number.get();
	}
	//setters
	public void setRIDProp(int id) {
		this.receiptIDProp.set(id);
	}
	public void setRID(int id) {
		this.receiptID = id;
	}
	public void setCID(int id) {
		this.custID = id;
	}
	public void setClientName(String name) {
		this.clientName.set(name);
	}
	public void setClientSurname(String surname) {
		this.clientSurname.set(surname);
	}
	public void setNumber(int num) {
		this.number.set(num);
	}
}
