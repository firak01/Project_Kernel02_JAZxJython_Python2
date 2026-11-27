package jaz.debug.jython.factory;

import org.python.core.PyList;
import org.python.core.PyObject;
import org.python.core.PyString;

import jaz.use.jython.factory.JythonObjectFactoryZZZ;

public class DebugJythonObjectFactory_Main02ZZ {

    public static void main(String[] args) {
    	
    	JythonObjectFactoryZZZ factory = new JythonObjectFactoryZZZ();

        try {
        	TODOGOON20261127;//Das Ziel soll es sein aus einem Kernel-Projekt eine Python Klasse aufzurufen
        	//als Dummy:    C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\DummyTryoutObjectJYZ.py
        	
        	/*Die Idee ist analog zum JavaClassLoader in Python
        	  einen PythonClassLoader in Java zu haben
        	  C:\1fgl\repo\EclipseOxygen_V02\Tryout_Jython_Python2\tryout\JYZKernelEngineUserJAZ\tryout03_String02JYZ.py
        	  
        	  oJythonKernel = JythonKernelJYZ()
			  oJythonKernel.addProject('JAZKernelEngine', 'Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine')
			  oJythonKernel.loadProjectPaths()
			  
			  Also: Name des Projekts, Projektpfad
        	 */
        	TODOGOON20261127; //Vereinfache beim JavaClassloader in Jython die Argumente. Also keine Redundanz in den Angaben.
        	
        	
        	//Definiere zuerst ein Python Objekt
        	PyObject objPython =
                    factory.create(
                        "script/helloJava_I_am_a_python_class.py",
                        "HelloPython",
                        "Firak01"
                    );
        	
        	//Hole dann den PythonObjectInspector, der aus Python heraus Infos zu einer Python-Klasse geben kann
        	//C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\reflection\PythonObjectInspectorJYZ.py
        	PyObject objPythonInspector =
                    factory.create(
                        "C:\\1fgl\\repo\\EclipseOxygen_V02\\Project_JYZKernelEngine\\JYZKernelEngine\\src\\jyz\\basic\\zBasic\\reflection\\PythonObjectInspectorJYZ.py",
                        "PythonObjectInspectorJYZ",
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
                                       new PyString("getName")
                                   });
            
            
            //+++++++++++++++++++++++++++++++++++++++++++++++
            // Python-Rückgabewert übernehmen
            PyObject objResult =
                objPython.invoke("getName");

            String sName = objResult.toString();

            System.out.println(
                "Name aus Python: " + sName
            );

        } finally {
            factory.close();
        }
    }
}
