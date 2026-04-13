class MortuaryExecutor {
    public static void main(String[] args) {

        Mortuary m = new Mortuary();
        m.id = 1;
        m.location = "City Hospital";

        DeadBody d = new DeadBody();
        d.name = "Unknown";
        d.age = 40;

        m.deadBody = d;
        m.getDetails();
    }
}