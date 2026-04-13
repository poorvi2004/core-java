class PVRExecutorOne {
    public static void main(String[] args) {

        PVR p = new PVR();
        p.pvrId = 1;
        p.location = "Bangalore";

        Screen s = new Screen();
        s.screenNo = 5;
        s.type = "IMAX";

        p.createScreen(s);
        p.getPVRDetails();
    }
}