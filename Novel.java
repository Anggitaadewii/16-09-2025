import javax.swing.text.DefaultEditorKit.InsertBreakAction;

public class Novel {
    //property/atribut/variable
    private int ISBN;
    private String title;
    private String author;
    private double price;

    //construktor
    public Novel(){
        ISBN= 0;
        title= "t";
        author= "a";
        price= 100.000;
    }
    //Konstruktor parameter
    public Novel(String t, String a, double p, int ISBN){
        title = t;
        author = a;
        price = p;
        ISBN = 0;
    }
    public void print(){
        System.out.println("ISBN: " + ISBN);
        System.out.println("title: " + title);
        System.out.println("author: " + author);
        System.out.println("price: " + price);
    }

    //Getter
    public int getMake1(){
        return ISBN;
    }
    public String getMake2(){
        return title;
    }
    public String getMake3(){
        return author;
    }
    public double getMake4(){
        return price;
    }

    // setter
    public void setISBN(int I){
        ISBN = I;
    }
    public void setTitle(String t){
        title = t;
    }
    public void setAuthor(String a){
        author = a;
 }
    public void setPrice(double p){
        price= p;
    }

    public void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("title: " + title);
        System.out.println("author: " + author);
        System.out.println("price: " + price);
    }

}
