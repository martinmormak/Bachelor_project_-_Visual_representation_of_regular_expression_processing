public class Parser {
	private int state;
	private int end;

private static final int Q0 = 0;
private static final int Q1 = 1;
private static final int Q2 = 2;
	private static final int ERROR_STATE = -1;	public void setState(int state) {
		this.state = state;
	}

	public void setEnd(int end) {
		this.end = end;
	}

	public int parse(String s){
		setState(Q0);
		setEnd(-1);
		State stateClass = null;

		for(int i=0;i<s.length();i++){
			char c=s.charAt(i);
			switch(state){
				case Q0:{
					stateClass=new Q0();
					break;
				}
                case Q1:{
					setEnd(i);
					stateClass=new Q1();
					break;
				}
                case Q2:{
					setEnd(i);
					stateClass=new Q2();
					break;
				}
                case ERROR_STATE:{
					return end;
				}
				default:{
					break;
				}
			}
			if(stateClass!=null) {
				stateClass.function(c, this);
			}else {
				return end;
			}
		}
		return end;
	}
}