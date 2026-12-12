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
public class Debug04JythonObjectToJavaFactoryZZZ_Main01 {

    public static void main(String[] args) {
    	JythonObjectToJavaFactoryZZZ factory = null;
    	
        try {
        	//Konstruktor am Buchoriginal anlehnen. Erst einmal.
        	//Funktioniert aber nur, wenn die Python-Datei im gleichen Projekt liegt.
        	//C:\1fgl\repo\EclipseOxygen\Project_Kernel02_JAZxJython_Python2\JAZxJython_Python2\script\helloJava_I_am_a_python_class.py
        	//Pfad in JAZxJython_Python2: "script/helloJava_I_am_a_python_class.py"
    		//Klassenname:                "HelloPython",        	
        	String sDirectoryPyzPathRelativ = "jyzVERSTECKT";
        	String sModuleName=sDirectoryPyzPathRelativ;
        	String sClassName = "HelloSrcWithInterfaceJAZ";
        	factory = new JythonObjectToJavaFactoryZZZ(IDummyForJythonZZZ.class, sModuleName,sClassName);
        	        	
        	
        	String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		   	    
		    //Factory verwenden, die ein Interface implementierendes Objekt zurückgibt.
		    IDummyForJythonZZZ objDummyForJython = (IDummyForJythonZZZ) factory.createObject();
		    objDummyForJython.setFirstname("Ich bin ein");
		    objDummyForJython.setSurname("Jythoncoder im lokalen Projekt");
		    
		    String sResult = objDummyForJython.computeNameTotal();
		    System.out.println("sResult='" + sResult + "'");
		   
		  //############################################
		  /* In früheren Beispielen gab es immer ein Python Objekt. Entweder so... oder so.
		    //Definiere zuerst ein Python Objekt, hier mit Argument		    
//        	PyObject objPython =
//                    factory.create(
//                        sFilePathTotal,
//                        sClassName,
//                        "Firak01"
//                    );
		    
		    //Definiere zuerst ein Python Objekt, ohne Argumente		    
//		    PyObject objPython =
//                  factory.create(
//                      sFilePathTotal,
//                      sClassName
//                  );
		    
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
