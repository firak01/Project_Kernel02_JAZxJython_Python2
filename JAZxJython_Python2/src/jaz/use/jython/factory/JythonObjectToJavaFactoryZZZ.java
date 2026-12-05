package jaz.use.jython.factory;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.python.core.PyObject;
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
(siehe:
 C:\1fgl\repo\EclipseOxygen\Tryout_Jython_Java8\Tryout_Jython_Java8\bookDefinitiveGuideToJython_c10c\org\jython\book03\interfaces\BuildingType.java
 
 und die Jython - Klasse:
 C:\1fgl\repo\EclipseOxygen\Tryout_Jython_Java8\Tryout_Jython_Java8\bookDefinitiveGuideToJython_c10c\building03\Building03.py
 
 Darin wird dann folgendes gemacht, um von dem JavaInterface zu erben.
 
 	from org.jython.book03.interfaces import BuildingType
	class Building(BuildingType):
	
 )

Solch ein Java Interface kann in Eclipse nur in einem Java - Projekt liegen.
               Das Projekt kann dann hier einfach als Java Projekt eingebunden werden.

20261205:
Ich verfolge diesen Weg erst einmal nicht weiter, 
da es mir erst einmal darum geht normale Python-Klassen in Java nutzen zu können.
Dann liegt darin ein Schwerpunkt diese Python Klassen im Workspace zu finden.

 * @author Fritz Lindhauer
 *
 */
public class JythonObjectToJavaFactoryZZZ {

    private final Class interfaceType;
    private final PyObject klass;

    // likely want to reuse PySystemState in some clever fashion since expensive to setup...
    public JythonObjectToJavaFactoryZZZ(PySystemState state, Class interfaceType, String moduleName, String className) {
        this.interfaceType = interfaceType;
        PyObject importer = state.getBuiltins().__getitem__(Py.newString("__import__"));
        PyObject module = importer.__call__(Py.newString(moduleName + "03"));
        klass = module.__getattr__(className);
        System.err.println("module=" + module + "03" + ",class=" + klass);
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

}
