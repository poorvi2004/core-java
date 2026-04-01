class Series {
    int seriesId;
    String seriesName;
    String genre;
    String platform;
    int seasons;
    Episode episode;
    public void getSeriesDetails() {
        System.out.println("the series Id is " + seriesId);
        System.out.println("the series Name is " + seriesName);
        System.out.println("the series genre is " + genre);
        System.out.println("the series platform is " + platform);
        System.out.println("the series seasons is " + seasons);
        episode.getEpisodeDetails();
    }
}