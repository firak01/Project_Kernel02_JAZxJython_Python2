package jaz.debug.jython.factory;

import org.python.core.PyList;
import org.python.core.PyObject;
import org.python.core.PyString;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectZZZ.SOURCEFOLDERTYPEZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import jaz.use.jython.factory.JythonObjectFactoryZZZ;

public class DebugJythonObjectFactory_Main02ZZ {

    public static void main(String[] args) {
    	
    	JythonObjectFactoryZZZ factory = new JythonObjectFactoryZZZ();

        try {
        	//TODOGOON20261127;//Das Ziel soll es sein aus einem Kernel-Projekt eine Python Klasse aufzurufen
        	//als Dummy:    C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\DummyTryoutObjectJYZ.py
        	
        	String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProjectPyz = new ProjectZZZ("Project_PYZKernelEngine", "PYZKernelEngine");
		    
		    
		    String sDirectoryPathRelativ = "pyz";
		    //String sFileName = "HelloTryoutPYZ.py";
		    String sFileName = "HelloTryout_ClassWithConstructorPYZ.py";
		    String sFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProjectPyz, sDirectoryPathRelativ, sFileName, SOURCEFOLDERTYPEZZZ.tryout);
		    System.out.println("sFilePathTotal='" + sFilePathTotal + "'");
		  
		    //String sClassName = "HelloTryoutPYZ";
		    String sClassName = "HelloTryout_ClassWithConstructorPYZ";
		    
//		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);		    
//		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
//		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "bat\\hello.bat";
		   
        	
        	
        	/*Die Idee ist analog zum JavaClassLoader in Python
        	  einen PythonClassLoader in Java zu haben
        	  C:\1fgl\repo\EclipseOxygen_V02\Tryout_Jython_Python2\tryout\JYZKernelEngineUserJAZ\tryout03_String02JYZ.py
        	  
        	  oJythonKernel = JythonKernelJYZ()
			  oJythonKernel.addProject('JAZKernelEngine', 'Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine')
			  oJythonKernel.loadProjectPaths()
			  
			  Also: Name des Projekts, Projektpfad
        	 */
        	//TODOGOON20261127; //Vereinfache beim JavaClassloader in Jython die Argumente. Also keine Redundanz in den Angaben.
        	
        	//"script/helloJava_I_am_a_python_class.py"
		    //                        "HelloPython",
		    
        	//Definiere zuerst ein Python Objekt
		    //sValue = "\\..\\..\\.." + FileEasyZZZ.sDIRECTORY_SEPARATOR + sValue;
        	PyObject objPython =
                    factory.create(
                        sFilePathTotal,
                        sClassName,
                        "Firak01"
                    );
        	
        	//Hole dann den PythonObjectInspector, der aus Python heraus Infos zu einer Python-Klasse geben kann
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
