package projects_of_java;
import java.util.Scanner;

public class Tictac {

    static char [][]board; // no need to create object in another class


    void initboard()
    {

        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[i].length;j++)
            {
                board[i][j]=' ';
            }
        }
    }

    public Tictac()  //constructor of this class
    {
        board=new char [3][3];  //an array
        initboard();
    }

    static void printboard()
    {
        System.out.println("-------------");
        for(int i=0;i<board.length;i++)
        {
            System.out.print("| ");
            for(int j=0;j<board[i].length;j++)
            {
                System.out.print(board[i][j]+" | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    static void placemark(int row, int col, char mark)
    {

        board[row][col]=mark;
    }

    static boolean hasrowWon()
    {
        for(int i=0;i<2;i++)
        {

            if((board[i][0]!=' ') && (board[i][0] == board[i][1] && board[i][1] == board[i][2]))
            {

                return true;
            }
        }
        return false;
    }

    static boolean hascolWon()
    {
        for(int j=0;j<2;j++)
        {
            if(board[0][j]!=' ' &&(board[0][j]==board[1][j] && board[1][j]==board[2][j]))
            {

                return true;
            }
        }
        return false;

    }

    static boolean hasdiagonalWon()
    {

        if((board[0][0]!=' ' && (board[0][0]==board[1][1] && board[1][1]==board[2][2])) || (board[0][2]!=' ' && (board[0][2]==board[1][1] && board[1][1]==board[2][0])))
        {

            return true;

        }
        else
        {
            return false;  //else

        }
    }

    static boolean hasDraw() {

        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[i].length;j++)
            {
                if(board[i][j] == ' ')
                    return false;
            }
        }

        return true;
    }



}
