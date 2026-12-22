package OOP;

abstract class Weapon {
    protected String name;

    Weapon(String name) {
        this.name = name;
    }

    abstract void use();
}

class M416Rifle extends Weapon {
    M416Rifle(String name) {
        super(name);
    }

    @Override
    void use() {
        System.out.println("firing with " + name);
    }
}

class AwmSniper extends Weapon {
    AwmSniper(String name) {
        super(name);
    }

    @Override
    void use() {
        System.out.println("firing with " + name);
    }
}

class Grenade extends Weapon {
    Grenade(String name) {
        super(name);
    }

    @Override
    void use() {
        System.out.println("throwing " + name);
    }
}

public class pubgdemo {
    public static void main(String[] args) {
        Weapon w1 = new M416Rifle("m416");
        w1.use();
        Weapon w2 = new AwmSniper("awm");
        w2.use();
        Weapon w3 = new Grenade("grenade");
        w3.use();
    }
}
