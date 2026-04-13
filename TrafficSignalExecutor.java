class TrafficSignalExecutor{

public static void main(String[] any){

TrafficSignal t = new TrafficSignal();
t.signalId=1;
t.signalLocation="Banglore";
t.signalType="traffic";

Cop c=new Cop();
c.copId=1;
c.copName="jon";

t.cop=c;
t.getSignalDetails();

}
 }