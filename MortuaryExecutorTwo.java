class MortuaryExecutorTwo {
    public static void main(String[] args) {

        DeadBody d = new DeadBody();
        Mortuary m = new Mortuary(1, "City Hospital", d);

        d.name = "Unknown";
        d.age = 40;

        m.createDeadBody(d);
        m.getDetails();
    }
}