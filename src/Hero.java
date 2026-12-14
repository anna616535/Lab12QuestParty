public class Hero extends GameCharter {
    private int heroId;
    private String heroClass="";

    public Hero(String name, int level, String heroClass, int heroId) {
        super(name, level);
        this.heroId = heroId;

        if (heroClass.equalsIgnoreCase("Warrior")) {
            this.heroClass = heroClass;
        } else if (heroClass.equalsIgnoreCase("Mage")){
            this.heroClass = heroClass;
       }else{
            this.heroClass="Warrior";
        }
    }

    public int getHeroId() {
        return heroId;
    }

    public String getHeroClass() {
        return heroClass;
    }

    @Override
    public String getRole() {
        return heroClass;
    }

    public int attack(int power){
        return super.attack(power)*2;
    }

    public String useSpecial(){
        return getName()+" has no special";
    }

    @Override
    public String toString() {
        return "#"+heroId+" "+super.toString()+"\n"+useSpecial();
    }
}
