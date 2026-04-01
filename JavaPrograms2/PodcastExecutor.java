class PodcastExecutor {
    public static void main(String[] args) {

        Podcast pod1 = new Podcast();
        pod1.podcastId = 1;
        pod1.podcastName = "Podcast_1";
        pod1.host = "Host_1";
        pod1.category = "Tech";
        pod1.episodes = 15;

        Guest gu1 = new Guest();
        gu1.guestId = 901;
        gu1.guestName = "Guest_1";
        gu1.profession = "Entrepreneur";
        gu1.topic = "Topic_1";
        gu1.rating = "2/5";

        pod1.guest = gu1;
        pod1.getPodcastDetails();


        Podcast pod2 = new Podcast();
        pod2.podcastId = 2;
        pod2.podcastName = "Podcast_2";
        pod2.host = "Host_2";
        pod2.category = "Business";
        pod2.episodes = 20;

        Guest gu2 = new Guest();
        gu2.guestId = 902;
        gu2.guestName = "Guest_2";
        gu2.profession = "Developer";
        gu2.topic = "Topic_2";
        gu2.rating = "3/5";

        pod2.guest = gu2;
        pod2.getPodcastDetails();


        Podcast pod3 = new Podcast();
        pod3.podcastId = 3;
        pod3.podcastName = "Podcast_3";
        pod3.host = "Host_3";
        pod3.category = "Health";
        pod3.episodes = 25;

        Guest gu3 = new Guest();
        gu3.guestId = 903;
        gu3.guestName = "Guest_3";
        gu3.profession = "Doctor";
        gu3.topic = "Topic_3";
        gu3.rating = "4/5";

        pod3.guest = gu3;
        pod3.getPodcastDetails();


        Podcast pod4 = new Podcast();
        pod4.podcastId = 4;
        pod4.podcastName = "Podcast_4";
        pod4.host = "Host_4";
        pod4.category = "Comedy";
        pod4.episodes = 30;

        Guest gu4 = new Guest();
        gu4.guestId = 904;
        gu4.guestName = "Guest_4";
        gu4.profession = "Artist";
        gu4.topic = "Topic_4";
        gu4.rating = "5/5";

        pod4.guest = gu4;
        pod4.getPodcastDetails();


        Podcast pod5 = new Podcast();
        pod5.podcastId = 5;
        pod5.podcastName = "Podcast_5";
        pod5.host = "Host_5";
        pod5.category = "Education";
        pod5.episodes = 35;

        Guest gu5 = new Guest();
        gu5.guestId = 905;
        gu5.guestName = "Guest_5";
        gu5.profession = "Scientist";
        gu5.topic = "Topic_5";
        gu5.rating = "1/5";

        pod5.guest = gu5;
        pod5.getPodcastDetails();


        Podcast pod6 = new Podcast();
        pod6.podcastId = 6;
        pod6.podcastName = "Podcast_6";
        pod6.host = "Host_6";
        pod6.category = "Tech";
        pod6.episodes = 40;

        Guest gu6 = new Guest();
        gu6.guestId = 906;
        gu6.guestName = "Guest_6";
        gu6.profession = "Entrepreneur";
        gu6.topic = "Topic_6";
        gu6.rating = "2/5";

        pod6.guest = gu6;
        pod6.getPodcastDetails();


        Podcast pod7 = new Podcast();
        pod7.podcastId = 7;
        pod7.podcastName = "Podcast_7";
        pod7.host = "Host_7";
        pod7.category = "Business";
        pod7.episodes = 45;

        Guest gu7 = new Guest();
        gu7.guestId = 907;
        gu7.guestName = "Guest_7";
        gu7.profession = "Developer";
        gu7.topic = "Topic_7";
        gu7.rating = "3/5";

        pod7.guest = gu7;
        pod7.getPodcastDetails();


        Podcast pod8 = new Podcast();
        pod8.podcastId = 8;
        pod8.podcastName = "Podcast_8";
        pod8.host = "Host_8";
        pod8.category = "Health";
        pod8.episodes = 50;

        Guest gu8 = new Guest();
        gu8.guestId = 908;
        gu8.guestName = "Guest_8";
        gu8.profession = "Doctor";
        gu8.topic = "Topic_8";
        gu8.rating = "4/5";

        pod8.guest = gu8;
        pod8.getPodcastDetails();


        Podcast pod9 = new Podcast();
        pod9.podcastId = 9;
        pod9.podcastName = "Podcast_9";
        pod9.host = "Host_9";
        pod9.category = "Comedy";
        pod9.episodes = 55;

        Guest gu9 = new Guest();
        gu9.guestId = 909;
        gu9.guestName = "Guest_9";
        gu9.profession = "Artist";
        gu9.topic = "Topic_9";
        gu9.rating = "5/5";

        pod9.guest = gu9;
        pod9.getPodcastDetails();


        Podcast pod10 = new Podcast();
pod10.podcastId = 10;
pod10.podcastName = "Podcast_10";
pod10.host = "Host_10";
pod10.category = "Education";
pod10.episodes = 60;

Guest gu10 = new Guest();
gu10.guestId = 910;
gu10.guestName = "Guest_10";
gu10.profession = "Scientist";
gu10.topic = "Topic_10";
gu10.rating = "1/5";

pod10.guest = gu10;
pod10.getPodcastDetails();


Podcast pod11 = new Podcast();
pod11.podcastId = 11;
pod11.podcastName = "Podcast_11";
pod11.host = "Host_11";
pod11.category = "Tech";
pod11.episodes = 65;

Guest gu11 = new Guest();
gu11.guestId = 911;
gu11.guestName = "Guest_11";
gu11.profession = "Entrepreneur";
gu11.topic = "Topic_11";
gu11.rating = "2/5";

pod11.guest = gu11;
pod11.getPodcastDetails();


Podcast pod12 = new Podcast();
pod12.podcastId = 12;
pod12.podcastName = "Podcast_12";
pod12.host = "Host_12";
pod12.category = "Business";
pod12.episodes = 70;

Guest gu12 = new Guest();
gu12.guestId = 912;
gu12.guestName = "Guest_12";
gu12.profession = "Developer";
gu12.topic = "Topic_12";
gu12.rating = "3/5";

pod12.guest = gu12;
pod12.getPodcastDetails();


Podcast pod13 = new Podcast();
pod13.podcastId = 13;
pod13.podcastName = "Podcast_13";
pod13.host = "Host_13";
pod13.category = "Health";
pod13.episodes = 75;

Guest gu13 = new Guest();
gu13.guestId = 913;
gu13.guestName = "Guest_13";
gu13.profession = "Doctor";
gu13.topic = "Topic_13";
gu13.rating = "4/5";

pod13.guest = gu13;
pod13.getPodcastDetails();


Podcast pod14 = new Podcast();
pod14.podcastId = 14;
pod14.podcastName = "Podcast_14";
pod14.host = "Host_14";
pod14.category = "Comedy";
pod14.episodes = 80;

Guest gu14 = new Guest();
gu14.guestId = 914;
gu14.guestName = "Guest_14";
gu14.profession = "Artist";
gu14.topic = "Topic_14";
gu14.rating = "5/5";

pod14.guest = gu14;
pod14.getPodcastDetails();


Podcast pod15 = new Podcast();
pod15.podcastId = 15;
pod15.podcastName = "Podcast_15";
pod15.host = "Host_15";
pod15.category = "Education";
pod15.episodes = 85;

Guest gu15 = new Guest();
gu15.guestId = 915;
gu15.guestName = "Guest_15";
gu15.profession = "Scientist";
gu15.topic = "Topic_15";
gu15.rating = "1/5";

pod15.guest = gu15;
pod15.getPodcastDetails();


Podcast pod16 = new Podcast();
pod16.podcastId = 16;
pod16.podcastName = "Podcast_16";
pod16.host = "Host_16";
pod16.category = "Tech";
pod16.episodes = 90;

Guest gu16 = new Guest();
gu16.guestId = 916;
gu16.guestName = "Guest_16";
gu16.profession = "Entrepreneur";
gu16.topic = "Topic_16";
gu16.rating = "2/5";

pod16.guest = gu16;
pod16.getPodcastDetails();


Podcast pod17 = new Podcast();
pod17.podcastId = 17;
pod17.podcastName = "Podcast_17";
pod17.host = "Host_17";
pod17.category = "Business";
pod17.episodes = 95;

Guest gu17 = new Guest();
gu17.guestId = 917;
gu17.guestName = "Guest_17";
gu17.profession = "Developer";
gu17.topic = "Topic_17";
gu17.rating = "3/5";

pod17.guest = gu17;
pod17.getPodcastDetails();


Podcast pod18 = new Podcast();
pod18.podcastId = 18;
pod18.podcastName = "Podcast_18";
pod18.host = "Host_18";
pod18.category = "Health";
pod18.episodes = 100;

Guest gu18 = new Guest();
gu18.guestId = 918;
gu18.guestName = "Guest_18";
gu18.profession = "Doctor";
gu18.topic = "Topic_18";
gu18.rating = "4/5";

pod18.guest = gu18;
pod18.getPodcastDetails();


Podcast pod19 = new Podcast();
pod19.podcastId = 19;
pod19.podcastName = "Podcast_19";
pod19.host = "Host_19";
pod19.category = "Comedy";
pod19.episodes = 105;

Guest gu19 = new Guest();
gu19.guestId = 919;
gu19.guestName = "Guest_19";
gu19.profession = "Artist";
gu19.topic = "Topic_19";
gu19.rating = "5/5";

pod19.guest = gu19;
pod19.getPodcastDetails();


Podcast pod20 = new Podcast();
pod20.podcastId = 20;
pod20.podcastName = "Podcast_20";
pod20.host = "Host_20";
pod20.category = "Education";
pod20.episodes = 110;

Guest gu20 = new Guest();
gu20.guestId = 920;
gu20.guestName = "Guest_20";
gu20.profession = "Scientist";
gu20.topic = "Topic_20";
gu20.rating = "1/5";

pod20.guest = gu20;
pod20.getPodcastDetails();


Podcast pod21 = new Podcast();
pod21.podcastId = 21;
pod21.podcastName = "Podcast_21";
pod21.host = "Host_21";
pod21.category = "Tech";
pod21.episodes = 115;

Guest gu21 = new Guest();
gu21.guestId = 921;
gu21.guestName = "Guest_21";
gu21.profession = "Entrepreneur";
gu21.topic = "Topic_21";
gu21.rating = "2/5";

pod21.guest = gu21;
pod21.getPodcastDetails();


Podcast pod22 = new Podcast();
pod22.podcastId = 22;
pod22.podcastName = "Podcast_22";
pod22.host = "Host_22";
pod22.category = "Business";
pod22.episodes = 120;

Guest gu22 = new Guest();
gu22.guestId = 922;
gu22.guestName = "Guest_22";
gu22.profession = "Developer";
gu22.topic = "Topic_22";
gu22.rating = "3/5";

pod22.guest = gu22;
pod22.getPodcastDetails();


Podcast pod23 = new Podcast();
pod23.podcastId = 23;
pod23.podcastName = "Podcast_23";
pod23.host = "Host_23";
pod23.category = "Health";
pod23.episodes = 125;

Guest gu23 = new Guest();
gu23.guestId = 923;
gu23.guestName = "Guest_23";
gu23.profession = "Doctor";
gu23.topic = "Topic_23";
gu23.rating = "4/5";

pod23.guest = gu23;
pod23.getPodcastDetails();


Podcast pod24 = new Podcast();
pod24.podcastId = 24;
pod24.podcastName = "Podcast_24";
pod24.host = "Host_24";
pod24.category = "Comedy";
pod24.episodes = 130;

Guest gu24 = new Guest();
gu24.guestId = 924;
gu24.guestName = "Guest_24";
gu24.profession = "Artist";
gu24.topic = "Topic_24";
gu24.rating = "5/5";

pod24.guest = gu24;
pod24.getPodcastDetails();


Podcast pod25 = new Podcast();
pod25.podcastId = 25;
pod25.podcastName = "Podcast_25";
pod25.host = "Host_25";
pod25.category = "Education";
pod25.episodes = 135;

Guest gu25 = new Guest();
gu25.guestId = 925;
gu25.guestName = "Guest_25";
gu25.profession = "Scientist";
gu25.topic = "Topic_25";
gu25.rating = "1/5";

pod25.guest = gu25;
pod25.getPodcastDetails();


Podcast pod26 = new Podcast();
pod26.podcastId = 26;
pod26.podcastName = "Podcast_26";
pod26.host = "Host_26";
pod26.category = "Tech";
pod26.episodes = 140;

Guest gu26 = new Guest();
gu26.guestId = 926;
gu26.guestName = "Guest_26";
gu26.profession = "Entrepreneur";
gu26.topic = "Topic_26";
gu26.rating = "2/5";

pod26.guest = gu26;
pod26.getPodcastDetails();


Podcast pod27 = new Podcast();
pod27.podcastId = 27;
pod27.podcastName = "Podcast_27";
pod27.host = "Host_27";
pod27.category = "Business";
pod27.episodes = 145;

Guest gu27 = new Guest();
gu27.guestId = 927;
gu27.guestName = "Guest_27";
gu27.profession = "Developer";
gu27.topic = "Topic_27";
gu27.rating = "3/5";

pod27.guest = gu27;
pod27.getPodcastDetails();


Podcast pod28 = new Podcast();
pod28.podcastId = 28;
pod28.podcastName = "Podcast_28";
pod28.host = "Host_28";
pod28.category = "Health";
pod28.episodes = 150;

Guest gu28 = new Guest();
gu28.guestId = 928;
gu28.guestName = "Guest_28";
gu28.profession = "Doctor";
gu28.topic = "Topic_28";
gu28.rating = "4/5";

pod28.guest = gu28;
pod28.getPodcastDetails();

        Podcast pod29 = new Podcast();
        pod29.podcastId = 29;
        pod29.podcastName = "Podcast_29";
        pod29.host = "Host_29";
        pod29.category = "Comedy";
        pod29.episodes = 155;

        Guest gu29 = new Guest();
        gu29.guestId = 929;
        gu29.guestName = "Guest_29";
        gu29.profession = "Artist";
        gu29.topic = "Topic_29";
        gu29.rating = "5/5";

        pod29.guest = gu29;
        pod29.getPodcastDetails();

    }
}