class IPL {

    int id;
    String sponsor;
    RCB rcb;

    IPL() {}

    IPL(int id, String sponsor, RCB rcb) {
        this.id = id;
        this.sponsor = sponsor;
    }

    public void getIPLDetails() {
        System.out.println("IPL Id: " + id);
        System.out.println("Sponsor: " + sponsor);
        rcb.getRCBDetails();
    }

    public boolean createRCB(RCB rcb) {
        this.rcb = rcb;
        return true;
    }
}