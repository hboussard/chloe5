package fr.inrae.act.bagap.chloe.script;

import fr.inrae.act.bagap.apiland.raster.Coverage;
import fr.inrae.act.bagap.apiland.raster.CoverageManager;
import fr.inrae.act.bagap.apiland.raster.EnteteRaster;
import fr.inrae.act.bagap.chloe.analysis.ChloeAnalysisType;
import fr.inrae.act.bagap.chloe.window.WindowDistanceType;
import fr.inrae.act.bagap.chloe.window.WindowShapeType;
import fr.inrae.act.bagap.chloe.window.analysis.LandscapeMetricAnalysis;
import fr.inrae.act.bagap.chloe.window.analysis.LandscapeMetricAnalysisBuilder;

public final class ScriptTestFonctional {

	
	public static void main(String[] args) {
		
		//calculatePropPrairie();
		//generatePermeability();
		//getDeriveGrainBocager();
		calculateFuncPropPrairie();
		
	}
	
	private static void getDeriveGrainBocager() {
		
		Coverage covGB = CoverageManager.getCoverage("C:/Data/temp/LMBCF/data/func/grain_bocager.tif");
		float[] dataGB = covGB.getData();
		EnteteRaster entete = covGB.getEntete();
		covGB.dispose();
		
		float[] dataGBInversePlus1 = new float[dataGB.length];
		for(int i=0; i<dataGB.length; i++) {
			
			dataGBInversePlus1[i] = 9 *(1 - dataGB[i]) + 1;
		}
		
		CoverageManager.write("C:/Data/temp/LMBCF/data/func/grain_bocager_inverse_plus1_max10.tif", dataGBInversePlus1, entete);	
	}
	
	private static void getGrainBocager() {
		
		Coverage covArea = CoverageManager.getCoverage("C:/Data/temp/LMBCF/data/occsol.tif");
		EnteteRaster entete = covArea.getEntete();
		covArea.dispose();
		
		Coverage covGB = CoverageManager.getCoverage("D:/data/grain_bocager/tuile/2021-2023/grain_bocager_5m/");
		float[] dataGB = covGB.getData(EnteteRaster.getROI(covGB.getEntete(), entete.getEnvelope()));
		covGB.dispose();
		
		CoverageManager.write("C:/Data/temp/LMBCF/data/func/grain_bocager.tif", dataGB, entete);	
	}
	
	private static void calculateFuncPropPrairie() {
		
		String path = "C:/Data/temp/LMBCF/data/";
		
		LandscapeMetricAnalysisBuilder builder = new LandscapeMetricAnalysisBuilder();
		builder.setAnalysisType(ChloeAnalysisType.SLIDING);
		builder.setWindowShapeType(WindowShapeType.FUNCTIONAL);
		builder.setWindowDistanceType(WindowDistanceType.WEIGHTED);
		builder.setRasterFile(path+"occsol.tif");
		builder.setRasterFile2(path+"func/grain_bocager_inverse_plus1_max10.tif");
		builder.setDMax(125);
		builder.setWindowSizes(new int[]{201});
		builder.addMetric("NVm_18&19");
		builder.addGeoTiffOutput("NVm_18&19", path+"func/prairie_func_grain_bocager_inverse_plus1_max10_weighted.tif");
		LandscapeMetricAnalysis analysis = builder.build();
		
		analysis.allRun();
		
	}

	
	private static void calculatePropPrairie() {
		
		String path = "C:/Data/temp/LMBCF/data/";
		
		LandscapeMetricAnalysisBuilder builder = new LandscapeMetricAnalysisBuilder();
		builder.setAnalysisType(ChloeAnalysisType.SLIDING);
		//builder.setWindowDistanceType(WindowDistanceType.FAST_GAUSSIAN);
		builder.setWindowDistanceType(WindowDistanceType.WEIGHTED);
		builder.addRasterFile(path+"occsol.tif");
		builder.setWindowSizes(new int[]{51});
		builder.addMetric("NVm_18&19");
		builder.addGeoTiffOutput("NVm_18&19", path+"func/prairie_weighted.tif");
		LandscapeMetricAnalysis analysis = builder.build();
		
		analysis.allRun();
		
	}

	private static void generatePermeability() {
		
		String path = "C:/Data/temp/LMBCF/data/";
		
		Coverage cov = CoverageManager.getCoverage(path+"occsol.tif");
		float[] data = cov.getData();
		EnteteRaster entete = cov.getEntete();
		cov.dispose();
		
		float[] outData = new float[entete.width()*entete.height()];
		
		for(int i=0; i<outData.length; i++) {
			
			float v = data[i];
			
			if(v == 10 || v == 12 || v == 13 || v == 26) {
				
				//outData[i] = 0.1f;
				outData[i] = 0.5f;
				
			}else {
				
				outData[i] = 1;
			}
		}
		
		CoverageManager.write(path+"func/perm_double.tif", outData, entete);
	}
	
}
