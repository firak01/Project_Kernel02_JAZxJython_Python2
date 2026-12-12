package jaz.use.jython.object;

import org.python.core.PyObject;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.workspace.IWorkpaceProjectJyzKernelEngineZZZ;
import basic.zBasic.reflection.workspace.IWorkpaceProjectPyzKernelEngineZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import jaz.use.jython.classloader.JythonObjectClassloaderZZZ;

public class HelloTryout_JythonOperatorZZZ<T> extends AbstractJythonObjectOperatorZZZ<T> implements IWorkpaceProjectPyzKernelEngineZZZ{
	private static final long serialVersionUID = -5058868219362225795L;

	public HelloTryout_JythonOperatorZZZ() throws ExceptionZZZ{
		super();
	}
	
	public String compute() throws ExceptionZZZ {
		String sReturn = null;
		main:{
		
    		JythonObjectClassloaderZZZ objClassloader = this.getJythonObjectClassloader();
    		objClassloader.getPythonObject();
    		
    		TODOGOON20261211;//Diese Werte müssen ja aus Properties des ObjectOperator-Objekts kommen.
    		
    		//C:\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\HelloTryout_ClassWithConstructorPYZ.py
    		SOURCEFOLDERTYPEZZZ enumSourceFolder = SOURCEFOLDERTYPEZZZ.tryout;
	    	String sPackage = "pyz";
	    	String sFile = "HelloTryout_ClassWithConstructorPYZ.py";
	    	String sClassName = "HelloTryout_ClassWithConstructorPYZ";
	    	String sArgument = "Firak01 aus JythonOperator Klasse";			 
    		PyObject objPython = objClassloader.createPythonObject(enumSourceFolder, sPackage, sFile, sClassName);	    	
    		PyObject objReturn = objClassloader.executeMethod("compute",sArgument);
    		sReturn = objReturn.toString();
		}//end main:
		return sReturn;
	}
	
	
	//### aus IEclipseProjectUserZZZ
	@Override
	public String getEclipseProjectNameDefault() throws ExceptionZZZ {
		return IWorkpaceProjectPyzKernelEngineZZZ.sECLIPSE_PROJECT_NAME;
	}

	//### aus IRepoProjectUserZZZ
	@Override
	public String getRepoProjectNameDefault() throws ExceptionZZZ {
		return IWorkpaceProjectPyzKernelEngineZZZ.sREPO_PROJECT_NAME;
	}

}
