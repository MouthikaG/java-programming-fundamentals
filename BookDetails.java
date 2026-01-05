class BookDetails {
    String title;
    String author;

    public static void main(String[] args) {
        BookDetails b = new BookDetails();
        b.title = "Java";
        b.author = "James";
        System.out.println(b.title + " by " + b.author);
    }
}
