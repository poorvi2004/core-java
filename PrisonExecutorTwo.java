class PrisonExecutorTwo {
    public static void main(String[] args) {

        Criminal c = new Criminal();
        Prison p = new Prison(1, "Central Jail", c);

        c.name = "Ravi";
        c.crime = "Theft";

        p.createCriminal(c);
        p.getPrisonDetails();
    }
}