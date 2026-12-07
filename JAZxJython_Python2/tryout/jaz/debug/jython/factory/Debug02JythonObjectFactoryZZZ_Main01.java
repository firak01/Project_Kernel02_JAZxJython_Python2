package jaz.debug.jython.factory;

import org.python.core.PyObject;

import jaz.use.jython.factory.JythonObjectFactoryZZZ;

public class Debug02JythonObjectFactoryZZZ_Main01 {

    public static void main(String[] args) {
    	
    	JythonObjectFactoryZZZ factory = new JythonObjectFactoryZZZ();

        try {
            PyObject objPython =
                factory.create(
                    "script/helloJava_I_am_a_python_class.py",
                    "HelloPython",
                    "Firak01"
                );

            // Python-Methode aufrufen
            objPython.invoke("sayHello");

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
