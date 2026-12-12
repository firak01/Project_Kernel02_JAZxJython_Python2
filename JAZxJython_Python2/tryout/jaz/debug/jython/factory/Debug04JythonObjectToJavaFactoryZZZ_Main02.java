package jaz.debug.jython.factory;

import org.python.core.PyList;
import org.python.core.PyObject;
import org.python.core.PyString;

import alternative.jython.test.IDummyForJythonZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import jaz.use.jython.factory.JythonObjectFactoryZZZ;
import jaz.use.jython.factory.JythonObjectToJavaFactoryZZZ;

/**
 * 
 * So ist der Aufruf im Buch:
 package org.jython.book03;


import org.jython.book03.util.JythonObjectFactory;
import org.jython.book03.interfaces.BuildingType;

public class Main {

    private static void print(BuildingType building) {
        System.out.println("Building Info: " +
                building.getBuildingId() + " " +
                building.getBuildingName() + " " +
                building.getBuildingAddress());

    }

    public static void main(String[] args) {
        JythonObjectFactory factory = new JythonObjectFactory(BuildingType.class, "building", "Building");
       
        BuildingType building = (BuildingType) factory.createObject();

        building.setBuildingName("BUIDING-A");
        building.setBuildingAddress("100 MAIN ST.");
        building.setBuildingId(1);

        System.out.println(building.getBuildingId() + " " + building.getBuildingName() + " " +
                building.getBuildingAddress());
    }
}
 * 
 * @author Fritz Lindhauer
 *
 */
public class Debug04JythonObjectToJavaFactoryZZZ_Main02 {

    public static void main(String[] args) {
    	JythonObjectToJavaFactoryZZZ factory = null;
    	
        try {
        	/*Bisher wurde nur eine Python Klasse aus dem gleichen Projekt aufgerufen        	
	        	//String sDirectoryPyzPathRelativ = "jyzVERSTECKT";
	        	  
	
	        	Jetzt ist das Ziel: Aus einem anderen Kernel-Projekt eine Python Klasse aufzurufen.
	        	Und das soll auf jeder Maschine funktionieren, egal wie dort der Pfad des Repositories lautet.
	        	z.B. aus einem echten Jython-Projekt den Dummy, der mal hier, mal dort liegt:
	        	C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\DummyTryoutObjectJYZ.py
	        	C:\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\DummyTryoutObjectJYZ.py
	        	
	        	Die Idee ist analog zum JavaClassLoader in Python
	      	  	einen PythonClassLoader in Java zu haben
	      	  	C:\1fgl\repo\EclipseOxygen_V02\Tryout_Jython_Python2\tryout\JYZKernelEngineUserJAZ\tryout03_String02JYZ.py
	      	  
	      	  	oJythonKernel = JythonKernelJYZ()
				oJythonKernel.addProject('JAZKernelEngine', 'Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine')
				oJythonKernel.loadProjectPaths()
				  
				Also: Name des Projekts, Projektpfad
        	 */
        	
        	
        	//Merke: Durch IProjektZZZ wurde beim JavaClassloader es einfach gemacht Scripte in anderen Projekten zu identifizieren.
        	//Diese Lösung noch verbessern: 
        	//		Es noch einfacher machen, indem es eine ProjectPythonFactoryZZZ gibt,                  	
        	//      bei der im Konstruktor die Angaben für ein Projekt mitgegeben werden.
        	//
        	//Merke: Es gibt noch die JythonObjectToJavaFactoryZZZ, bei der es aber um Jython-Klassen Objekte geht, die ein Java Interface implementieren.
        	//       Diese wird dann auf das gleiche Pythonscript in einem Folgebeispiel angewendet.
        	//       Dabei wird dann das Java-Objekt mit dem Interface definiert.
          	      	        
		    IProjectZZZ objProject = new ProjectZZZ("Project_JYZKernelEngine", "JYZKernelEngine");

//		    String sFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceFileRouteTotal(objProject, sDirectoryPyzPathRelativ, sFileName, SOURCEFOLDERTYPEZZZ.src);
//		    System.out.println("sFilePathTotal='" + sFilePathTotal + "'");
//			
//		    //Dieser Weg baut in einer Richtung den Pfad auf
//		    String sFilePathTotal2 = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProject, sDirectoryPyzPathRelativ, sFileName, SOURCEFOLDERTYPEZZZ.src);
//		    System.out.println("sFilePathTotal2='" + sFilePathTotal2 + "'");
		    
        	
        	//Jetzt nutzen wir aber ein Modul in einem anderen Projekt
        	String sDirectoryPyzPathRelativ = "jyz";
        	String sModuleName=sDirectoryPyzPathRelativ;
        	String sClassName = "HelloSrcWithInterfaceJAZ";
        	factory = new JythonObjectToJavaFactoryZZZ(IDummyForJythonZZZ.class, objProject, sModuleName,sClassName);
        	        	
        	//Bisher wurde nur eine Python Klasse aus dem gleichen Projekt aufgerufen
        	//C:\1fgl\repo\EclipseOxygen\Project_Kernel02_JAZxJython_Python2\JAZxJython_Python2\script\helloJava_I_am_a_python_class.py
        	//Pfad in JAZxJython_Python2: "script/helloJava_I_am_a_python_class.py"
    		//Klassenname:                "HelloPython",
        	
        	
        	
        	String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //Factory verwenden, die ein Interface implementierendes Objekt zurückgibt.
		    IDummyForJythonZZZ objDummyForJython = (IDummyForJythonZZZ) factory.createObject();
		    objDummyForJython.setFirstname("Ich bin ein");
		    objDummyForJython.setSurname("Jythoncoder in einem anderen Projekt");
		    
		    String sResult = objDummyForJython.computeNameTotal();
		    System.out.println("sResult='" + sResult + "'");
		    
			  //############################################
			  /* In früheren Beispielen gab es immer ein Python Objekt. Entweder so... oder so.
			    //Definiere zuerst ein Python Objekt, hier mit Argument		    
//	        	PyObject objPython =
//	                    factory.create(
//	                        sFilePathTotal,
//	                        sClassName,
//	                        "Firak01"
//	                    );
			    
			    //Definiere zuerst ein Python Objekt, ohne Argumente		    
//			    PyObject objPython =
//	                  factory.create(
//	                      sFilePathTotal,
//	                      sClassName
//	                  );
			    
			   * Merke anders als in den früheren Beispielen gilt:
			   * Da wir jetzt kein Python Objekt haben können wir den Inspector nicht darauf ansetzten
			   */
           	
        } catch (ExceptionZZZ ez) {
			ez.printStackTrace();
        } catch (Exception e) {
        	e.printStackTrace();    
		} finally {
			if(factory!=null) factory.close();
        }
    }
}
