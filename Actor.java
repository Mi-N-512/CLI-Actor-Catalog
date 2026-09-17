/**
 *
 * @author Contributor
 */

//2.1
public class Actor
{
    private String actID;
    private String name;
    private String surname;
    private Boolean international;
    private int numMovies;
    private String movie;
    
//2.2    

    public Actor(String inA, String inN, String inS, Boolean inI, int inNM, String inM)
    {
        actID = inA;
        name = inN;
        surname = inS;
        international = inI;
        numMovies = inNM;
        movie = inM;
    }
 
//2.3

    public int getNumMovies()
    {
        return numMovies;
    }

    public String getMovie()
    {
        return movie;
    }

    public Boolean isInternational()
    {
        return international;
    }
  //2.4
    
    public String getFullName() 
    {
        return name + " " + surname; 
    }

 //2.5
    public String toString()
    {
        return getFullName() + "\t\t" +  getNumMovies() + "\t\t" + getMovie();
    }

}
