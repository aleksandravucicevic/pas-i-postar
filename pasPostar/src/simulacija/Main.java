package simulacija;

import java.io.*;
import java.util.*;

public class Main {
	public static Random rand = new Random();
	public static final double maxDist = 100;
	
	public static void simuliraj(Pas pas, Postar postar, String opis, String fileName) {
		try(PrintWriter out = new PrintWriter(new FileWriter(fileName))){
			double t = 0.0;
			double dt = 0.1;
			
			while(true) {
				double pX = postar.pozicija(t, dt);
				pas.pomjeri(t, pX, dt, out);
				
				String msg1 = String.format(Locale.US, "t=%.2f -> Pas: (%.2f, %.2f); Postar: (%.2f, 0.0)\n", t, pas.getX(), pas.getY(), pX);
				System.out.printf(msg1);
				out.printf(msg1);
				
				if(pas.udaljenost(pX) == 0.0) {
					String msg2 = String.format(Locale.US, "%s: Pas ugrizao postara u t = %.2f s, pri cemu je postar na poziciji (%.2f, 0)\n", opis, t, pX);
					System.out.printf(msg2);
					out.printf(msg2);
					return;
				}
				
				if(pas.udaljenost(pX) > maxDist) {
					String msg3 = String.format(Locale.US, "%s : Postar je pobjegao predaleko (udaljenost: %.2f) u t = %.2f s.\n", opis, pas.udaljenost(pX), t);
					System.out.printf(msg3);
					out.printf(msg3);
					return;
				}
				
				t += dt;
			}
		} catch(Exception e) {
			System.out.println("Neuspjeli pokušaj upisa rezultata u CSV fajl...");
			return;
		}
	}
	
	public static void main(String args[]) {
		simuliraj(new PasTip1(), new PostarA(), "Pas tip1 i postar A", "src/output/pas1_postarA.csv");
		simuliraj(new PasTip1(), new PostarB(), "Pas tip1 i postar B", "src/output/pas1_postarB.csv");
		simuliraj(new PasTip2(), new PostarA(), "Pas tip2 i postar A", "src/output/pas2_postarA.csv");
		simuliraj(new PasTip2(), new PostarB(), "Pas tip2 i postar B", "src/output/pas2_postarB.csv");
	}
}
