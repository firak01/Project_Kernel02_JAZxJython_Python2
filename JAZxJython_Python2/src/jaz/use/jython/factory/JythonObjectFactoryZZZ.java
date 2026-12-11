package jaz.use.jython.factory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.python.core.Py;
import org.python.core.PyObject;
import org.python.util.PythonInterpreter;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;

/**
 * Factory zum Erzeugen von Python-Objekten aus Java.
 *
 * Rückgabewert:
 *     PyObject
 *
 * Unterstützt Python-Klassen ohne Java-Interface.
 *
 * Java 1.7 kompatibel.
 */
public class JythonObjectFactoryZZZ {

    private final Map<String, PythonInterpreter> hmInterpreter
        = new HashMap<String, PythonInterpreter>();

    
    /** Diese Klasse verwendet den Interpreter, um PyObject Objekte zu erstellen und Code auszuführen. 
         PythonInterpreter interpreter = new PythonInterpreter();
         interpreter.exec("from Building import Building");
         
         Das ist anders als die JythonObjectToJavaFactoryZZZ, 
         die viele internen Jython Methoden nutzt, aber Objekte zurückliefert, 
         von Python Klassen, die ein Java Interface implementieren.
     * 
     */
    public JythonObjectFactoryZZZ() throws ExceptionZZZ {  
    	super();
    }

    
    
    //########################
    
    /**
     * Erzeugt ein Python-Objekt.
     *
     * @param sScriptPath   Pfad zum Python-Script
     * @param sClassName    Name der Python-Klasse
     * @param args          Konstruktorargumente
     * @return PyObject
     */
    public PyObject create(
            String sScriptPath,
            String sClassName,
            Object... args) {
    	PyObject pythonObject = null;
    	main:{

	        if (sScriptPath == null || sClassName == null) {
	            throw new IllegalArgumentException(
	                "ScriptPath und ClassName dürfen nicht null sein."
	            );
	        }
	
	        PythonInterpreter python = null;
	        String sScriptPathCanonical = null;

	        try {	        	
	        	Path pathScript = Paths.get(sScriptPath);
	        	Path p2 = pathScript.toAbsolutePath();
	        	System.out.println(p2.toString());
	        	
	        	File fileScript = new File(p2.toString());
	            System.out.println("Absoluter Pfad= " + fileScript.getAbsolutePath());
	
	            if (!fileScript.exists()) {
	                throw new IllegalArgumentException(
	                    "Python-Script nicht gefunden: "
	                    + sScriptPath
	                );
	            }
	
	            sScriptPathCanonical =
	                fileScript.getCanonicalPath();
	
	            // Interpreter für dieses Script holen
	            python = getInterpreter(
	                sScriptPathCanonical
	            );
	
	            // Python-Klasse aus dem Namespace holen
	            PyObject pythonClass =
	                python.get(sClassName);
	
	            if (pythonClass == null) {
	                throw new IllegalArgumentException(
	                    "Python-Klasse nicht gefunden: "
	                    + sClassName
	                );
	            }
	
	            // Java-Argumente in PyObject-Argumente umwandeln
	            PyObject[] pyArgs = new PyObject[args.length];
	
	            for (int i = 0; i < args.length; i++) {
	                pyArgs[i] = Py.java2py(args[i]);
	            }
	
	            // Python-Objekt erzeugen
	            pythonObject =
	                pythonClass.__call__(pyArgs);
	
	            
	
	        } catch (IOException e) {
	            throw new RuntimeException(
	                "Fehler beim Zugriff auf Python-Script.",
	                e
	            );
//	         }catch (ExceptionZZZ e) {
//	        		// TODO Auto-generated catch block
//	        		e.printStackTrace();
	        }
    	}//end main:
        return pythonObject;
    }

    /**
     * Liefert einen Interpreter für das Script.
     * Das Script wird nur beim ersten Zugriff geladen.
     */
    private PythonInterpreter getInterpreter(
            String sScriptPathCanonical) {

        PythonInterpreter python =
            hmInterpreter.get(sScriptPathCanonical);

        if (python == null) {
            python = new PythonInterpreter();

            python.execfile(
                sScriptPathCanonical
            );

            hmInterpreter.put(
                sScriptPathCanonical,
                python
            );
        }

        return python;
    }

    /**
     * Schließt alle verwalteten Interpreter.
     */
    public void close() {

        for (PythonInterpreter python
                : hmInterpreter.values()) {

            python.close();
        }

        hmInterpreter.clear();
    }
}
