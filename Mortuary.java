class Mortuary {

    int id;
    String location;
    DeadBody deadBody;

    Mortuary() {}

    Mortuary(int id, String location, DeadBody deadBody) {
        this.id = id;
        this.location = location;
    }

    public void getDetails() {
        System.out.println("Mortuary Id: " + id);
        System.out.println("Location: " + location);
        deadBody.getDeadBodyDetails();
    }

    public boolean createDeadBody(DeadBody deadBody) {
        this.deadBody = deadBody;
        return true;
    }
}