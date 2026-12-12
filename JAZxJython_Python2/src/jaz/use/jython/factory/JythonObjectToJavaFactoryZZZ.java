package jaz.use.jython.factory;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.python.core.PyObject;
import org.python.core.PyString;
import org.python.util.PythonInterpreter;

import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;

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
    public JythonObjectToJavaFactoryZZZ() throws ExceptionZZZ {  
    	super();
    }
    
    
    public JythonObjectToJavaFactoryZZZ(Class interfaceType, String sModuleName, String sClassName) throws ExceptionZZZ {
    	super();
    	
    	//Original:
        //this(new PySystemState(), interfaceType, moduleName, className);
    	
    	//Das funktioniert momentan nur, wenn das Modul und die Python-Datei im gleichen Verzeichnis wie das Java-Projekt liegen.
    	//PROBLEM, Fehlermeldung: No module named jyz
    	//Lösungsansatz: Pythonpath erweitern um das andere Eclipse - Pythonprojekt
        //               ABER: Die Erweiterung des PYTHONPATH muss in Py.getSystemState() erfolgen und nicht in einem ggfs. neu erzeugten new PySystemState() Objekt.
    	
    	//###############################################################################
    	//FGL - Wichtig:  Py.getSystemState() wird intern verwendet!!! Einfach new PySystemState() funktioniert nur in Projekten, die nicht andere Projekte einbinden.
    	//                Es wird sonst die Ergänzung des PYTHONPATH, in dem Jython sucht (intern .getSystemState().path   ) nicht beachtet.
    	//Darum
    	//this.objSystemState = Py.getSystemState();
    	//bzw. hier im Konstruktor
    	JythonObjectToJavaFactoryNew_(Py.getSystemState(), interfaceType, sModuleName, sClassName);
    }
    
    
    public JythonObjectToJavaFactoryZZZ(Class interfaceType, IProjectZZZ objProject, String moduleName, String className) throws ExceptionZZZ {
    	super();
    	
    	//Je nach Umgebung anderes Repository
    	//Gesamtpfad=     C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\HelloSrcWithInterfaceJAZ.py
    	//                C:\1fgl\repo\EclipseOxygen\              Project_JYZKernelEngine\JYZKernelEngine\src\jyz\HelloSrcWithInterfaceJYZ.py
    	
    	//#### Erweitere den PYTHONPATH
    	//1. Hole den default SystemState
    	//FGL - Wichtig:  Py.getSystemState() wird intern verwendet!!! Einfach new PySystemState() funktioniert nur in Projekten, die nicht andere Projekte einbinden.
    	//                Es wird sonst die Ergänzung des PYTHONPATH, in dem Jython sucht (intern .getSystemState().path   ) nicht beachtet.
    	//Darum:
    	PySystemState objSystemState = Py.getSystemState();
    	
    	//2. Hole den SourceFolder des Projekts
    	String sSourcePathTotal = ReflectWorkspaceZZZ.computeWorkspaceSourceFolderPathTotal(objProject, SOURCEFOLDERTYPEZZZ.src);
		System.out.println("sSourcePathTotal='" + sSourcePathTotal + "'");
		
		//3. Füge den SourceFolder dem PythonPath hinzu. Wichtig. Das greift nur im default Py.getSystemState()
		this.objSystemState = objSystemState;
		
    	//this.addPythonPath(sPathB);
    	this.insertPythonPathAsFirst(sSourcePathTotal); //wird als erstes durchsucht...
       	
    	JythonObjectToJavaFactoryNew_(objSystemState, interfaceType, moduleName, className);
    }
    
    
    // likely want to reuse PySystemState in some clever fashion since expensive to setup...
    public JythonObjectToJavaFactoryZZZ(PySystemState state, Class interfaceType, String sModuleName, String sClassName) throws ExceptionZZZ {
    	JythonObjectToJavaFactoryNew_(state, interfaceType, sModuleName, sClassName);
    }
    
    /**
     * 
     * In Jython können Sie den aktuellen __pyclasspath__ direkt über die Instanz von org.python.core.PySystemState ausgeben lassen.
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
     * 
     * @param state
     * @param interfaceType
     * @param moduleName
     * @param className
     * @return
     * @throws ExceptionZZZ
     */
    private boolean JythonObjectToJavaFactoryNew_(PySystemState state, Class interfaceType, String sModuleName, String sClassName) throws ExceptionZZZ {
    	boolean bReturn = false;
    	main:{
    		this.objSystemState = state;

		    this.interfaceType = interfaceType;
		    PyObject importer = state.getBuiltins().__getitem__(Py.newString("__import__"));
		        
		    //Merke: Der verwendete PYTHONPATH steht in .getSystemState().path internen Property
		    //       Bzw. da wir den hier übernehmen in: this.objSystemState.path
		        
		    //Merke: in der imp.class
		    //Debugger Zeile 864 wird dann ein absoluter Pfad ausgewertet der PYTHONPATH Angaben. Bei der Suche nach dem Modulnamen.    	
		    PyObject module = importer.__call__(Py.newString(sModuleName));
		    klass = module.__getattr__(sClassName);
		    System.err.println("module=" + sModuleName + ",class=" + klass);
        	
        	bReturn = true;
    	}//end main:
        return bReturn;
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
    
    //PYTHONPATH erweitern, nach vorne setzen, wird zuerst durchsucht
    public void insertPythonPathAsFirst(String sPath) {    	
        this.objSystemState.path.insert(0,
            new PyString(sPath)
        );
    }
    
	public void close() {
		// TODO Auto-generated method stub
		
	}

}
