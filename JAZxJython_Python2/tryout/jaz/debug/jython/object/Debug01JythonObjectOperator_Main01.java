package jaz.debug.jython.object;


import org.jython.book03.util.JythonObjectFactory;
import org.python.core.PyObject;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import jaz.use.jython.classloader.JythonObjectClassloaderZZZ;
import jaz.use.jython.factory.JythonObjectFactoryZZZ;
import jaz.use.jython.object.HelloTryout_JythonOperatorZZZ;

import java.io.IOException;

import org.jython.book03.interfaces.BuildingType;

/**Verwendet die Beispielklasse aus dem Buch.
 * 
 * @author Fritz Lindhauer
 *
 */
public class Debug01JythonObjectOperator_Main01 {

    
    public static void main(String[] args) {
    	JythonObjectClassloaderZZZ objClassloader = null;
    	try {
    		String sArgument = "Firak01 aus JythonOperator Klasse";	
    		
    		HelloTryout_JythonOperatorZZZ objJythonOperator = new HelloTryout_JythonOperatorZZZ();
    		String sResult = objJythonOperator.compute(sArgument);
    		System.out.println(sResult);
    		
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
