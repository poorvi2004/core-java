class PoliticianExecutorTwo {
    public static void main(String[] args) {
        Voter v = new Voter();
        Politician p = new Politician(1, "Leader", v);

        v.voterName = "Ravi";
        v.age = 25;

        p.createVoter(v);
        p.getPoliticianDetails();
    }
}