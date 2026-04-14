class MovieExecutor {

    public static void main(String[] args) {

        Movie m1 = new Movie();
        m1.id = 1;
        m1.name = "Inception";

        Movie m2 = new Movie();
        m2.id = 2;
        m2.name = "Interstellar";

        Movie m3 = new Movie();
        m3.id = 3;
        m3.name = "The Dark Knight";

        Movie m4 = new Movie();
        m4.id = 4;
        m4.name = "Avatar";

        Movie m5 = new Movie();
        m5.id = 5;
        m5.name = "Titanic";

        Movie m6 = new Movie();
        m6.id = 6;
        m6.name = "Gladiator";

        Movie m7 = new Movie();
        m7.id = 7;
        m7.name = "The Matrix";

        Movie m8 = new Movie();
        m8.id = 8;
        m8.name = "Joker";

        Movie m9 = new Movie();
        m9.id = 9;
        m9.name = "The Avengers";

        Movie m10 = new Movie();
        m10.id = 10;
        m10.name = "Parasite";

        Movie m11 = new Movie();
        m11.id = 11;
        m11.name = "Pulp Fiction";

        Movie m12 = new Movie();
        m12.id = 12;
        m12.name = "Fight Club";

        Movie m13 = new Movie();
        m13.id = 13;
        m13.name = "Inception";

        Movie m14 = new Movie();
        m14.id = 14;
        m14.name = "The Lion King";

        Movie m15 = new Movie();
        m15.id = 15;
        m15.name = "Braveheart";

        Movie arr[] = new Movie;

        arr = m1;
        arr = m2;
        arr = m3;
        arr = m4;
        arr = m5;
        arr = m6;
        arr = m7;
        arr = m8;
        arr = m9;
        arr = m10;
        arr = m11;
        arr = m12;
        arr = m13;
        arr = m14;
        arr = m15;

        for (Movie m : arr) {

            System.out.println("ID: " + m.id);
            System.out.println("Name: " + m.name);
        }
    }
}
class Movie {

    int id;
    String name;
}