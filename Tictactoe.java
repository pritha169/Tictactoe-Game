package projects_of_java;



public class Tictactoe {

    public static void main(String[] args) {
        // TODO Auto-generated method stub


        Tictac t=new Tictac();

        Humanplayer p1=new Humanplayer("1st player",'X');  //1st player X
        Humanplayer p2=new Humanplayer("2nd player",'O');  //2nd player O


        Humanplayer cp;
        cp=p1;


        Tictac.printboard();

        while (true)
        {
            System.out.println(cp.name + " will play now");
            //make a move
            cp.makemove();
            System.out.println("New board is: ");
            //then print board
            Tictac.printboard();

            //after making move if it is win condition

            if(Tictac.hascolWon() || Tictac.hasrowWon() || Tictac.hasdiagonalWon())
            {
                System.out.println(cp.name + " has won");
                break;
            }
            else if(Tictac.hasDraw())
            {
                System.out.println("Match draw! Well done.");
                break;
            }
            else
            {
                //now current player will change
                if(cp==p1)
                {
                    cp=p2;
                }
                else
                {
                    cp=p1;
                }
            }
        }

    }

}

