class IPLExecutorOne {
    public static void main(String[] args) {

        IPL i = new IPL();
        i.id = 1;
        i.sponsor = "TATA";

        RCB r = new RCB();
        r.captain = "Virat";
        r.trophies = 0;

        i.createRCB(r);
        i.getIPLDetails();
    }
}