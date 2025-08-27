package rizz;


public abstract class GameChar {
    protected String name;
    protected int hp;

    public GameChar(String name) {
        this.name = name;
        this.hp = 100;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    public int getHP() {
        return hp;
    }

    public String getName() {
        return name;
    }

  
    public abstract int attack();
    public abstract int specialMove();
    public abstract int secretPower();
}

