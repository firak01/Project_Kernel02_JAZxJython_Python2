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
Demnach ist ein Java Interface zwingend notwendig.
Solch ein Java Interface kann in Eclipse nur in einem Java - Projekt liegen.
               Da Projekt kann dann hier eingebunden werden.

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
