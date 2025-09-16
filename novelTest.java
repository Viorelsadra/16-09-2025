public class novelTest {
    public static void main(String[] args) {
        novel novel1 = new novel("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 971, 10.99);
        novel novel2 = new novel("To Kill a Mockingbird", "Harper Lee", "Fiction", 978, 7.99);
        novel novel3 = new novel("1984", "George Orwell", "Dystopian", 974, 9.99);

        System.out.println("Detail Novel 1:");
        novel1.display();
        System.out.println();

        System.out.println("Detail Novel 2:");
        novel2.display();
        System.out.println();

        System.out.println("Detail Novel 3:");
        novel3.display();
    }
}
