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
//q 2.1
public class Actor {

    //q2.2
    private String actID;
    private String name;
    private String surname;
    private Boolean international;
    private int numMovies;
    private String movie;

    //q 2,3
    public Actor(String inA, String inN, String inS, Boolean inI, int inNM, String inM) {
        actID = inA;
        name = inN;
        surname = inS;
        international = inI;
        numMovies = inNM;
        movie = inM;

    }

    //q 2.4
    public Boolean getInternational() {
        return international;
    }

    public int getNumMovies() {
        return numMovies;
    }

    public String getMovie() {
        return movie;
    }

    //q 2.5
    public String getFullName() {

        return name + " " + surname;
    }

    //q 2.6
    @Override
    public String toString() {
        return getFullName() + "\t" + getNumMovies() + "\t" + movie;
    }

}
