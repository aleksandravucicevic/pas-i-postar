package simulacija;

abstract public class Postar {
	protected double x;
	
	abstract double brzina(double t);
	
	void pomjeri(double t, double dt) {
		x += brzina(t) * dt;
	}
	
	double pozicija(double t, double dt) {
		if(t == 0.0) {
			x = Main.rand.nextDouble();
		} else {
			pomjeri(t,dt);
		}
		
		return x;
	}
}
