package jaz.debug.jython.classloader;


import org.jython.book03.util.JythonObjectFactory;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import jaz.use.jython.classloader.JythonObjectClassloaderZZZ;

import java.io.IOException;

import org.jython.book03.interfaces.BuildingType;

/**Verwendet die Beispielklasse aus dem Buch.
 * 
 * @author Fritz Lindhauer
 *
 */
public class Debug01JythonObjectClassloader_Main01 {

    
    public static void main(String[] args) {
    	JythonObjectClassloaderZZZ objClassloader = null;
    	try {
      //Benutze einen PythonClassLoaderZZZ
    	//, der IProjectZZZ nutzt 
    	//, der die JythonObjetFactoryZZZ mit dem Intrpreter nutzt und ein PyObject zurückliefert.
    	
    	objClassloader = new JythonObjectClassloaderZZZ();
    	
    	//1. Welches Projekt verwenden
    	String sRepoProject="Project_PYZKernelEngine";
    	String sEclipseProject="PYZKernelEngine";
    	IProjectZZZ objProject = new ProjectZZZ(sRepoProject, sEclipseProject);
    	
    	objClassloader.setProject(objProject);
    	
    	 } catch (ExceptionZZZ ez) {
 			ez.printStackTrace();
         } catch (Exception e) {
         	e.printStackTrace();    
 		} finally {
 			if(objClassloader!=null)
				try {
					objClassloader.close();
				} catch (IOException e) {					
					e.printStackTrace();
				}
         }
    
    }
}
