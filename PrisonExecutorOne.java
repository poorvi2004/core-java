class PrisonExecutorOne {
    public static void main(String[] args) {

        Prison p = new Prison();
        p.prisonId = 1;
        p.location = "Central Jail";

        Criminal c = new Criminal();
        c.name = "Ravi";
        c.crime = "Theft";

        p.createCriminal(c);
        p.getPrisonDetails();
    }
}