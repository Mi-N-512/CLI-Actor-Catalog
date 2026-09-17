/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Movie;

/**
 *
 * @author Contributor
 */
public class ActorUI {

    /**
     * @param args the command line arguments
     */
    //psvm tab 4.1
    public static void main(String[] args) {

        // TODO code application logic here
        //4.2
        ActorDetail link = new ActorDetail("Actors.txt");

        //4.3
        System.out.println("Sorted list");
        System.out.println("____________");
        String ans = link.toString();

        System.out.println(ans);

    }
}
