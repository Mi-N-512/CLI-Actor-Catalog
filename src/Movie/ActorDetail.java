/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Movie;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
// q3.1
public class ActorDetail {

    //q3.2
    int[] act = new int[5]; // new means instantiate
    private Actor[] arrAct = new Actor[50];
    private int count = 0;
    //q3.3

    public ActorDetail(String textFile) {
        try {
            // assosciate internalfile name with the external filename
            Scanner scFile = new Scanner(new File(textFile));//all ways put the textfile in the project folder
// (code above) This is only reading a sting called textfile not the actual text file, if you want to read the actual text file use "Actors.txt"
            //puts an end ofline chracter after line and end of file for end of file
            while (scFile.hasNext()) {
                //bring back entire line of text
                String line = scFile.nextLine();

                Scanner scLine = new Scanner(line).useDelimiter("#");
                //
                String actID = scLine.next();
                String name = scLine.next();
                String surname = scLine.next();
                boolean international = scLine.nextBoolean();
                int numMovies = scLine.nextInt();
                String movie = scLine.next();
                switch (movie) {
                    case "1":
                        movie = "Trains";
                        break;
                    case "5":
                        movie = "Daddys Road";
                        break;
                    case "6":
                        movie = "African tart";
                        break;
                    default:
                        throw new AssertionError();
                }
                //instantiating theobj bycalling the constructor and put the obj in the array
                arrAct[count] = new Actor(actID, name, surname, international, numMovies, movie);
//increment the counter
                count++;
                scLine.close();
            }//while
            scFile.close();
        } catch (FileNotFoundException ex) {
            System.out.println("File not found");
        }

    }

    //q 3.4
    @Override
    public String toString() { //typed method
        String ans = "";
        for (int i = 0; i < count; i++) {
            ans = ans + arrAct[i].toString(); // accumalative addiditn
        }
        return ans;
    }
    
    //q 3.5
    public void sort(){ //slection sort
        for (int i = 0; i < count-1; i++) {
            for (int j = i+1; j < count; j++) {
                //compares the fullname fields from each obj 
                if(arrAct[i].getFullName().compareToIgnoreCase(arrAct[j].getFullName()) > 0) {
                    //swops objs and not fields
                    Actor temp = arrAct[i];
                    arrAct[i] = arrAct[j];
                    arrAct[j] = temp;
                    
                }//if
            }//j loop
        }//i loop
        
    }//sort
    
    //q 3.6
    public boolean Prime(int n){
        int c = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) 
            //check if factor
            {
                c++;
            }//if
        }// i looop
        if (c == 2) {
            return true;
        }else{
            return false;
        }
    }
    
    // q 3.7
    public String allbonus(){
        String ans= "";
        for (int i = 0; i < 10; i++) {
            boolean p = Prime(arrAct[i].getNumMovies());
            
            if (p == true) {
                int bonus = arrAct[i].getNumMovies()*4000;
                ans = ans + arrAct[i].getFullName() + "\t" + bonus +"\n";
            }
        }
        return ans;
    }
    
    // q 3.8
    public String search(char ch){
        ch = Character.toUpperCase(ch);
        String ans= "";
        for (int i = 0; i < 10; i++) {
            String fn = arrAct[i].getFullName();
            Scanner scline = new Scanner(fn);
            String fstname = scline.next();
             String surname = scline.next();
             if (ch == fstname.charAt(0) && ch == surname.charAt(0)) {
                ans = ans + fn + "\n";
            }
        }
        return ans;
    }
}
