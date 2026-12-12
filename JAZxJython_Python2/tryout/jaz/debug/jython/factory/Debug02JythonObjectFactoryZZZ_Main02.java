package jaz.debug.jython.factory;

import org.python.core.PyList;
import org.python.core.PyObject;
import org.python.core.PyString;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import jaz.use.jython.factory.JythonObjectFactoryZZZ;

public class Debug02JythonObjectFactoryZZZ_Main02 {

    public static void main(String[] args) {
    	
    	JythonObjectFactoryZZZ factory = null;

        try {
        	factory = new JythonObjectFactoryZZZ();
        	
        	//Bisher wurde nur eine Python Klasse aus dem gleichen Projekt aufgerufen
        	//C:\1fgl\repo\EclipseOxygen\Project_Kernel02_JAZxJython_Python2\JAZxJython_Python2\script\helloJava_I_am_a_python_class.py
        	//Pfad in JAZxJython_Python2: "script/helloJava_I_am_a_python_class.py"
    		//Klassenname:                "HelloPython",
        	
        	//Jetzt ist das Ziel: Aus einem anderen Kernel-Projekt eine Python Klasse aufzurufen.
        	//Und das soll auf jeder Maschine funktionieren, egal wie dort der Pfad des Repositories lautet.
        	//z.B. aus einem echten Jython-Projekt den Dummy, der mal hier, mal dort liegt:
        	//C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\DummyTryoutObjectJYZ.py
        	//C:\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\DummyTryoutObjectJYZ.py
        	
        	/*Die Idee ist analog zum JavaClassLoader in Python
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
          	
		           	
        	String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProjectPyz = new ProjectZZZ("Project_PYZKernelEngine", "PYZKernelEngine");
		    
//		    //String sFileName = "HelloTryoutPYZ.py";
		    String sFileName = "HelloTryout_ClassWithConstructorPYZ.py";
		    String sDirectoryPyzPathRelativ = "pyz";
		    
		    String sFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceFileRouteTotal(objProjectPyz, sDirectoryPyzPathRelativ, sFileName, SOURCEFOLDERTYPEZZZ.tryout);
		    System.out.println("sFilePathTotal='" + sFilePathTotal + "'");
			
		    //Dieser Weg baut in einer Richtung den Pfad auf
		    String sFilePathTotal2 = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProjectPyz, sDirectoryPyzPathRelativ, sFileName, SOURCEFOLDERTYPEZZZ.tryout);
		    System.out.println("sFilePathTotal2='" + sFilePathTotal2 + "'");
			  
		    //String sClassName = "HelloTryoutPYZ";
		    String sClassName = "HelloTryout_ClassWithConstructorPYZ";
		   
        	//Definiere zuerst ein Python Objekt		    
        	PyObject objPython =
                    factory.create(
                        sFilePathTotal,
                        sClassName,
                        "Firak01"
                    );
        	
        	//Hole dann den PythonObjectInspector, der aus Python heraus Infos zu einer Python-Klasse geben kann
        	//s. IWorkpaceProjectJyzKernelEngineZZZ
		    IProjectZZZ objProjectJyz = new ProjectZZZ("Project_JYZKernelEngine", "JYZKernelEngine");

        	
        	//C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\reflection\PythonObjectInspectorJYZ.py
        	//C:\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\reflection\PythonObjectInspectorJYZ.py        	
        	String sInspectorDirectoryPathRelativ = "jyz\\basic\\zBasic\\reflection";
        	String sInspectorFileName = "PythonObjectInspectorJYZ.py";
  		    String sInspectorFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProjectJyz, sInspectorDirectoryPathRelativ, sInspectorFileName, SOURCEFOLDERTYPEZZZ.src);
  		    System.out.println("sInspectorFilePathTotal='" + sInspectorFilePathTotal + "'");
  		  
  		    String sInspectorClass = "PythonObjectInspectorJYZ";
        	PyObject objPythonInspector =
                    factory.create(
                        sInspectorFilePathTotal,
                        sInspectorClass,
                        objPython
                    );

            // Python-Methode aufrufen
            PyObject objPythonMethodNames = objPythonInspector.invoke("getMethodNames");
            PyList objPyList = (PyList) objPythonMethodNames;
            for(Object sMethod : objPyList) {
            	System.out.println(sMethod);
            }
            
            // Informationen zu einer bestimmten Methode
            PyObject pyMethodInfo =
            		objPythonInspector.invoke("getMethodInfo", 
                                   new PyObject[] {
                                       new PyString("compute") //"getName"
                                   });
            
            
            //+++++++++++++++++++++++++++++++++++++++++++++++
            // Python-Rückgabewert übernehmen
            PyObject objResult =
                objPython.invoke("getName");

            String sName = objResult.toString();

            System.out.println(
                "Name aus Python: '" + sName + "';"
            );

        } catch (ExceptionZZZ e) {
			e.printStackTrace();
		} finally {
            factory.close();
        }
    }
}
