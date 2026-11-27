package fr.inrae.act.bagap.chloe.script;

import fr.inrae.act.bagap.chloe.window.WindowDistanceType;
import fr.inrae.act.bagap.chloe.window.WindowShapeType;
import fr.inrae.act.bagap.chloe.window.analysis.LandscapeMetricAnalysis;
import fr.inrae.act.bagap.chloe.window.analysis.LandscapeMetricAnalysisBuilder;

public class ScriptFlorence {

	public static void main(String[] args) {
		
		//scriptSliding();
		scriptSliding2();
	}
	
	private static void scriptSliding2(){
		
		String path = "C:/Data/temp/matutini/";
		
		LandscapeMetricAnalysisBuilder builder = new LandscapeMetricAnalysisBuilder();
		builder.setWindowShapeType(WindowShapeType.FUNCTIONAL);
		builder.setWindowDistanceType(WindowDistanceType.WEIGHTED);
		builder.addRasterFile(path+"data/dalle_lishaie_1_l93.tif");
		builder.setRasterFile2(path+"data/dalle_res_1_l93.tif");
		builder.addMetric("NV_1");
		builder.addWindowSize(21);
		builder.addGeoTiffOutput("NV_1", path+"test/func_weighted_nv1.tif");
		LandscapeMetricAnalysis analysis = builder.build();
		analysis.allRun();
	}

	private static void scriptSliding(){
		
		long begin = System.currentTimeMillis();
		
		String path = "D:/data/sig/data_ZA/PF_OS_L93/raster_5m/";
		
		LandscapeMetricAnalysisBuilder builder = new LandscapeMetricAnalysisBuilder();
		//builder.setWindowDistanceType(WindowDistanceType.FAST_GAUSSIAN);
		builder.setWindowShapeType(WindowShapeType.FUNCTIONAL);
		builder.addRasterFile(path+"os_za_2016.tif");
		builder.setRasterFile2(path+"friction.tif");
		builder.addMetric("SHDI");
		builder.addWindowSize(21);
		//builder.setUnfilters(new int[]{3});
		builder.setFilters(new int[]{3});
		builder.addGeoTiffOutput("SHDI", path+"test/SHDI_F3.tif");
		LandscapeMetricAnalysis analysis = builder.build();
		analysis.allRun();
		
		long end = System.currentTimeMillis();
		System.out.println("time computing : "+(end - begin));
		
	}
}
