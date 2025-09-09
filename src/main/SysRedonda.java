package main;

import java.util.ArrayList;
import java.util.List;

public class SysRedonda {

	 List<Torneo> torneos = new ArrayList<>();

	 public SysRedonda(List<Torneo> torneos) {
		super();
		this.torneos = torneos;
	 }

	 public List<Torneo> getTorneos() {
		 return torneos;
	 }

	 public void setTorneos(List<Torneo> torneos) {
		 this.torneos = torneos;
	 }

	 @Override
	 public String toString() {
		return "SysRedonda []";
	 }
	 
	 
}
