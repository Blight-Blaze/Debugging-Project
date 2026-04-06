//I saw that Michael once coded dragon objects that could be used to fight each other. This was partially inspired by that concept.
//I made this way harder and convaluted than it nedded to be.
public class Drake {
    int Score = 0;
    String Name;// The name of the drake
    String Color;// What color it is. May or may not matter later.
    int Stage;// 0-5 how old it is. 0-1 hatchling, 2-3 drake, 4-5 dragon. will determine somthing latter.
    int MaxHP;// Max HP
    int HP;// Health Points
    int DP;// Defense Points
    int AP;// Attack Points
    String Stats;//The drake's stats
    int State = 1;//Shows if the dragon is defeted
    int[] Action = new int[2];
    boolean Debug = false;//Debug variable.
    public Drake(){}//Creates a drake. I had to add this for inheritance to work aparently. I also updated the arena so it still works.
    public void SetupDrake(String Xname, String Xcolor, int Xstage, boolean Xdebug){//Defines a drake.
        Name=Xname;
        Color=Xcolor;
        Stage=Xstage;
        Debug=Xdebug;
    }
    public void SetupStats(int Xmax, int Xhealth, int Xdefense, int Xattack){//Sets the drake's stats.
        MaxHP = Xmax;
        HP = Xhealth;
        DP = Xdefense;
        AP = Xattack;
        Stats = "Name: " + Name +
        "   Stage: " + Stage +
        "   Color: " + Color +
        "   MaxHP: " + MaxHP +
        "   HP: " + HP +
        "   DP: " + DP +
        "   AP: " + AP;
    }
    public String PrintStats(){//Prints out the drake's current stats and condition.
        Stats = "Name: " + Name +
        "   Stage: " + Stage +
        "   Color: " + Color +
        "   MaxHP: " + MaxHP +
        "   HP: " + HP +
        "   DP: " + DP +
        "   AP: " + AP +
        "   Score: " + Score;
        return Stats;
    }
    public String Name (){// ̶j̶u̶s̶t̶ ̶s̶o̶m̶e̶ ̶r̶e̶t̶u̶r̶n̶s̶ ̶i̶n̶c̶a̶s̶e̶ ̶I̶ ̶n̶e̶e̶d̶ ̶t̶h̶e̶s̶e̶ ̶v̶a̶r̶i̶a̶b̶l̶e̶s̶.̶  (I relized that these are unnecessary as I can just directly call the variables.)
         return Name;
    }
    public String Color (){
         return Color;
    }
    public int Stage (){
        return Stage;
    }
    public int MaxHP (){
        return MaxHP;
    }
    public int HP (){
        return HP;
    }
    public int DP (){
        return DP;
    }
    public int AP (){
        return AP;
    }
    public int State (){
        return State;
    }
    public int Score (){
        Score=(int)Math.round(MaxHP/5+AP/2+DP/2+Stage);//Gives the drake a strength value based on their stats.
        return Score;
    }
    public int[] Turn () {//Chosing what action this drake will take
        if (Debug) {
            System.out.println(Name + " T test");// Temperary for testing which code runs
        }
        if (State < 1) {//checks if they have lost already.
            Action [0] = -1;
            Action [1] = -1;
            return Action;
        }
        else {
            int Percent = (int)(Math.round((HP/MaxHP)*100.0));//I don't want to try to explaine all this and I hope it doesn't break.
            int Choice = (int)(Math.random()*14+1);//the drake will take one of seven actions with the chance of each one being decided by their percentage of maxhp.
            /*the actions are represented by two numbers.
            If the first is a zero they take an action on themselves. Any other number will mean it's an enemy
            The second number determines the stat the action effects.
            1 means attack/heal the target.
            2 means increase/decrease DP.
            3 is the same for AP.
            0 means this drake is fleeing.*/
            if (Percent > 75){
                //has more than 75% HP
                if (Choice < 6) {
                    Action [0] = 1;
                    Action [1] = 1;
                }
                else {
                    if (Choice < 8) {
                        Action [0] = 0;
                        Action [1] = 2;
                    }
                    else {
                        if (Choice < 11) {
                            Action [0] = 1;
                            Action [1] = 2;
                            }
                        else {
                            if (Choice < 14) {
                                Action [0] = 1;
                               Action [1] = 3;                                        
                            }
                                else {
                                    Action [0] = 0;
                                    Action [1] = 3;                                   
                                }
                        }
                    }
                }
            }
            else {
                if (Percent > 50){
                    //has between 75% and 50% HP
                    if (Choice < 4) {
                            Action [0] = 0;
                            Action [1] = 1;
                        }
                        else {
                            if (Choice < 8) {
                                Action [0] = 1;
                                Action [1] = 1;
                            }
                            else {
                                if (Choice < 10) {
                                    Action [0] = 0;
                                    Action [1] = 2;
                                }
                                else {
                                    if (Choice < 12) {
                                        Action [0] = 1;
                                        Action [1] = 2;
                                    }
                                    else {
                                        if (Choice < 15) {
                                            Action [0] = 1;
                                            Action [1] = 3;                                        
                                        }
                                        else {
                                            Action [0] = 0;
                                            Action [1] = 3;
                                        }
                                    }
                                }
                            }
                        }
                }
                else {
                    if (Percent > 25){
                        //has between 50% and 25% HP
                        if (Choice < 4) {
                            Action [0] = 0;
                            Action [1] = 1;
                        }
                        else {
                            if (Choice < 7) {
                                Action [0] = 1;
                                Action [1] = 1;
                            }
                            else {
                                if (Choice < 9) {
                                    Action [0] = 0;
                                    Action [1] = 2;
                                }
                                else {
                                    if (Choice < 11) {
                                        Action [0] = 1;
                                        Action [1] = 2;
                                    }
                                    else {
                                        if (Choice < 13) {
                                            Action [0] = 1;
                                            Action [1] = 3;                                        
                                        }
                                        else {
                                            if (Choice < 15) {
                                                Action [0] = 0;
                                                Action [1] = 3;
                                            }
                                            else {
                                                Action [0] = 0;
                                                Action [1] = 0;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else {
                        //has less than 25% HP
                        if (Choice < 5) {
                            Action [0] = 0;
                            Action [1] = 1;
                        }
                        else {
                            if (Choice < 7) {
                                Action [0] = 1;
                                Action [1] = 1;
                            }
                            else {
                                if (Choice < 10) {
                                    Action [0] = 0;
                                    Action [1] = 2;
                                }
                                else {
                                    if (Choice < 11) {
                                        Action [0] = 1;
                                        Action [1] = 2;
                                    }
                                    else {
                                        if (Choice < 12) {
                                            Action [0] = 1;
                                            Action [1] = 3;                                        
                                        }
                                        else {
                                            if (Choice < 14) {
                                                Action [0] = 0;
                                                Action [1] = 3;
                                            }
                                            else {
                                                Action [0] = 0;
                                                Action [1] = 0;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } 
            }
        return Action;//yay the madness is over!
        }
    }
    public String Defend (int YStage, int YAP){//resolving an attack on this drake
        if (Debug) {
            System.out.println(Name + " D test");// Temperary for testing which code runs
        }
        int x = Stage - YStage;//Determine relitive stage
        int Y = YAP/(x+6);//The HitChance is increased by a fraction of the damage determined by the relitive age
        int HitChance = (int)(Math.random()*(10)+YStage+Y);// ̶I̶ ̶d̶o̶n̶'̶t̶ ̶l̶i̶k̶e̶ ̶t̶h̶i̶s̶.̶  Fixed it :)
        if (DP < HitChance) {
            //Hit!
            int Modifier = 0;//this is required to allow the code to use the variable for some reason.
            if (x < 1) {
                //The attacker is significantly older
                Modifier = 5*Math.abs(x);
            }
            else {
                if (x > 1) {
                    //the defender is significantly older
                    Modifier = -2*Math.abs(x);
                }
                else {
                    //they are about the same age
                    if (x<1){
                        if (x>1){
                            x=1;//If they are the same stage (x=0) I still want a modifier
                        }
                    }
                    Modifier = 3*Math.abs(x);
                }
            }
            //resolve hit
            int Damage = YAP + Modifier + (int)(Math.random()*5+1);//caculating damage
            HP = HP - Damage;//taking the damage. Death will be resolved in the main program.
                String Return = "hit for " + Damage + " damage";
                return Return;
        }
        else {
            //Miss!
            String Return = "missed!";
            return Return;
        }
        
    }
    public void Defeated () {//Tells the dragon to no longer take actions once they have fleed/been defeated.
        if (Debug) {
            System.out.println(Name + " R test");// Temperary for testing which code runs
        }
        State = 0;
        System.out.println(Name + " has been Defeated!");
    }
    public class AltDrake extends Drake{//Will be similar to the main object but have a different turn code determined by their "Stance" instead of HP.
        public void altDrake(){}
        int Stance;
        int Choice;
        public void Stance(int Stance){//1=Agressive 2=Defensive 3=Support
            this.Stance = Stance;
        }
        public int[] Turn () {
            if (Debug) {
                System.out.println(Name + " AT test");// Temperary for testing which code runs
            }
            if (State < 1) {//checks if they have lost already.
                Action [0] = -1;
                Action [1] = -1;
                return Action;
            }
            Choice = (int)(Math.random()*10+1);
            if (Stance<2){//Agressive
if (Choice<5) {
    Action [0] = 1;
    Action [1] = 1;
    return Action;
}
else {
    if (Choice<8) {
        Action [0] = 0;
        Action [1] = 1;
        return Action;
    }
    else {
        if (Choice<10) {
            Action [0] = 0;
            Action [1] = 3;
            return Action;
        }
        else {
            Action [0] = 1;
            Action [1] = 2;
            return Action;
        }
    }
}
            }
            else {
                if (Stance<3){//Defensive
if (Choice<5) {
    Action [0] = 0;
    Action [1] = 1;
    return Action;
}
else {
    if (Choice<8) {
        Action [0] = 0;
        Action [1] = 2;
        return Action;
    }
    else {
        if (Choice<10) {
            Action [0] = 1;
            Action [1] = 1;
            return Action;
        }
        else {
            Action [0] = 1;
            Action [1] = 3;
            return Action;
        }
    }
}
                }
                else {//Buff/Debuffer
if (Choice<3) {
    Action [0] = 0;
    Action [1] = 1;
    return Action;
}
else {
    if (Choice<5) {
        Action [0] = 0;
        Action [1] = 2;
        return Action;
    }
    else {
        if (Choice<7) {
            Action [0] = 0;
            Action [1] = 3;
            return Action;
        }
        else {
            if (Choice<8) {
                Action [0] = 1;
                Action [1] = 1;
                return Action;
            }
            else {
                if (Choice<10) {
                    Action [0] = 1;
                    Action [1] = 2;
                    return Action;
                }
                else {
                    Action [0] = 1;
                    Action [1] = 3;
                    return Action;
                }
            }
        }
    }
}
                }
            }
        }
    }
    public class MysticDrake extends Drake{//Attacks hit this drake more often and do more damage to them, but they can revive once. After reviving those weaknesses get worse.
        int Revive = 1;

        public void Defeated () {//Tells the dragon to no longer take actions once they have fleed/been defeated.
            if (Debug) {
                System.out.println(Name + " MR test");// Temperary for testing which code runs
            }
            if (Revive<1) {
                State = 0;
                System.out.println(Name + " has been Defeated!");
            }
            else {//Revives once with less HP but higher stats.
                Revive = 0;
                float X = 0.05f*Stage+0.65f;
                MaxHP = Math.round(MaxHP*X);
                HP = MaxHP;
                AP = AP + Stage;
                DP = DP + Stage;
                System.out.println(Name + " channals mystic power to Revive!");
            }
        }
    
    public String Defend (int YStage, int YAP){//resolving an attack on this drake. Copied from original object and edited for balance.
        if (Debug) {
            System.out.println(Name + " MD test");// Temperary for testing which code runs
        }
        int x = Stage - YStage + (Revive-1);//Determine relitive stage
        int Y = YAP/(x+6);//The HitChance is increased by a fraction of the damage determined by the relitive age
        int HitChance = (int)(Math.random()*(10)+YStage+Y);// ̶I̶ ̶d̶o̶n̶'̶t̶ ̶l̶i̶k̶e̶ ̶t̶h̶i̶s̶.̶  Fixed it :)
        if (DP < HitChance + Math.abs(Revive-2)) {
            //Hit!
            int Modifier = 0;//this is required to allow the code to use the variable for some reason.
            if (x < 1) {
                //The attacker is significantly older
                Modifier = 5*Math.abs(x);
            }
            else {
                if (x > 1) {
                    //the defender is significantly older
                    Modifier = -2*Math.abs(x);
                }
                else {
                    //they are about the same age
                    if (x<1){
                        if (x>1){
                            x=1;//If they are the same stage (x=0) I still want a modifier
                        }
                    }
                    Modifier = 3*Math.abs(x);
                }
            }
            //resolve hit
            int Damage = Math.abs(YAP + Modifier + (int)(Math.random()*5+1) + Math.abs(Revive-3));//caculating damage
            HP = HP - Damage;//taking the damage. Death will be resolved in the main program.
                String Return = "hit for " + Damage + " damage";
                return Return;
        }
        else {
            //Miss!
            String Return = "missed!";
            return Return;
        }
        
    }
    }
}