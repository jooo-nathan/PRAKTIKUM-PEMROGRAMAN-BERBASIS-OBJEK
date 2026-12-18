class Product {
    private final String itemName;
    private final float price;
    static int totBrg = 0;

    public Product (String itemName, float price) {
        this.itemName = itemName;
        this.price = price;
        // Menjumlah total barang dengan menambah variable totBrg
        // setiap pembuatan objek
        totBrg++;
    }

    public float total(int quantity) {
        return price * quantity;
    }
    public String getName() {
        return itemName;
    }
    // Membuat method utk menghitung total belanjaan
    // Bertipe void karena tidak memerlukan perhitungan
    // Hanya cetak cetak saja
    public static void totalBelanjaan() {
        System.out.println("Total belanjaan = " + totBrg);
    }
}
public class OOP {
    public static void main(String[] args) {
        Product product1 = new Product("Coffee", 120000.0f);
        Product product2 = new Product("Sugar", 30000.0f);
        Product product3 = new Product("Tea", 20000.0f);
        
        System.out.println(product1.getName() + ": " + product1.total(3));
        System.out.println(product2.getName() + ": " + product2.total(1));
        System.out.println(product3.getName() + ": " + product3.total(5));

        Product.totalBelanjaan();
    }
}

