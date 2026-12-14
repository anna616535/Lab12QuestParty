public class GameCharter {
    private String name;
    private int level;

    public GameCharter(String name, int level){
        this.name=name;
        if (level<1){
            this.level=1;
        }else{
            this.level=level;
        }
    }
    public String getName(){return name;}
    public int getLevel(){return level;}

    public int attack(int power){
        if (power<1){
            power=1;
        }else if(power>10) {
            power = 10;
        }
        power=power*2;


        return power;
    }

    public String getRole(){
        return "Adventure";
    }

    public String toString(){
        return name+" (Lv "+getLevel()+") - "+getRole();
    }

}
