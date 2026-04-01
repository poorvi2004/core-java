class MovieExecutor {
    public static void main(String[] args) {
       
Movie mv1 = new Movie();
mv1.movieId = 1;
mv1.movieName = "KGF";
mv1.genre = "Action";
mv1.director = "prashan neel";
mv1.releaseYear = 2001;

Actor ac1 = new Actor();
ac1.actorId = 401;
ac1.actorName = "yash";
ac1.nationality = "American";
ac1.age = 26;
ac1.famousFor = "Movie_1";

mv1.actor = ac1;
mv1.getMovieDetails();


Movie mv2 = new Movie();
mv2.movieId = 2;
mv2.movieName = "puspa";
mv2.genre = "Comedy";
mv2.director = "sukumar";
mv2.releaseYear = 2002;

Actor ac2 = new Actor();
ac2.actorId = 402;
ac2.actorName = "Allu arjun";
ac2.nationality = "Indian";
ac2.age = 27;
ac2.famousFor = "Movie_2";

mv2.actor = ac2;
mv2.getMovieDetails();


Movie mv3 = new Movie();
mv3.movieId = 3;
mv3.movieName = "RRR";
mv3.genre = "Drama";
mv3.director = "S.s rajamouli";
mv3.releaseYear = 2003;

Actor ac3 = new Actor();
ac3.actorId = 403;
ac3.actorName = "Ram chanran";
ac3.nationality = "American";
ac3.age = 28;
ac3.famousFor = "Movie_3";

mv3.actor = ac3;
mv3.getMovieDetails();


Movie mv4 = new Movie();
mv4.movieId = 4;
mv4.movieName = "baahubali";
mv4.genre = "Thriller";
mv4.director = "rajmouli";
mv4.releaseYear = 2004;

Actor ac4 = new Actor();
ac4.actorId = 404;
ac4.actorName = "prabhas";
ac4.nationality = "Indian";
ac4.age = 29;
ac4.famousFor = "Movie_4";

mv4.actor = ac4;
mv4.getMovieDetails();


Movie mv5 = new Movie();
mv5.movieId = 5;
mv5.movieName = "pokrii";
mv5.genre = "Romance";
mv5.director = "puri jaganadh";
mv5.releaseYear = 2005;

Actor ac5 = new Actor();
ac5.actorId = 405;
ac5.actorName = "mahesh babu";
ac5.nationality = "American";
ac5.age = 30;
ac5.famousFor = "Movie_5";

mv5.actor = ac5;
mv5.getMovieDetails();


Movie mv6 = new Movie();
mv6.movieId = 6;
mv6.movieName = "temper";
mv6.genre = "Action";
mv6.director = "Puri  jagandh";
mv6.releaseYear = 2006;

Actor ac6 = new Actor();
ac6.actorId = 406;
ac6.actorName = "Jr NTR";
ac6.nationality = "Indian";
ac6.age = 31;
ac6.famousFor = "Movie_6";

mv6.actor = ac6;
mv6.getMovieDetails();


Movie mv7 = new Movie();
mv7.movieId = 7;
mv7.movieName = "master";
mv7.genre = "Comedy";
mv7.director = "lokesh";
mv7.releaseYear = 2007;

Actor ac7 = new Actor();
ac7.actorId = 407;
ac7.actorName = "vijay";
ac7.nationality = "American";
ac7.age = 32;
ac7.famousFor = "Movie_7";

mv7.actor = ac7;
mv7.getMovieDetails();


Movie mv8 = new Movie();
mv8.movieId = 8;
mv8.movieName = "vishwam";
mv8.genre = "Drama";
mv8.director = "siva";
mv8.releaseYear = 2008;

Actor ac8 = new Actor();
ac8.actorId = 408;
ac8.actorName = "ajith kumar";
ac8.nationality = "Indian";
ac8.age = 33;
ac8.famousFor = "Movie_8";

mv8.actor = ac8;
mv8.getMovieDetails();


Movie mv9 = new Movie();
mv9.movieId = 9;
mv9.movieName = "soorarai pattru";
mv9.genre = "Thriller";
mv9.director = "shiva";
mv9.releaseYear = 2009;

Actor ac9 = new Actor();
ac9.actorId = 409;
ac9.actorName = "suriya";
ac9.nationality = "American";
ac9.age = 34;
ac9.famousFor = "Movie_9";

mv9.actor = ac9;
mv9.getMovieDetails();


Movie mv10 = new Movie();
mv10.movieId = 10;
mv10.movieName = "ashurn";
mv10.genre = "Romance";
mv10.director = "vetrimaaran";
mv10.releaseYear = 2010;

Actor ac10 = new Actor();
ac10.actorId = 410;
ac10.actorName = "dhanush";
ac10.nationality = "Indian";
ac10.age = 35;
ac10.famousFor = "Movie_10";

mv10.actor = ac10;
mv10.getMovieDetails();


Movie mv11 = new Movie();
mv11.movieId = 11;
mv11.movieName = "entiran";
mv11.genre = "Action";
mv11.director = "Shankar";
mv11.releaseYear = 2011;

Actor ac11 = new Actor();
ac11.actorId = 411;
ac11.actorName = "Rajinikanth";
ac11.nationality = "American";
ac11.age = 36;
ac11.famousFor = "Movie_11";

mv11.actor = ac11;
mv11.getMovieDetails();


Movie mv12 = new Movie();
mv12.movieId = 12;
mv12.movieName = "vikram";
mv12.genre = "Comedy";
mv12.director = "lokesh";
mv12.releaseYear = 2012;

Actor ac12 = new Actor();
ac12.actorId = 412;
ac12.actorName = "Kamal hassan";
ac12.nationality = "Indian";
ac12.age = 37;
ac12.famousFor = "Movie_12";

mv12.actor = ac12;
mv12.getMovieDetails();


Movie mv13 = new Movie();
mv13.movieId = 13;
mv13.movieName = "Pathaan";
mv13.genre = "Drama";
mv13.director = "Siddarth";
mv13.releaseYear = 2013;

Actor ac13 = new Actor();
ac13.actorId = 413;
ac13.actorName = "Shah rukh khan";
ac13.nationality = "American";
ac13.age = 38;
ac13.famousFor = "Movie_13";

mv13.actor = ac13;
mv13.getMovieDetails();


Movie mv14 = new Movie();
mv14.movieId = 14;
mv14.movieName = "Bajarangi bhaijan";
mv14.genre = "Thriller";
mv14.director = "Kabir khan";
mv14.releaseYear = 2014;

Actor ac14 = new Actor();
ac14.actorId = 414;
ac14.actorName = "Salam Khan";
ac14.nationality = "Indian";
ac14.age = 39;
ac14.famousFor = "Movie_14";

mv14.actor = ac14;
mv14.getMovieDetails();


Movie mv15 = new Movie();
mv15.movieId = 15;
mv15.movieName = "Dasa";
mv15.genre = "Romance";
mv15.director = "Dangal";
mv15.releaseYear = 2015;

Actor ac15 = new Actor();
ac15.actorId = 415;
ac15.actorName = "Darshan";
ac15.nationality = "American";
ac15.age = 40;
ac15.famousFor = "Movie_15";

mv15.actor = ac15;
mv15.getMovieDetails();


Movie mv16 = new Movie();
mv16.movieId = 16;
mv16.movieName = "War";
mv16.genre = "Action";
mv16.director = "Akshaya";
mv16.releaseYear = 2016;

Actor ac16 = new Actor();
ac16.actorId = 416;
ac16.actorName = "Anurag sing";
ac16.nationality = "Indian";
ac16.age = 41;
ac16.famousFor = "Movie_16";

mv16.actor = ac16;
mv16.getMovieDetails();


Movie mv17 = new Movie();
mv17.movieId = 17;
mv17.movieName = "Kantara";
mv17.genre = "Comedy";
mv17.director = "Rakshith setty";
mv17.releaseYear = 2017;

Actor ac17 = new Actor();
ac17.actorId = 417;
ac17.actorName = "Rakshit";
ac17.nationality = "American";
ac17.age = 42;
ac17.famousFor = "Movie_17";

mv17.actor = ac17;
mv17.getMovieDetails();


Movie mv18 = new Movie();
mv18.movieId = 18;
mv18.movieName = "Gully boys";
mv18.genre = "Drama";
mv18.director = "zoya ahhtar";
mv18.releaseYear = 2018;

Actor ac18 = new Actor();
ac18.actorId = 418;
ac18.actorName = "hrithik";
ac18.nationality = "Indian";
ac18.age = 43;
ac18.famousFor = "Movie_18";

mv18.actor = ac18;
mv18.getMovieDetails();


Movie mv19 = new Movie();
mv19.movieId = 19;
mv19.movieName = "Kesari";
mv19.genre = "Thriller";
mv19.director = "Siddharth";
mv19.releaseYear = 2019;

Actor ac19 = new Actor();
ac19.actorId = 419;
ac19.actorName = "Akshya";
ac19.nationality = "American";
ac19.age = 44;
ac19.famousFor = "Movie_19";

mv19.actor = ac19;
mv19.getMovieDetails();


Movie mv20 = new Movie();
mv20.movieId = 20;
mv20.movieName = "Bul bul";
mv20.genre = "Romance";
mv20.director = "Guru";
mv20.releaseYear = 2020;

Actor ac20 = new Actor();
ac20.actorId = 420;
ac20.actorName = "Drashan";
ac20.nationality = "Indian";
ac20.age = 25;
ac20.famousFor = "Movie_20";

mv20.actor = ac20;
mv20.getMovieDetails();


Movie mv21 = new Movie();
mv21.movieId = 21;
mv21.movieName = "Kirathaka";
mv21.genre = "Action";
mv21.director = "krishna";
mv21.releaseYear = 2021;

Actor ac21 = new Actor();
ac21.actorId = 421;
ac21.actorName = "yash";
ac21.nationality = "American";
ac21.age = 26;
ac21.famousFor = "Movie_21";

mv21.actor = ac21;
mv21.getMovieDetails();


Movie mv22 = new Movie();
mv22.movieId = 22;
mv22.movieName = "Appu";
mv22.genre = "Comedy";
mv22.director = "Rajesh";
mv22.releaseYear = 2022;

Actor ac22 = new Actor();
ac22.actorId = 422;
ac22.actorName = "Punit";
ac22.nationality = "Indian";
ac22.age = 27;
ac22.famousFor = "Movie_22";

mv22.actor = ac22;
mv22.getMovieDetails();


Movie mv23 = new Movie();
mv23.movieId = 23;
mv23.movieName = "Drama";
mv23.genre = "Drama";
mv23.director = "Lokesh";
mv23.releaseYear = 2023;

Actor ac23 = new Actor();
ac23.actorId = 423;
ac23.actorName = "Yash";
ac23.nationality = "American";
ac23.age = 28;
ac23.famousFor = "Movie_23";

mv23.actor = ac23;
mv23.getMovieDetails();


Movie mv24 = new Movie();
mv24.movieId = 24;
mv24.movieName = "Bramhostava";
mv24.genre = "Thriller";
mv24.director = "jayanna";
mv24.releaseYear = 2024;

Actor ac24 = new Actor();
ac24.actorId = 424;
ac24.actorName = "dev";
ac24.nationality = "Indian";
ac24.age = 29;
ac24.famousFor = "Movie_24";

mv24.actor = ac24;
mv24.getMovieDetails();


Movie mv25 = new Movie();
mv25.movieId = 25;
mv25.movieName = "Drisyam";
mv25.genre = "Romance";
mv25.director = "Nishikant kamat";
mv25.releaseYear = 2025;

Actor ac25 = new Actor();
ac25.actorId = 425;
ac25.actorName = "Ajay";
ac25.nationality = "American";
ac25.age = 30;
ac25.famousFor = "Movie_25";

mv25.actor = ac25;
mv25.getMovieDetails();


Movie mv26 = new Movie();
mv26.movieId = 26;
mv26.movieName = "Robbert";
mv26.genre = "Action";
mv26.director = "Tharun sudir";
mv26.releaseYear = 2026;

Actor ac26 = new Actor();
ac26.actorId = 426;
ac26.actorName = "darsahn";
ac26.nationality = "Indian";
ac26.age = 31;
ac26.famousFor = "Movie_26";

mv26.actor = ac26;
mv26.getMovieDetails();


Movie mv27 = new Movie();
mv27.movieId = 27;
mv27.movieName = "Poer";
mv27.genre = "Comedy";
mv27.director = "Madesh";
mv27.releaseYear = 2027;

Actor ac27 = new Actor();
ac27.actorId = 427;
ac27.actorName = "Punith";
ac27.nationality = "American";
ac27.age = 32;
ac27.famousFor = "Movie_27";

mv27.actor = ac27;
mv27.getMovieDetails();


Movie mv28 = new Movie();
mv28.movieId = 28;
mv28.movieName = "Bheesma";
mv28.genre = "Drama";
mv28.director = "Pritvi";
mv28.releaseYear = 2028;

Actor ac28 = new Actor();
ac28.actorId = 428;
ac28.actorName = "Mohanal";
ac28.nationality = "Indian";
ac28.age = 33;
ac28.famousFor = "Movie_28";

mv28.actor = ac28;
mv28.getMovieDetails();


Movie mv29 = new Movie();
mv29.movieId = 29;
mv29.movieName = "Milana";
mv29.genre = "Thriller";
mv29.director = "Amal";
mv29.releaseYear = 2029;

Actor ac29 = new Actor();
ac29.actorId = 429;
ac29.actorName = "Punith";
ac29.nationality = "American";
ac29.age = 34;
ac29.famousFor = "Movie_29";

mv29.actor = ac29;
mv29.getMovieDetails();
    }
}
