package jaz.use.jython.factory;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.python.core.PyObject;
import org.python.core.PyString;
import org.python.util.PythonInterpreter;

import org.python.core.Py;

import org.python.core.PyObject;
import org.python.core.PySystemState;

/** 
Code aus dem Buch "The Definitive Guide To Jython"
Kapitel 10 building Factory

Dieses Beispiel wird im Buch bezeichnet als "Loosely Coupled Object Factory"

Hierin wird aber eine .toJava verwendet.
Demnach ist ein Java Interface zwingend notwendig!!!
Die Jython-Klassen Objekte müssen dann dieses Java Interface implementieren. 
(siehe im Projekt Tryout_Jython_Java8:
 \bookDefinitiveGuideToJython_c10c\org\jython\book03\interfaces\BuildingType.java
 
 und die Jython - Klasse:
 \bookDefinitiveGuideToJython_c10c\building03\Building03.py
 
 Darin wird dann folgendes gemacht, um von dem JavaInterface zu erben.
 
 	from org.jython.book03.interfaces import BuildingType
	class Building(BuildingType):
	
 )

Solch ein Java Interface kann in Eclipse nur in einem Java - Projekt liegen.
               Das Projekt kann dann hier einfach als Java Projekt eingebunden werden.

 * @author Fritz Lindhauer
 *
 */
public class JythonObjectToJavaFactoryZZZ {

	private PySystemState objSystemState;
	 
    private Class interfaceType=null;
    private PyObject klass=null;

    /** Diese Klasse verwendet viele Python interne Methoden.
     *  Je mehr _ im Namen sind, desto (eigentlich) privater soll die Methode sein.
     *  z.B. state.getBuiltins().__getitem(....)
     *  
     *  Die Verwendung des Interpreters, der in der normalen JythonObjectFactoryZZZ genutzt wird, entfällt: 
         PythonInterpreter interpreter = new PythonInterpreter();
         interpreter.exec("from Building import Building");
     * 
     */
    public JythonObjectToJavaFactoryZZZ() {    	
    }
    
    // likely want to reuse PySystemState in some clever fashion since expensive to setup...
    public JythonObjectToJavaFactoryZZZ(PySystemState state, Class interfaceType, String moduleName, String className) {
    	this.objSystemState = state;
    	
    	/*
    	In Jython können Sie den aktuellen __pyclasspath__ direkt über die Instanz von org.python.core.PySystemState ausgeben lassen.
Hier ist der Standardweg, um in einem Jython-Skript darauf zuzugreifen:
python
import sys
from org.python.core import PySystemState

# PySystemState-Instanz abrufen
state = sys.getcurrentpath() # Oder: PySystemState.getBaseState()

# __pyclasspath__ auslesen und ausgeben
if hasattr(state, '__pyclasspath__'):
    print(state.__pyclasspath__)
else:
    # Alternativ über das sys-Modul von Jython, falls direkt exportiert
    print(sys.path)  # Enthält in Jython standardmäßig auch die Classpath-Einträge

Wichtige Alternativen in Jython

Falls Sie den gesamten Java-Klassenpfad oder die von Jython aufgelösten Pfade inspizieren möchten, bieten sich diese Wege an:
• Über sys.path: Jython fusioniert den Java-CLASSPATH und die Python-Pfade automatisch in sys.path. Eine einfache Schleife zeigt alle aktiven Suchpfade:python
import sys
for path in sys.path:
    print(path)

• Über Java-Systemproperties: Möchten Sie den tatsächlichen Java-Klassenpfad sehen, den die JVM verwendet:python
from java.lang import System
print(System.getProperty("java.class.path"))
    	 */
    	
    	//Das funktioniert momentan nur, wenn das Modul und die Python-Datei im gleichen Verzeichnis wie das Java-Projekt liegen.
    	//PROBLEM, Fehlermeldung: No module named jyz
    	//Lösungsansatz: Pythonpath erweitern um das andere Eclipse - Pythonprojekt
    	
    	//Gesamtpfad=     C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\HelloSrcWithInterfaceJAZ.py
    	
    	//String sPathA = "C:\\HIS-Workspace\\1fgl\\repo\\EclipseOxygen\\Project_JYZKernelEngine\\JYZKernelEngine\\src";
    	
    	//wg. invalid escape Sequenzen jeweils den Backslash durch Slash ersetzt 
    	String sPathB = "C:/HIS-Workspace/1fgl/repo/EclipseOxygen/Project_JYZKernelEngine/JYZKernelEngine/src";
    	  
    	//String sPathC = "__pyclasspath__/Project_JYZKernelEngine/JYZKernelEngine/src";
    	//String sPathD = "__pyclasspath__/../../Project_JYZKernelEngine/JYZKernelEngine/src";
    	//String sPathE = "__pyclasspath__/../../../../../../Project_JYZKernelEngine/JYZKernelEngine/src";
    	
    	//this.objSystemState.path.remove(3);
    	//this.objSystemState.path.remove(2);
    	//this.objSystemState.path.remove(1);
    	//this.objSystemState.path.remove(0);
    	
    	this.addPythonPath(sPathB);
    	
    	
    	String sModuleName = moduleName;
    	//Klappt auch nicht sModuleName = "C:/HIS-Workspace/1fgl/repo/EclipseOxygen/Project_JYZKernelEngine/JYZKernelEngine/src/jyz";
    			
        this.interfaceType = interfaceType;
        PyObject importer = state.getBuiltins().__getitem__(Py.newString("__import__"));
        PyObject module = importer.__call__(Py.newString(sModuleName));
        klass = module.__getattr__(className);
        System.err.println("module=" + module + ",class=" + klass);
    }

    public JythonObjectToJavaFactoryZZZ(Class interfaceType, String moduleName, String className) {
        this(new PySystemState(), interfaceType, moduleName, className);
    }

    public Object createObject() {
        return klass.__call__().__tojava__(interfaceType);
    }

    public Object createObject(Object arg1) {
         return klass.__call__(Py.java2py(arg1)).__tojava__(interfaceType);
    }

    public Object createObject(Object arg1, Object arg2) {
         return klass.__call__(Py.java2py(arg1), Py.java2py(arg2)).__tojava__(interfaceType);
    }

    public Object createObject(Object arg1, Object arg2, Object arg3) {
         return klass.__call__(Py.java2py(arg1), Py.java2py(arg2), Py.java2py(arg3)).__tojava__(interfaceType);
    }

    public Object createObject(Object args[], String keywords[]) {
        PyObject convertedArgs[] = new PyObject[args.length];
        for (int i = 0; i < args.length; i++) {
            convertedArgs[i] = Py.java2py(args[i]);
        }
        return klass.__call__(convertedArgs, keywords).__tojava__(interfaceType);
    }

    public Object createObject(Object... args) {
        return createObject(args, Py.NoKeywords);
    }

    
    //#### Erweiterungen gegenüber dem Buchoriginal
    //Java - Projekt und Python - Projekt liegen in unterschiedlichen Eclipse Projekten. Dann gibt es folgenden Fehler:
    //ImportError: No module named jyz
    //Darum den PYTHONPATH erweitern um den Pfad zum Python-Eclipse-Projekt.    
    public void addPythonPath(String sPath) {    	
        this.objSystemState.path.append(
            new PyString(sPath)
        );
    }
    
	public void close() {
		// TODO Auto-generated method stub
		
	}

}
