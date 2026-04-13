class PoliticianExecutorOne {
    public static void main(String[] args) {
        Politician p = new Politician();
        p.id = 1;
        p.name = "Leader";

        Voter v = new Voter();
        v.voterName = "Ravi";
        v.age = 25;

        p.createVoter(v);
        p.getPoliticianDetails();
    }
}