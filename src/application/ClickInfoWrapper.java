package application;

public class ClickInfoWrapper {
	private ClickInfo sequence;
    
	public ClickInfoWrapper(ClickInfo sequence) {
		this.sequence = sequence;
	}
	
	public ClickInfo getClickInfo() {
        return sequence;
    }
	
	public void setClickInfo(ClickInfo sequence) {
        this.sequence = sequence;
    }
}
