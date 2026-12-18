package coffeeshop;

public class Customer {
    private String name;
    private int points;
    private boolean member;

    public Customer() {
        this("Guest", 0, false);
    }

    public Customer(String name, int points, boolean member) {
        setName(name);
        setPoints(points);
        setMember(member);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.name = name;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points cannot be negative.");
        }
        this.points = points;
    }

    public boolean isMember() {
        return member;
    }

    public void setMember(boolean member) {
        this.member = member;
    }

    public int calculateDiscount() {
        if (member && points >= 100) {
            return 10;
        }
        return 0;
    }

    public void addPoints(int amount) {
        if (amount > 0 && member) {
            points += amount;
        }
    }
}
