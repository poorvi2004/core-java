class TrafficSignal {

    int signalId;
    String signalLocation;
    String signalType;
    Cop cop;
	
	TrafficSignal(int signalId,String signalLocation,Cop cop){
		
		this.signalId=signalId;
		this.signalLocation=signalLocation;
		
	}
	public void getSignalDetails() {
        System.out.println("the signal Id is:" + signalId);
        System.out.println("the signal Location is:" + signalLocation);
        System.out.println("the signal Type is:" + signalType);

		cop.getCopDetails();
}
TrafficSignal(){
	
	
}
public boolean createCop(Cop cop){
	this.cop=cop;
	return true;
	
}
}