package fr.inrae.act.bagap.chloe.concept.grainbocager.script;

import org.locationtech.jts.geom.Envelope;

import fr.inrae.act.bagap.apiland.analysis.tab.Pixel2PixelTabCalculation;
import fr.inrae.act.bagap.apiland.raster.Coverage;
import fr.inrae.act.bagap.apiland.raster.CoverageManager;
import fr.inrae.act.bagap.apiland.raster.EnteteRaster;

public class ScriptCayron {

	public static void main(String[] args) {
		
		
		getHauteurBoisement2();
	}
	
	// 12, 15, 48
	private static void getHauteurBoisement2() {
		
		Envelope env = new Envelope(660000, 735000, 6360000, 6430000);
		System.out.println("enveloppe "+env);
		
		System.out.println("lecture 12");
		Coverage cov12 = CoverageManager.getCoverage("E:/grain_bocager/data/12/2022/12_2022_hauteur_boisement.tif");
		float[] data12 = cov12.getData(EnteteRaster.getROI(cov12.getEntete(), env));
		EnteteRaster entete = EnteteRaster.getEntete(cov12.getEntete(), env);
		cov12.dispose();
		
		System.out.println("lecture 15");
		Coverage cov15 = CoverageManager.getCoverage("E:/grain_bocager/data/15/2022/15_2022_hauteur_boisement.tif");
		float[] data15 = cov15.getData(EnteteRaster.getROI(cov15.getEntete(), env));
		cov15.dispose();
		
		System.out.println("lecture 48");
		Coverage cov48 = CoverageManager.getCoverage("E:/grain_bocager/data/48/2021/48_2021_hauteur_boisement.tif");
		float[] data48 = cov48.getData(EnteteRaster.getROI(cov48.getEntete(), env));
		cov48.dispose();
		
		float[] data = new float[entete.width()*entete.height()];
		
		System.out.println("construction");
		Pixel2PixelTabCalculation cal = new Pixel2PixelTabCalculation(data, data12, data15, data48){

			@Override
			protected float doTreat(float[] v) {
				
				float hauteur = 0;
				
				float v12 = v[0];
				float v15 = v[1];
				float v48 = v[2];
				
				if(v12 != -1) {
				
					hauteur = v12;
					
					if(v15 != -1) {
						
						return Math.max(hauteur, v15);
						
					}else {
						
						if(v48 != -1) {
							
							return Math.max(hauteur, v48);
						}
					}
				}else {
					
					if(v15 != -1) {
						
						hauteur = v15;
						
						if(v48 != -1) {
							
							return Math.max(hauteur, v48);
						}
					}else {
					
						if(v48 != -1) {
							
							hauteur = v48;
						}
					}
				}
				
				return hauteur;
			}
		};
		cal.run();
		
		System.out.println("export");
		CoverageManager.write("C:/Data/temp/Cayron/cayron_hauteur_boisement.tif", data, entete);
		
	}
	
	private static void getHauteurBoisement() {
		
		
		Envelope env = new Envelope(660000, 735000, 6360000, 6430000);
		System.out.println("enveloppe "+env);
		Coverage covGB = CoverageManager.getCoverage("D:/data/grain_bocager/tuile/2021-2023/hauteur_boisement/");
		System.out.println("creation de l'entete" );
		EnteteRaster entete = EnteteRaster.getEntete(covGB.getEntete(), env);
		System.out.println("entete "+entete);
		float[] dataGB = covGB.getData(EnteteRaster.getROI(covGB.getEntete(), env));
		covGB.dispose();
		System.out.println("export de la carto");
		CoverageManager.write("C:/Data/temp/Cayron/cayron_hauteur_boisement.tif", dataGB, entete);	
	}

}
