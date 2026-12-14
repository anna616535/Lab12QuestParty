public class Main {
    static void main() {
        GameCharter gm=new GameCharter("Joey", 0);
        System.out.println(gm);
        System.out.println();

        Merchant mc=new Merchant("Mia", 6, "Cookies");
        System.out.println(mc);
        System.out.println();

        Hero h=new Hero("Ash", 16, "Mage", 128);
        System.out.println(h);
        System.out.println();

        Champion c=new Champion("Robin", 20, "Warrior", 123, "Meteor Storm");
        System.out.println(c);
        System.out.println();
    }
}
