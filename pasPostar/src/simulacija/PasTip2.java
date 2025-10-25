package simulacija;

import java.io.*;

public class PasTip2 extends Pas {
	protected double trun = 0;
	
	public PasTip2() {
		this.tip2 = true;
	}
	
	public boolean slip(double trun) {
		// epsilon = stopa rasta vjerovatnoće po sekundi
		double epsilon = 0.05;
		double p = Math.min(1.0, epsilon*trun);
		return Main.rand.nextDouble() < p;
	}
	
	@Override
	public double brzina(double t, double dt, PrintWriter out) {
		if(trun == 0.0)
			trun=dt;
		
		if(slip(trun)) {
			trun = 0;
			String msg = String.format(">> Pas se okliznuo u t = %.2f s%n", t);
			System.out.printf(msg);
			out.print(msg);
			return 0;
		} else {
			trun += dt;
		}
		
		if(trun>=0.0 && trun<4.0)
			return 3*trun;
		else
			return 12;
	}
}
