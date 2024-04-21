public class Q2 implements State{
	public void function(char c, Parser parser){
		if (c=='0'){
			parser.setState(2);
		}else if (c=='1'){
			parser.setState(2);
		}else {
			parser.setState(-1);
		}
	}
}