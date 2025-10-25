package simulacija;

import java.io.*;

public class PasTip1 extends Pas {
	@Override
	public double brzina(double t, double dt, PrintWriter out) {
		if(t<5.0)
			return 2*t;
		return 10;
	}
}
