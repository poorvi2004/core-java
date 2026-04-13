class PVRExecutorTwo {
    public static void main(String[] args) {

        Screen s = new Screen();
        PVR p = new PVR(1, "Bangalore", s);

        s.screenNo = 5;
        s.type = "IMAX";

        p.createScreen(s);
        p.getPVRDetails();
    }
}