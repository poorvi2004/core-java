class Politician {

    int id;
    String name;
    Voter voter;

  

    Politician(int id, String name, Voter voter) {
        this.id = id;
        this.name = name;
        this.voter = voter;
    }

    public void getPoliticianDetails() {
        System.out.println("Politician Id: " + id);
        System.out.println("Name: " + name);
        voter.getVoterDetails();
    }

    public boolean createVoter(Voter voter) {
        this.voter = voter;
        return true;
    }
}