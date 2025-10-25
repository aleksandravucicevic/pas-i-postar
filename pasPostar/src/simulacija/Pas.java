package simulacija;

import java.io.*;

abstract public class Pas {
	protected double x, y;
	protected boolean tip2 = false;
	
	public Pas() {
		this.x = 0;
		this.y = 20;
		this.tip2 = false;
	}
	
	public double getX() {
		return x;
	}
	
	public double getY() {
		return y;
	}
	
	public abstract double brzina(double t, double dt, PrintWriter out);
	
	public void pomjeri(double t, double postarX, double dt, PrintWriter out) {
		double s = brzina(t, dt, out);
		// udaljenost izmedju psa i postara po x osi
		double dx = postarX - x;
		// udaljenost izmedju psa i postara po y osi
		double dy = -y;
		double dist = Math.sqrt(dx*dx + dy*dy);
		
		if(dist > 0) {
			// udaljenost koju pas predje tokom dt
			double step = s*dt;
			if(step > dist)
				step = dist;
			
			// dx/dist odnosno dy/dist -> komponenta jedinicnog vektora od psa prema postaru (normalizovanje pravca kretanja)
			x += step * (dx/dist);
			y += step * (dy/dist);
		}
	}
	
	public double udaljenost(double postarX) {
		double dx = postarX - x;
		return Math.sqrt(dx*dx + y*y);
	}
	
}
