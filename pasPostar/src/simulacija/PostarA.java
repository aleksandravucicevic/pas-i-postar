package simulacija;

public class PostarA extends Postar {
	
	public double brzina(double t) {
		if(t<3.0)
			return 0.0;
		return 5;
	}
}
