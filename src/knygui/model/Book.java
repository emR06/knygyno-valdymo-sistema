/**
 * 
 */
package knygui.model;

//javafx buuuullshiiiiit
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.FloatProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleObjectProperty;
//and local date!!!
import java.time.LocalDate;

/**
 * whats this class for? you wouldnt believe this, but its for instantiating books. heh. genius
 */
public class Book {
	//basic variables
	private final StringProperty title;
	private final StringProperty author;
	private final StringProperty genre;
	private final ObjectProperty<LocalDate> releaseDate;
	private final IntegerProperty quantity;
	private final FloatProperty price;
	private final FloatProperty rating;
	private final StringProperty coverUrl;
	private final StringProperty lang;
	private int bookID;
	
	//constructors
	//"i want a 0,5l redbull" -Sun Tzu, 2026/11/30
	
	
	
	public Book(int id, String bname, String aname, String gname, String lname, String curl,
			LocalDate rdate, int quant, float pr, float rate) {
		this.title = new SimpleStringProperty(bname);
		this.author = new SimpleStringProperty(aname);
		this.genre = new SimpleStringProperty(gname);
		this.releaseDate = new SimpleObjectProperty<LocalDate>(rdate);
		this.quantity = new SimpleIntegerProperty(quant);
		this.price = new SimpleFloatProperty(pr);
		this.rating = new SimpleFloatProperty(rate);
		this.coverUrl = new SimpleStringProperty(curl);
		this.lang = new SimpleStringProperty(lname);
		this.bookID = id;
	}
	
	public Book() {
		this(0, null, null, null, null, null, null, 0, 0, 0);
	}
	
	//getters
	public String getTitle() {
		return title.get();
	}
	public String getAuthor() {
		return author.get();
	}
	public String getGenre() {
		return genre.get();
	}
	public LocalDate getDate() {
		return releaseDate.get();
	}
	public int getQuantity() {
		return quantity.get();
	}
	public float getPrice() {
		return price.get();
	}
	public float getRating() {
		return rating.get();
	}
	public float getBookID() {
		return this.bookID;
	}
	public String getLang() {
		return lang.get();
	}
	
	//setters
	public void setTitle(String title) {
		this.title.set(title);
	}
	public void setAuthor(String author) {
		this.author.set(author);
	}
	public void setGenre(String genre) {
		this.genre.set(genre);
	}
	public void setDate(LocalDate releaseDate) {
		this.releaseDate.set(releaseDate);
	}
	public void setQuantity(int quantity) {
		this.quantity.set(quantity);
	}
	public void setPrice(float price) {
		this.price.set(price);
	}
	public void setRating(float rating) {
		this.rating.set(rating);
	}
	public void setLang(String language) {
		this.lang.set(language);
	}
	public void setCurl(String url) {
		this.coverUrl.set(url);
	}
	public void setID(int id) {
		this.bookID = id;
	}
	//now listening to: Captain Royal Dominguez from the Inscryption OST
	
	public StringProperty titleProperty() {
		return title;
	}
}
