class IPLExecutorTwo {
    public static void main(String[] args) {

        RCB r = new RCB();
        IPL i = new IPL(1, "TATA", r);

        r.captain = "Virat";
        r.trophies = 0;

        i.createRCB(r);
        i.getIPLDetails();
    }
}