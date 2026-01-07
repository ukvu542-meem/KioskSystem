package kiosksystem;

public class User {
    private String username;
    private String password;
    private Wallet wallet;
    private Cart cart;

    // Updated constructor
    public User(String username, String password, double balance) {
        this.username = username;
        this.password = password;
        this.wallet = new Wallet(balance);
        this.cart = new Cart();
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Wallet getWallet() { return wallet; }
    public Cart getCart() { return cart; }
}
