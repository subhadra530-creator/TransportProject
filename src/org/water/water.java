package org.water;

import org.transport.transport;
import org.road.road;
import org.air.air;

public class water {
	
	public void boat() {
		System.out.println("boat");
	}
	public void ship() {
		System.out.println("shiop");
	}
	public static void main(String[] args) {
		
		transport t=new transport();
		t.transportform();
		
		road r=new road();
		r.bike();
		r.cycle();
		r.bus();
		r.car();
		
		air a=new air();
		a.aeroplane();
		a.helicapter();
		
		water w=new water();
		w.boat();
		w.ship();
				
				
	}

}

