import java.util.Scanner;

public class DragonArena {
    /*To-Do:
        Create dragons (Done)
            set up stats (Done)
        Create main loop (Done)
            Initiating a turn (Done)
            Resolving an attack (Done)
            Resolving each kind of action (Done)
            Copy for all three (Done)
            Fix loop so it acually runs (Done)
            Add a stat cap (Done)
            Fix Dragons passing their turn (Done)
        Create resolution (Done)
    */
    public static int RandomInt (int Min, int Max){//random number generator.
        return (int)(Math.random() * (Max - Min) + Min);
    }
    public static int Resolve (int[] Action) {//Lets the program know what the dragon wants to do. I could have put this inside the Drake object but \(._.)/
        if (Action[0] < 0) {
            return -1;
            //This means the Dragon is defeted and thus their turn is skipped.
        }
        else {
            if (Action[1] > 3) {//checks for errors
                return 7;
            }
            else {
                if (Action[0] < 1) {
                    //The dragon is acting on themself
                    return Action[1];
                }
                else {
                    //The dragon is attcking a random other dragon
                    if (Action[1] > 0) {//checks for errors
                        return ((Action[1])+3);
                    }
                    else {
                        return 7;
                    }
                }
            }
        }
    }
     public static void main (String[] args) {

boolean Debug = false;//Debug variable.
Scanner Test = new Scanner(System.in);//Added for debuging.

        System.out.println();
        int Temp;
        int Target;
        String Z;
        int Y;
        //setting up all three dragons
        Drake D1=new Drake();
        D1.SetupDrake("Itrenor", "Blue", RandomInt(0, 5), Debug);
        Y = 12*(D1.Stage+RandomInt(2,3));
        D1.SetupStats(Y, Y, D1.Stage+RandomInt(2,4), D1.Stage+RandomInt(2,3));

        Drake D2=new Drake();
        D2.SetupDrake("Scorch", "Red", RandomInt(0, 5), Debug);
        Y = 10*(D2.Stage+RandomInt(2,4));
        D2.SetupStats(Y, Y, D2.Stage+RandomInt(2,4), D2.Stage+RandomInt(2,3));
        
        Drake D3=new Drake();
        D3.SetupDrake("Gernarth", "Black", RandomInt(0, 5), Debug);
        Y = 15*(D3.Stage+RandomInt(1,2));
        D3.SetupStats(Y, Y, D3.Stage+RandomInt(2,4), D3.Stage+RandomInt(2,3));// ̶I̶ ̶t̶h̶i̶n̶k̶ ̶G̶e̶r̶n̶a̶r̶t̶h̶ ̶m̶i̶g̶h̶t̶ ̶h̶a̶v̶e̶ ̶u̶n̶b̶a̶l̶a̶n̶c̶e̶d̶ ̶s̶t̶a̶t̶s̶ Fixed! I gave them all the same State and Stage ranges

        int[] Action = new int[2];

        for (int NumberDragons = 3; NumberDragons>1;){
            
            /*System.out.println();
            if ((D1.State)>0){
                System.out.println(D1.PrintStats());
                System.out.println();
            }
            if ((D2.State)>0){
                System.out.println(D2.PrintStats());
                System.out.println();
            }
            if ((D3.State)>0){
                System.out.println(D3.PrintStats());
                System.out.println();
            }*/

                //what follows is the same for all three of these but because I can't dynamicly change what object code calls I had to make three seperate versions.
//Itrenor
                Action = D1.Turn();

                if (Debug) {//Alows me to see what action the dragon is trying to do.
                    System.out.println(D1.Name + " Action: " + Action[0] + " " + Action[1]);
                }

                Y=Resolve(Action);//Y is 0-6 though my code will check for every number individually in case of -1s or 7s getting in.
                if (Y<4){//Y is -1 to 3 
                    if (Y<2){//Y is -1 to 1
                        if (Y<0){//Y is -1 or less
                            //Do nothing
                            /*System.out.println(D1.Name + " is not present to take an action.");*/
                        }
                        else {//Y is 0 to 1
                            if (Y<1){//Y is 0
                                //Flees
                                D1.Defeated();
                                System.out.println(D1.Name + " fled the arena!");
                            }
                            else {//Y is 1
                                //heals
                                int Healing = (int)((D1.MaxHP)/RandomInt(5, 10));//Healing is a percent of MaxHP
                                if (Healing < (D1.MaxHP - D1.HP)){//Prevents them from healing to above MaxHP
                                    Healing = (D1.MaxHP - D1.HP);
                                }
                                D1.SetupStats(D1.MaxHP, (Healing + D1.HP), D1.DP, D1.AP);//Increases HP
                                System.out.println(D1.Name + " used Focus! Healed for " + Healing + " Hit Points");
                            }
                        }
                    }
                    else {//Y is 2 to 3
                        if (Y<3){//Y is 2
                            //Raise DP
                            Y = D1.Stage + RandomInt(1, 3);
                            if (Y + D1.DP > (D1.Stage*2) + 10){//adds a soft cap to the stats
                                Y = (D1.Stage*2) + 11 - D1.DP;
                            }
                            D1.SetupStats(D1.MaxHP, D1.HP, D1.DP + Y, D1.AP);
                            System.out.println(D1.Name + " used Defend! Armor +" + Y);
                        }
                        else {//Y is 3
                            //Raise AP
                            Y = D1.Stage + RandomInt(1, 3);
                            if (Y + D1.AP > (D1.Stage*3) + 10){//adds a soft cap to the stats
                                Y = (D1.Stage*2) + 12 - D1.AP;
                            }
                            D1.SetupStats(D1.MaxHP, D1.HP, D1.DP, D1.AP + Y);
                            System.out.println(D1.Name + " used Sharpen! Attack +" + Y);
                        }
                    }
                }
                else {//Y is 4 to 7
                    //First determine target
                    if (D2.State+D3.State<2) {//checking which enemies are alive.
                        if (D2.State>0){
                            //Only D2 is alive
                            Target = 2;
                        }
                        else {
                            //Only D3 is alive
                            Target = 3;
                        }
                    }
                    else {//Both are alive
                       Target = RandomInt(2,3);
                    }
                    if (Y<6){//Y is 4 to 5
                        if (Y<5){//Y is 4
                            //attack
                            if (Target < 3){
                                Z = D2.Defend(D1.Stage, D1.AP);
                                System.out.println(D1.Name + " attacks " + D2.Name);
                                System.out.println("And " + Z);
                                if (D2.HP<1){
                                    D2.Defeated();
                                    System.out.println(D2.Name + " has been Defeated!");
                                }
                            }
                            else {
                                Z = D3.Defend(D1.Stage, D1.AP);
                                System.out.println(D1.Name + " attacks " + D3.Name);
                                System.out.println("And " + Z);
                                if (D3.HP<1){
                                    D3.Defeated();
                                    System.out.println(D3.Name + " has been Defeated!");
                                }
                            }
                        }
                        else{//Y is 5
                            //lower armor
                            if (Target<3){
                                Temp = D2.DP-RandomInt(1,1+D1.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D2.Stage);//Don't let the stats go too low
                                }
                                D2.SetupStats(D2.MaxHP, D2.HP, Temp, D2.AP);
                                System.out.println(D1.Name + " reduced " + D2.Name + "'s Armor to " + Temp);
                            }
                            else {
                                Temp = D3.DP-RandomInt(1,1+D1.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D3.Stage);//Don't let the stats go too low
                                }
                                D3.SetupStats(D3.MaxHP, D3.HP, Temp, D3.AP);
                                System.out.println(D1.Name + " reduced " + D3.Name + "'s Armor to " + Temp);
                            }
                        }
                    }
                    else{//Y is 6 to 7
                        if (Y<7){//Y is 6
                            //lower attack
                            if (Target<3){
                                Temp = D2.DP-RandomInt(1,1+D1.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D2.Stage);//Don't let the stats go too low
                                }
                                D2.SetupStats(D2.MaxHP, D2.HP, D2.DP, Temp);
                                System.out.println(D1.Name + " reduced " + D2.Name + "'s Attack to " + Temp);
                            }
                            else {
                                Temp = D3.DP-RandomInt(1,1+D1.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D3.Stage);//Don't let the stats go too low
                                }
                                D3.SetupStats(D3.MaxHP, D3.HP, D3.DP, Temp);
                                System.out.println(D1.Name + " reduced " + D3.Name + "'s Attack to " + Temp);
                            }
                        }
                        else{//Y is 7 or larger
                            //This should never happen
                            System.out.println(D1.Name + " is hacking aparently");
                        }
                    }
                }
            
                System.out.println();

                //update dragon count
                NumberDragons = D1.State + D2.State + D3.State;

                    //what follows is the same for all three of these but because I can't dynamicly change what object code calls I had to make three seperate versions.
//Scorch
                    Action = D2.Turn();

                    if (Debug) {//Alows me to see what action the dragon is trying to do.
                        System.out.println(D2.Name + " Action: " + Action[0] + " " + Action[1]);
                    }

                    Y=Resolve(Action);
                    if (Y<4){//Y is -1 to 3 
                    if (Y<2){//Y is -1 to 1 //because of copy-paste errors this all needs to be tabbed to look right. It is also over a hundred lines so too bad. 
                        if (Y<0){//Y is -1 or less
                            //Do nothing
                            /*System.out.println(D2.Name + " is not present to take an action.");*/
                        }
                        else {//Y is 0 to 1
                            if (Y<1){//Y is 0
                                //Flees
                                D2.Defeated();
                                System.out.println(D2.Name + " fled the arena!");
                            }
                            else {//Y is 1
                                //heals
                                int Healing = (int)((D2.MaxHP)/RandomInt(5, 10));//Healing is a percent of MaxHP
                                if (Healing < (D2.MaxHP - D2.HP)){//Prevents them from healing to above MaxHP
                                    Healing = (D2.MaxHP - D2.HP);
                                }
                                D2.SetupStats(D2.MaxHP, (Healing + D2.HP), D2.DP, D2.AP);//Increases HP
                                System.out.println(D2.Name + " used Focus! Healed for " + Healing + " Hit Points");
                            }
                        }
                    }
                    else {//Y is 2 to 3
                        if (Y<3){//Y is 2
                            //Raise DP
                            Y = D2.Stage + RandomInt(1, 3);
                            if (Y + D2.DP > (D2.Stage*2) + 10){//adds a soft cap to the stats
                                Y = (D2.Stage*2) + 11 - D2.DP;
                            }
                            D2.SetupStats(D2.MaxHP, D2.HP, D2.DP + Y, D2.AP);
                            System.out.println(D2.Name + " used Defend! Armor +" + Y);
                        }
                        else {//Y is 3
                            //Raise AP
                            Y = D2.Stage + RandomInt(1, 3);
                            if (Y + D2.DP > (D2.Stage*3) + 10){//adds a soft cap to the stats
                                Y = (D2.Stage*2) + 12 - D2.DP;
                            }
                            D2.SetupStats(D2.MaxHP, D2.HP, D2.DP, D2.AP + Y);
                            System.out.println(D2.Name + " used Sharpen! Attack +" + Y);
                        }
                    }
                }
                else {//Y is 4 to 7
                    //First determine target
                    if (D1.State+D3.State<2) {//checking which enemies are alive.
                        if (D1.State>0){
                            //Only D1 is alive
                            Target = 2;
                        }
                        else {
                            //Only D3 is alive
                            Target = 3;
                        }
                    }
                    else {//Both are alive
                       Target = RandomInt(2,3);
                    }
                    if (Y<6){//Y is 4 to 5
                        if (Y<5){//Y is 4
                            //attack
                            if (Target < 3){
                                Z = D1.Defend(D2.Stage, D2.AP);
                                System.out.println(D2.Name + " attacks " + D1.Name);
                                System.out.println("And " + Z);
                                if (D1.HP<1){
                                    D1.Defeated();
                                    System.out.println(D1.Name + " has been Defeated!");
                                }
                            }
                            else {
                                Z = D3.Defend(D2.Stage, D2.AP);
                                System.out.println(D2.Name + " attacks " + D3.Name);
                                System.out.println("And " + Z);
                                if (D3.HP<1){
                                    D3.Defeated();
                                    System.out.println(D3.Name + " has been Defeated!");
                                }
                            }
                        }
                        else{//Y is 5
                            //lower armor
                            if (Target<3){
                                Temp = D1.DP-RandomInt(1,1+D2.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D1.Stage);//Don't let the stats go too low
                                }
                                D1.SetupStats(D1.MaxHP, D1.HP, Temp, D1.AP);
                                System.out.println(D2.Name + " reduced " + D1.Name + "'s Armor to " + Temp);
                            }
                            else {
                                Temp = D3.DP-RandomInt(1,1+D2.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D3.Stage);//Don't let the stats go too low
                                }
                                D3.SetupStats(D3.MaxHP, D3.HP, Temp, D3.AP);
                                System.out.println(D2.Name + " reduced " + D3.Name + "'s Armor to " + Temp);
                            }
                        }
                    }
                    else{//Y is 6 to 7
                        if (Y<7){//Y is 6
                            //lower attack
                            if (Target<3){
                                Temp = D1.DP-RandomInt(1,1+D2.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D1.Stage);//Don't let the stats go too low
                                }
                                D1.SetupStats(D1.MaxHP, D1.HP, D1.DP, Temp);
                                System.out.println(D2.Name + " reduced " + D1.Name + "'s Attack to " + Temp);
                            }
                            else {
                                Temp = D3.DP-RandomInt(1,1+D2.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D3.Stage);//Don't let the stats go too low
                                }
                                D3.SetupStats(D3.MaxHP, D3.HP, D3.DP, Temp);
                                System.out.println(D2.Name + " reduced " + D3.Name + "'s Attack to " + Temp);
                            }
                        }
                        else{//Y is 7 or larger
                            //This should never happen
                            System.out.println(D2.Name + " is hacking aparently");
                        }
                    }
                }
            
                System.out.println();

                //update dragon count
                NumberDragons = D1.State + D2.State + D3.State;

                    //what follows is the same for all three of these but because I can't dynamicly change what object code calls I had to make three seperate versions.
//Gernarth
                    Action = D3.Turn();

                    if (Debug) {//Alows me to see what action the dragon is trying to do.
                        System.out.println(D3.Name + " Action: " + Action[0] + " " + Action[1]);
                    }

                    Y=Resolve(Action);
                    if (Y<4){//Y is -1 to 3 
                    if (Y<2){//Y is -1 to 1 //because of copy-paste errors this all needs to be tabbed to look right. It is also over a hundred lines so too bad. 
                        if (Y<0){//Y is -1 or less
                            //Do nothing
                            /*System.out.println(D3.Name + " is not present to take an action.");*/
                        }
                        else {//Y is 0 to 1
                            if (Y<1){//Y is 0
                                //Flees
                                D3.Defeated();
                                System.out.println(D3.Name + " fled the arena!");
                            }
                            else {//Y is 1
                                //heals
                                int Healing = (int)((D3.MaxHP)/RandomInt(5, 10));//Healing is a percent of MaxHP
                                if (Healing < (D3.MaxHP - D3.HP)){//Prevents them from healing to above MaxHP
                                    Healing = (D3.MaxHP - D3.HP);
                                }
                                D3.SetupStats(D3.MaxHP, (Healing + D3.HP), D3.DP, D3.AP);//Increases HP
                                System.out.println(D3.Name + " used Focus! Healed for " + Healing + " Hit Points");
                            }
                        }
                    }
                    else {//Y is 2 to 3
                        if (Y<3){//Y is 2
                            //Raise DP
                            Y = D3.Stage + RandomInt(1, 3);
                            if (Y + D3.DP > (D3.Stage*2) + 10){//adds a soft cap to the stats
                                Y = (D3.Stage*2) + 11 - D3.DP;
                            }
                            D3.SetupStats(D3.MaxHP, D3.HP, D3.DP + Y, D3.AP);
                            System.out.println(D3.Name + " used Defend! Armor +" + Y);
                        }
                        else {//Y is 3
                            //Raise AP
                            Y = D3.Stage + RandomInt(1, 3);
                            if (Y + D3.DP > (D3.Stage*3) + 10){//adds a soft cap to the stats
                                Y = (D3.Stage*2) + 12 - D3.DP;
                            }
                            D3.SetupStats(D3.MaxHP, D3.HP, D3.DP, D3.AP + Y);
                            System.out.println(D3.Name + " used Sharpen! Attack +" + Y);
                        }
                    }
                }
                else {//Y is 4 to 7
                    //First determine target
                    if (D2.State+D1.State<2) {//checking which enemies are alive.
                        if (D2.State>0){
                            //Only D2 is alive
                            Target = 2;
                        }
                        else {
                            //Only D1 is alive
                            Target = 3;
                        }
                    }
                    else {//Both are alive
                       Target = RandomInt(2,3);
                    }
                    if (Y<6){//Y is 4 to 5
                        if (Y<5){//Y is 4
                            //attack
                            if (Target < 3){
                                Z = D2.Defend(D3.Stage, D3.AP);
                                System.out.println(D3.Name + " attacks " + D2.Name);
                                System.out.println("And " + Z);
                                if (D2.HP<1){
                                    D2.Defeated();
                                    System.out.println(D2.Name + " has been Defeated!");
                                }
                            }
                            else {
                                Z = D1.Defend(D3.Stage, D3.AP);
                                System.out.println(D3.Name + " attacks " + D1.Name);
                                System.out.println("And " + Z);
                                if (D1.HP<1){
                                    D1.Defeated();
                                    System.out.println(D1.Name + " has been Defeated!");
                                }
                            }
                        }
                        else{//Y is 5
                            //lower armor
                            if (Target<3){
                                Temp = D2.DP-RandomInt(1,1+D3.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D2.Stage);//Don't let the stats go too low
                                }
                                D2.SetupStats(D2.MaxHP, D2.HP, Temp, D2.AP);
                                System.out.println(D3.Name + " reduced " + D2.Name + "'s Armor to " + Temp);
                            }
                            else {
                                Temp = D1.DP-RandomInt(1,1+D3.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D1.Stage);//Don't let the stats go too low
                                }
                                D1.SetupStats(D1.MaxHP, D1.HP, Temp, D1.AP);
                                System.out.println(D3.Name + " reduced " + D1.Name + "'s Armor to " + Temp);
                            }
                        }
                    }
                    else{//Y is 6 to 7
                        if (Y<7){//Y is 6
                            //lower attack
                            if (Target<3){
                                Temp = D2.DP-RandomInt(1,1+D3.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D2.Stage);//Don't let the stats go too low
                                }
                                D2.SetupStats(D2.MaxHP, D2.HP, D2.DP, Temp);
                                System.out.println(D3.Name + " reduced " + D2.Name + "'s Attack to " + Temp);
                            }
                            else {
                                Temp = D1.DP-RandomInt(1,1+D3.Stage);
                                if (Temp<1){
                                    Temp = RandomInt(0,D1.Stage);//Don't let the stats go too low
                                }
                                D1.SetupStats(D1.MaxHP, D1.HP, D1.DP, Temp);
                                System.out.println(D3.Name + " reduced " + D1.Name + "'s Attack to " + Temp);
                            }
                        }
                        else{//Y is 7 or larger
                            //This should never happen
                            System.out.println(D3.Name + " is hacking aparently");
                        }
                    }
                }
                
            System.out.println();

            //update dragon count
            NumberDragons = D1.State + D2.State + D3.State;

            if (Debug){//Debug code to check on stats and wait before continuing to the next turn. This can me follow along and see how the stats change over time.
                System.out.println("Debug Stats:");

                if ((D1.State)>0){
                    System.out.println(D1.PrintStats());
                    System.out.println();
                } else {
                    System.out.println(D1.Name + " is out of the fight.");
                    System.out.println();
                }

                if ((D2.State)>0){
                    System.out.println(D2.PrintStats());
                    System.out.println();
                } else {
                    System.out.println(D2.Name + " is out of the fight.");
                    System.out.println();
                }

                if ((D3.State)>0){
                    System.out.println(D3.PrintStats());
                    System.out.println();
                } else {
                    System.out.println(D3.Name + " is out of the fight.");
                    System.out.println();
                }

                System.out.println("Press Enter To Continue");
                Test.nextLine();
            }
        }

        //who won?
        System.out.println();
        System.out.println(D1.PrintStats());
        System.out.println();
        System.out.println(D2.PrintStats());
        System.out.println();
        System.out.println(D3.PrintStats());
        System.out.println();
        if (D1.State>0){
            System.out.println(D1.Name + " Is Crowned Winner!");
        }
        else {
            if (D2.State>0){
                System.out.println(D2.Name + " Is The Champion!");
            }
            else {
                if (D3.State>0){
                    System.out.println(D3.Name + " Is Victorious!");
                }
                else {//Hopfully this never happens
                   System.out.println("No one won somehow!?"); 
                }
            }
        }
        System.out.println();
        //Three roars for the Winner!
        Test.close();
    }
}