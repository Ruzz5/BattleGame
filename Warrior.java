package rizz;

import javax.swing.JOptionPane;

public class Warrior extends GameChar {
    public Warrior(String name) {
        super(name);
    }

    @Override
    public int attack() {
        JOptionPane.showMessageDialog(null, 
            name + " uses Water Breathing: First Form – Water Surface Slash! (15 dmg)");
        return 15;
    }

    @Override
    public int specialMove() {
        JOptionPane.showMessageDialog(null, 
            name + " uses Water Breathing: Sixth Form – Whirlpool! (25 dmg)");
        return 25;
    }

    @Override
    public int secretPower() {
        JOptionPane.showMessageDialog(null, 
            name + " unleashes Water Breathing: Eleventh Form – Dead Calm! (40 dmg)");
        return 40;
    }
}

