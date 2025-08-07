
package projects_of_java;
import java.util.Scanner;

public class Humanplayer {

    String name;
    char mark;

    Humanplayer(String name, char mark)
    {
        this.name=name;
        this.mark=mark;
    }
    void makemove()
    {
        Scanner sc=  new Scanner(System.in);
        int row, col;


        do {
            System.out.println("enter valid row and col: ");
            row=sc.nextInt();
            col=sc.nextInt();
        }while(!isvalidMove(row, col));

        Tictac.placemark(row, col, mark);

    }

    boolean isvalidMove(int row, int col)
    {
        if((row>=0 && row<=2) && (col>=0 && col<=2))
        {
            if(Tictac.board[row][col]==' ')
            {
                return true;
            }
        }
        return false;
    }
}
