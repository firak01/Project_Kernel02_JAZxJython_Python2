package jaz.use.jython.classloader;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;

import org.python.core.PyList;
import org.python.core.PyObject;
import org.python.core.PyString;
import org.python.netty.handler.codec.serialization.ObjectEncoderOutputStream;

import com.mchange.v2.sql.filter.SynchronizedFilterDataSource;

import basic.zBasic.AbstractObjectZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.ObjectZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IProjectUserZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.abstractList.ArrayListUtilZZZ;
import basic.zBasic.util.datatype.string.StringArrayZZZ;
import basic.zBasic.reflection.workspace.AbstractWorkspaceUseObjectZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import jaz.use.jython.factory.JythonObjectFactoryZZZ;

/**Klasse um Python - Klassen zu holen.
 * Dazu wird intern eine Factory verwendet.
 * 
 * 
 * @author Fritz Lindhauer
 *
 */
public class JythonObjectClassloaderZZZ extends AbstractObjectZZZ implements Closeable, IProjectUserZZZ {
	
	protected IProjectZZZ objProject = null;
	protected JythonObjectFactoryZZZ objFactory = null;
	protected PyObject objPythonInspector = null;
	protected PyObject objPython = null;
		
	public JythonObjectClassloaderZZZ() throws ExceptionZZZ {  
    	super();
    }
	
	
	//### aus IProjectZZZ
	@Override
	public IProjectZZZ getProject() throws ExceptionZZZ {
		return this.objProject;
	}

	@Override
	public void setProject(IProjectZZZ objProject) throws ExceptionZZZ {
		this.objProject = objProject;
	}
	
	//#############################################
	
	public JythonObjectFactoryZZZ getPythonObjectFactory() throws ExceptionZZZ{
		if(this.objFactory==null) {
			this.objFactory = new JythonObjectFactoryZZZ();
		}
		return this.objFactory;
	}
	
	public void setPythonObjectFactory(JythonObjectFactoryZZZ objFactory) throws ExceptionZZZ {
		this.objFactory = objFactory;
	}
	
	public PyObject getPythonObject() throws ExceptionZZZ {
		return this.objPython;
	}
	public void setPythonObject(PyObject objPython) throws ExceptionZZZ {
		this.objPython = objPython;
	}
	
	public PyObject getInspectorObject() throws ExceptionZZZ {
		if(this.objPythonInspector==null) {
			this.objPythonInspector = this.createInspectorObject();
		}
		return this.objPythonInspector;
	}	
	public void setInspectorObject(PyObject objPythonInspector) throws ExceptionZZZ {
		this.objPythonInspector = objPythonInspector;
	}
	
	public PyObject createInspectorObject() throws ExceptionZZZ {
		PyObject objReturn = null;
		main:{
			
		//Hole dann den PythonObjectInspector, der aus Python heraus Infos zu einer Python-Klasse geben kann
	    IProjectZZZ objProjectJyz = new ProjectZZZ("Project_JYZKernelEngine", "JYZKernelEngine");

	    //Repository auf verschiedenen Maschinen unterschiedlich
    	//C:\1fgl\repo\EclipseOxygen_V02\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\reflection\PythonObjectInspectorJYZ.py
    	//C:\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\basic\zBasic\reflection\PythonObjectInspectorJYZ.py
	    SOURCEFOLDERTYPEZZZ enumSourceFolder = SOURCEFOLDERTYPEZZZ.src;
    	String sPackage = "jyz\\basic\\zBasic\\reflection";
    	String sFile = "PythonObjectInspectorJYZ.py";
    	String sInspectorClass = "PythonObjectInspectorJYZ";
		String sInspectorFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProjectJyz, sPackage, sFile, enumSourceFolder);
		System.out.println("sInspectorFilePathTotal='" + sInspectorFilePathTotal + "'");		
		PyObject objPypthon = this.getPythonObject();
		if(objPython==null) {
			ExceptionZZZ ez = new ExceptionZZZ("PythonObject", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
			throw ez;
		}
				
		JythonObjectFactoryZZZ factory = this.getPythonObjectFactory();
    	PyObject objPythonInspector =
                factory.create(
                    sInspectorFilePathTotal,
                    sInspectorClass,
                    objPython
                );

    		objReturn = objPythonInspector;
		}//end main:
		return objReturn;
	}
	
		
	public PyObject createPythonObject(SOURCEFOLDERTYPEZZZ enumSourceFolder, String sPackage, String sFile, String sClassName, String... sArguments) throws ExceptionZZZ {
		PyObject objReturn = null;
		main:{
			JythonObjectFactoryZZZ objFactory = this.getPythonObjectFactory();
			if(objFactory==null) {
				ExceptionZZZ ez = new ExceptionZZZ("FactoryObject", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			IProjectZZZ objProject = this.getProject();
			if(objProject==null) {
				ExceptionZZZ ez = new ExceptionZZZ("ProjectObject", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			
			String sFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceFileRouteTotal(objProject, sPackage, sFile, SOURCEFOLDERTYPEZZZ.tryout);
		    System.out.println("sFilePathTotal='" + sFilePathTotal + "'");
			
			
			//objReturn = objFactory.create(sFilePathTotal, sClassName, (Object[]) null);
		    objReturn = objFactory.create(sFilePathTotal, sClassName, sArguments);
		    this.setPythonObject(objReturn);
		    
		}//end main:
		return objReturn;		
	}
	
	
	public String[] readMethodsAvailable() throws ExceptionZZZ {
		String[] saReturn = null;
		main:{
			PyObject objPythonInspector = this.getInspectorObject();
			if(objPythonInspector==null) {
				ExceptionZZZ ez = new ExceptionZZZ("PythonInspectorObject", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;			
			}
			
			PyObject objPythonMethodNames = objPythonInspector.invoke("getMethodNames");
	        PyList objPyList = (PyList) objPythonMethodNames;
	        
	        ArrayList<String> listasMethod = new ArrayList<String>();        
	        for(Object objMethod : objPyList) {
	        	listasMethod.add(objMethod.toString());
	        	//System.out.println(sMethod);
	        }
	        
	        saReturn = ArrayListUtilZZZ.toStringArray(listasMethod);        
		}//end main:
		return saReturn;
	}
	public boolean hasMethod(String sMethod) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{
			String[]saMethod = this.readMethodsAvailable();
			if(ArrayUtilZZZ.isEmpty(saMethod)) {
				break main;
			}else {
				bReturn = StringArrayZZZ.contains(saMethod, sMethod);
			}
		}//end main:
		return bReturn;
	}
	public PyObject readMethodInfo(String sMethod) throws ExceptionZZZ {		
		 PyObject objReturn = null;
		 main:{
			boolean bHasMethod = this.hasMethod(sMethod);
			if(!bHasMethod) {
				break main;
			}
				
			PyObject objPythonInspector = this.getInspectorObject(); 
         	objReturn =	objPythonInspector.invoke("getMethodInfo", 
                                new PyObject[] {
                                    new PyString(sMethod) //"compute", "getName"
                                });
		 }//end main:
		 return objReturn;
	}
	public PyObject executeMethod(String sMethod) throws ExceptionZZZ {
		PyObject objReturn = null;
		 main:{
			PyObject objOfClass = this.getPythonObject();
			if(objOfClass==null) {
				ExceptionZZZ ez = new ExceptionZZZ("No created object available", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			boolean bHasMethod = this.hasMethod(sMethod);
			if(!bHasMethod) {
				ExceptionZZZ ez = new ExceptionZZZ("Class has no method '" + sMethod + "'", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			objReturn = objOfClass.invoke(sMethod);			
		}//end main:
		return objReturn;
	}
	public PyObject executeMethod(String sMethod, String sArgument) throws ExceptionZZZ {
		PyObject objReturn = null;
		 main:{
			PyObject objOfClass = this.getPythonObject();
			if(objOfClass==null) {
				ExceptionZZZ ez = new ExceptionZZZ("No created object available", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			boolean bHasMethod = this.hasMethod(sMethod);
			if(!bHasMethod) {
				ExceptionZZZ ez = new ExceptionZZZ("Class has no method '" + sMethod + "'", iERROR_PROPERTY_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			PyObject[] objasArgument = null;
			if(sArgument!=null) {
				objasArgument = new PyObject[1];
				objasArgument[0] = new PyString(sArgument);
			}else {
				System.out.println(ReflectCodeZZZ.getPositionCurrent() + ": Null as Argument.");
			}
			
			objReturn = objOfClass.invoke(sMethod, objasArgument);			
		}//end main:
		return objReturn;
	}
	
	
	
	public void printMethodInfo(String sMethod) throws ExceptionZZZ {
		PyObject objMethodInfo = this.readMethodInfo(sMethod);		
		if(objMethodInfo==null) {
			System.out.println("Keine Infos zur Methode '" + sMethod + "' vorhanden");
		}else {
			System.out.println(objMethodInfo.toString());
		}
	}
	
	public void printMethodsAvailable() throws ExceptionZZZ {
		String[]saMethod = this.readMethodsAvailable();
		if(ArrayUtilZZZ.isEmpty(saMethod)) {
			System.out.println("Keine Methoden vorhanden");
		}else {
			for(String sMethod : saMethod) {
				System.out.println(sMethod);
			}
		}
	}

	//### aus Closeable
	@Override
	public void close() throws IOException {
		if(this.objFactory != null) {
			this.objFactory.close();
		}
	}
}
