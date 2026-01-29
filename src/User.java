public class User {
    private String name;
    private String email;
    private long mobile;
    private String password;

    public User(String name, String email, long mobile, String password) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", mobile=" + mobile +
                ", password='" + password + '\'' +
                '}';
    }
}
