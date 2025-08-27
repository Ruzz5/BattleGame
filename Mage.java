package rizz;

import javax.swing.JOptionPane;

public class Mage extends GameChar {
    public Mage(String name) {
        super(name);
    }

    @Override
    public int attack() {
        JOptionPane.showMessageDialog(null, 
            name + " uses Flame Breathing: First Form – Flame Dance! (20 dmg)");
        return 20;
    }

    @Override
    public int specialMove() {
        JOptionPane.showMessageDialog(null, 
            name + " uses Flame Breathing: Fourth Form – Blooming Flame Undulation! (30 dmg)");
        return 30;
    }

    @Override
    public int secretPower() {
        JOptionPane.showMessageDialog(null, 
            name + " unleashes Flame Breathing: Ninth Form – Rengoku! (45 dmg)");
        return 45;
    }
}

