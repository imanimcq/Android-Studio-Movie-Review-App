package com.example.finalproject;

public class MovieRepo {
public String[] MOVIES;
public String[] mostPopular;
public String[] highestRated;
public String[] newRelease;
    public MovieRepo() {
        this.mostPopular = new String[]{"Avatar", "Avengers: Endgame","Titanic",
                "The Lion King","Star Wars: The Force Awakens","Avengers: Infinity War",
                "Spider-Man: No Way Home","Avatar: The Way of Water","The Avengers","Furious 7"};
        this.highestRated = new String[]{"The Godfather","The Dark Knight","The Shawshank Redemption",
                "The Godfather: Part II ","12 Angry Men","Schindler's List","The Lord of the Rings: The Return of the King",
                "Pulp Fiction ","The Lord of the Rings: The Fellowship of the Ring","Forrest Gump"};
        this.newRelease = new String[]{"Wicked: For Good","Zootopia 2","Predator: Badlands","Eternity",
                "Christy","Frankenstein","Bugonia","Now You See Me: Now You Don't","Regretting You","Black Phone 2"};
    }
}
