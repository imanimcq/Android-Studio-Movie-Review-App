package com.example.finalproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Dashboard extends Fragment {
    public MovieDatabase db;
    public ReviewDatabase reviewDb;
    public MovieDAO moviedao;
    public int[] Imgs;
    public int[] highestRatedImg;
    public int[] newReleaseImg;

    public Dashboard() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Log.i("Dashboard", "doing literally anything");
        MovieRepo mov = new MovieRepo();
        String[] popular = mov.mostPopular;
        String[] highestRated = mov.highestRated;
        String[] recentRelease = mov.newRelease;
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        Imgs = new int[]{
                R.id.imageView, R.id.imageView2, R.id.imageView3, R.id.imageView4,R.id.imageView5,
                R.id.imageView6,R.id.imageView7,R.id.imageView8, R.id.imageView9, R.id.imageView10,
                R.id.imageViewRated1, R.id.imageViewRated2, R.id.imageViewRated3, R.id.imageViewRated4,R.id.imageViewRated5,
                R.id.imageViewRated6,R.id.imageViewRated7,R.id.imageViewRated8, R.id.imageViewRated9, R.id.imageViewRated10,
                R.id.imageViewNew1, R.id.imageViewNew2, R.id.imageViewNew3, R.id.imageViewNew4,R.id.imageViewNew5,
                R.id.imageViewNew6,R.id.imageViewNew7,R.id.imageViewNew8, R.id.imageViewNew9, R.id.imageViewNew10,
                R.id.imageViewFan1, R.id.imageViewFan2, R.id.imageViewFan3, R.id.imageViewFan4,R.id.imageViewFan5,
                R.id.imageViewFan6,R.id.imageViewFan7,R.id.imageViewFan8, R.id.imageViewFan9, R.id.imageViewFan10};
        return view;

    }

public List<Movie> movies;
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db = MovieDatabase.getInstance(requireContext());
        reviewDb = ReviewDatabase.getInstance(requireContext());
        moviedao = db.movieDAO();
        NavController navController = NavHostFragment.findNavController(this);
        new Thread(() -> {
            popDB();
            movies = moviedao.getMovies();
        }).start();

        for (int i = 0; i < Imgs.length; i++) {
            final int index = i;

            view.findViewById(Imgs[i]).setOnClickListener(v -> {
                Movie m = movies.get(index);
                int drawable_id = m.posterID;
                Bundle bundle = new Bundle();
                bundle.putInt("image_id", drawable_id);
                navController.navigate(R.id.action_dashboard_to_review, bundle);

            });

        }
    }


    void popDB(){
        Movie m1 = new Movie("Avatar",2009,R.drawable.avatar,"A paraplegic Marine dispatched to the moon Pandora on a unique mission becomes torn between following his orders and protecting the world he feels is his home.","7.9");
        moviedao.insertMovie(m1);
        Movie m2 = new Movie("Avengers: Endgame",2019,R.drawable.endgame,"After the devastating events of Avengers: Infinity War (2018), the universe is in ruins. With the help of remaining allies, the Avengers assemble once more in order to reverse Thanos' actions and restore balance to the universe.","8.4");
        moviedao.insertMovie(m2);
        Movie m3 = new Movie("Titanic",1997,R.drawable.titanic,"A seventeen-year-old aristocrat falls in love with a kind but poor artist aboard the luxurious, ill-fated R.M.S. Titanic.","7.9");
        moviedao.insertMovie(m3);
        Movie m4 = new Movie("The Lion King",1994,R.drawable.lionking,"Lion prince Simba and his father are targeted by his bitter uncle, who wants to ascend the throne himself.","8.5");
        moviedao.insertMovie(m4);
        Movie m5 = new Movie("Star Wars: The Force Awakens",2016,R.drawable.starwars_tfa,"Scavenger girl Rey leaves her junkyard home to fulfill her destiny of escorting a robot around the galaxy. Mike Nelson, Bill Corbett, and Kevin Murphy are here to see if there's more to the story in this humorous commentary.","2.8");
        moviedao.insertMovie(m5);
        Movie m6 = new Movie("Avengers: Infinity War",2018,R.drawable.infinity_war,"The Avengers and their allies must be willing to sacrifice all in an attempt to defeat the powerful Thanos before his blitz of devastation and ruin puts an end to the universe.","8.4");
        moviedao.insertMovie(m6);
        Movie m7 = new Movie("Spider-Man: No Way Home",2021,R.drawable.spider_man_nwh,"With Spider-Man's identity now revealed, Peter asks Doctor Strange for help. When a spell goes wrong, dangerous foes from other worlds start to appear.","8.2");
        moviedao.insertMovie(m7);
        Movie m8 = new Movie("Avatar: The Way of Water",2022,R.drawable.avatar_twow,"Jake Sully lives with his newfound family formed on the extrasolar moon Pandora. Once a familiar threat returns to finish what was previously started, Jake must work with Neytiri and the army of the Na'vi race to protect their home.","7.5");
        moviedao.insertMovie(m8);
        Movie m9 = new Movie("The Avengers",2012,R.drawable.the_avengers,"Earth's mightiest heroes must come together and learn to fight as a team if they are going to stop the mischievous Loki and his alien army from enslaving humanity.","8.0");
        moviedao.insertMovie(m9);
        Movie m10 = new Movie("Furious 7",2015,R.drawable.furious7,"Deckard Shaw seeks revenge against Dominic Toretto and his family for his comatose brother.","7.1");
        moviedao.insertMovie(m10);
        Movie m11 = new Movie("The Godfather",1972,R.drawable.the_godfather,"The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.","9.2");
        moviedao.insertMovie(m11);
        Movie m12 = new Movie("The Dark Knight",2008,R.drawable.the_dark_knight,"When a menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman, James Gordon and Harvey Dent must work together to put an end to the madness.","9.1");
        moviedao.insertMovie(m12);
        Movie m13 = new Movie("The Shawshank Redemption",1994,R.drawable.shawshank,"A banker convicted of uxoricide forms a friendship over a quarter century with a hardened convict, while maintaining his innocence and trying to remain hopeful through simple compassion.","9.3");
        moviedao.insertMovie(m13);
        Movie m14 = new Movie("The Godfather: Part II",1974,R.drawable.the_godfather_two,"The early life and career of Vito Corleone in 1920s New York City is portrayed, while his son, Michael, expands and tightens his grip on the family crime syndicate.","9.0");
        moviedao.insertMovie(m14);
        Movie m15 = new Movie("12 Angry Men",1957,R.drawable.twelve_angry_men,"The jury in a New York City murder trial is frustrated by a single member whose skeptical caution forces them to more carefully consider the evidence before jumping to a hasty verdict.","9.0");
        moviedao.insertMovie(m15);
        Movie m16 = new Movie("Schindler's List",1993,R.drawable.schindlers_list,"In German-occupied Poland during World War II, industrialist Oskar Schindler gradually becomes concerned for his Jewish workforce after witnessing their persecution by the Nazis.","9.0");
        moviedao.insertMovie(m16);
        Movie m17 = new Movie("The Lord of the Rings: The Return of the King",2003,R.drawable.lodr_trotk,"Gandalf and Aragorn lead the World of Men against Sauron's army to draw his gaze from Frodo and Sam as they approach Mount Doom with the One Ring.","9.0");
        moviedao.insertMovie(m17);
        Movie m18 = new Movie("Pulp Fiction",1994,R.drawable.pulp_fiction,"The lives of two mob hitmen, a boxer, a gangster and his wife, and a pair of diner bandits intertwine in four tales of violence and redemption.","8.8");
        moviedao.insertMovie(m18);
        Movie m19 = new Movie("The Lord of the Rings: The Fellowship of the Ring",2001,R.drawable.lotr_fotr,"A meek Hobbit from the Shire and eight companions set out on a journey to destroy the powerful One Ring and save Middle-earth from the Dark Lord Sauron.","8.9");
        moviedao.insertMovie(m19);
        Movie m20 = new Movie("Forrest Gump",1994,R.drawable.forrest_gump,"The history of the United States from the 1950s to the '70s unfolds from the perspective of an Alabama man with an IQ of 75, who yearns to be reunited with his childhood sweetheart.","8.8");
        moviedao.insertMovie(m20);
        Movie m21 = new Movie("Wicked: For Good",2025,R.drawable.wicked,"Elphaba, the future Wicked Witch of the West and her relationship with Glinda, the Good Witch of the North. The second of a two-part feature film adaptation of the Broadway musical","7.1");
        moviedao.insertMovie(m21);
        Movie m22 = new Movie("Zootopia 2",2025,R.drawable.zootopia_two,"Brave rabbit cop Judy Hopps and her friend, the fox Nick Wilde, team up again to crack a new case, the most perilous and intricate of their careers.","7.8");
        moviedao.insertMovie(m22);
        Movie m23 = new Movie("Predator: Badlands",2025,R.drawable.predator_badlands,"A young Predator outcast from his clan finds an unlikely ally on his journey in search of the ultimate adversary.","7.6");
        moviedao.insertMovie(m23);
        Movie m24 = new Movie("Eternity",2025,R.drawable.eternity,"In an afterlife where souls have one week to decide where to spend eternity, Joan is faced with the impossible choice between the man she spent her life with, and her first love, who died young and has waited decades for her to arrive.","7.2");
        moviedao.insertMovie(m24);
        Movie m25 = new Movie("Christy",2025,R.drawable.christy,"Tells the story of Christy Martin, the most successful female boxer of the 90s.","6.0");
        moviedao.insertMovie(m25);
        Movie m26 = new Movie("Frankenstein",2025,R.drawable.frankenstein,"Dr. Victor Frankenstein, a brilliant but egotistical scientist, brings a creature to life in a monstrous experiment that ultimately leads to the undoing of both the creator and his tragic creation.","7.5");
        moviedao.insertMovie(m26);
        Movie m27 = new Movie("Bugonia",2025,R.drawable.bugonia,"Two conspiracy-obsessed young men kidnap the high-powered CEO of a major company, convinced that she is an alien intent on destroying planet Earth.","7.6");
        moviedao.insertMovie(m27);
        Movie m28 = new Movie("Now You See Me: Now You Don't",2025,R.drawable.nysmnyd,"A diamond heist reunites retired Horsemen illusionists with new performers Greenblatt, Smith and Sessa as they target dangerous criminals.","6.3");
        moviedao.insertMovie(m28);
        Movie m29 = new Movie("Regretting You",2025,R.drawable.regretting_you,"A mother and daughter must grapple with what's left after a devastating accident reveals a shocking betrayal and forces them to confront family secrets, redefine love, and rediscover themselves.","6.2");
        moviedao.insertMovie(m29);
        Movie m30 = new Movie("Black Phone 2",2025,R.drawable.black_phone_2,"As Finn, now 17, struggles with life after his captivity, his sister begins receiving calls in her dreams from the black phone and seeing disturbing visions of three boys being stalked at a winter camp known as Alpine Lake.","6.2");
        moviedao.insertMovie(m30);
        Movie m31 = new Movie("Parasite",2019,R.drawable.parasite,"Greed and class discrimination threaten the newly formed symbiotic relationship between the wealthy Park family and the destitute Kim clan.","8.5");
        moviedao.insertMovie(m31);
        Movie m32 = new Movie("Dune: Part One",2021,R.drawable.dune,"Paul Atreides arrives on Arrakis after his father accepts the stewardship of the dangerous planet. However, chaos ensues after a betrayal as forces clash to control melange, a precious resource.","8.0");
        moviedao.insertMovie(m32);
        Movie m33 = new Movie("Eternal Sunshine of the Spotless Mind",2004,R.drawable.eternal_sunshine,"When their relationship turns sour, a couple undergoes a medical procedure to have each other erased from their memories forever.","8.3");
        moviedao.insertMovie(m33);
        Movie m34 = new Movie("Scott Pilgrim vs the World",2010,R.drawable.scott_pilgrim,"A young man must defeat his new girlfriend's seven evil exes, who are willing to do anything to prevent her happiness with someone else.","7.5");
        moviedao.insertMovie(m34);
        Movie m35 = new Movie("The Truman Show",1998,R.drawable.truman_show,"An insurance salesman begins to suspect that his whole life is actually some sort of reality TV show.","8.3");
        moviedao.insertMovie(m35);
        Movie m36 = new Movie("Marcel the Shell with Shoes on",2022,R.drawable.marcel_the_shell,"A cash-strapped documentary maker decides to make his newest documentary about a mollusk shell he finds living in his Airbnb with his friends.","7.6");
        moviedao.insertMovie(m36);
        Movie m37 = new Movie("Bodies Bodies Bodies",2022,R.drawable.bodies_bodies_bodies,"When a group of rich 20-somethings plan a hurricane party at a remote family mansion, a party game turns deadly.","6.2");
        moviedao.insertMovie(m37);
        Movie m38 = new Movie("Pearl",2022,R.drawable.pearl,"In 1918, a young woman on the brink of madness pursues stardom in a desperate attempt to escape the drudgery, isolation, and lovelessness of life on her parents' farm." ,"7.0");
        moviedao.insertMovie(m38);
        Movie m39 = new Movie("Babygirl",2024,R.drawable.babygirl,"A high-powered CEO puts her career and family on the line when she begins a torrid affair with her much-younger intern.","5.8");
        moviedao.insertMovie(m39);
        Movie m40 = new Movie("Waves",2019,R.drawable.waves,"Traces the journey of a suburban family - led by a well-intentioned but domineering father - as they navigate love, forgiveness, and coming together in the aftermath of a loss.","7.5");
        moviedao.insertMovie(m40);

//



        movies = moviedao.getMovies();
        Log.i("DB_TEST", "Movies in DB: " + movies.size());



    }




}


