package test;

// Parent class
class Wonder {
    void display() {
        System.out.println("This is a world wonder");
    }
}

class TajMahal extends Wonder {
    @Override
    void display() {
        System.out.println("Taj Mahal - Agra, India");
    }
}


class GreatWall extends Wonder {
    @Override
    void display() {
        System.out.println("Great Wall of China - China");
    }
}

class ChristRedeemer extends Wonder {
    @Override
    void display() {
        System.out.println("Christ the Redeemer - Rio de Janeiro, Brazil");
    }
}

class MachuPicchu extends Wonder {
    @Override
    void display() {
        System.out.println("Machu Picchu - Peru");
    }
}

class ChichenItza extends Wonder {
    @Override
    void display() {
        System.out.println("Chichen Itza - Yucatan, Mexico");
    }
}

class Colosseum extends Wonder {
    @Override
    void display() {
        System.out.println("Colosseum - Rome, Italy");
    }
}

class Petra extends Wonder {
    @Override
    void display() {
        System.out.println("Petra - Jordan");
    }
}

// Main class
public class Hw11 {
    public static void main(String[] args) {

        
        Wonder w;

        w = new TajMahal();
        w.display();
        
        w = new GreatWall();
        w.display();

        w = new ChristRedeemer();
        w.display();

        w = new MachuPicchu();
        w.display();

        w = new ChichenItza();
        w.display();

        w = new Colosseum();
        w.display();

        w = new Petra();
        w.display();
    }
}