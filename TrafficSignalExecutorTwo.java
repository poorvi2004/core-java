class TrafficSignalExecutorTwo{

public static void main(String[] any){

Cop c=new Cop();

TrafficSignal t=new TrafficSignal(1,"Banglore",c);


c.copId=1;
c.copName="jon";

t.createCop(c);
t.getSignalDetails();

}
 }