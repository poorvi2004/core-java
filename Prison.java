class Prison {

    int prisonId;
    String location;
    Criminal criminal;

    Prison() {}

    Prison(int prisonId, String location, Criminal criminal) {
        this.prisonId = prisonId;
        this.location = location;
        this.criminal = criminal;
    }

    public void getPrisonDetails() {
        System.out.println("Prison Id: " + prisonId);
        System.out.println("Location: " + location);
        criminal.getCriminalDetails();
    }

    public boolean createCriminal(Criminal criminal) {
        this.criminal = criminal;
        return true;
    }
}