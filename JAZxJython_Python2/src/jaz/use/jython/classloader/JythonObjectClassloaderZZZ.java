package jaz.use.jython.classloader;

import java.io.Closeable;
import java.io.IOException;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.ObjectZZZ;
import basic.zBasic.reflection.workspace.IProjectUserZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import jaz.use.jython.factory.JythonObjectFactoryZZZ;

/**Klasse um Python - Klassen zu holen.
 * Dazu wird intern eine Factory verwendet.
 * 
 * 
 * @author Fritz Lindhauer
 *
 */
public class JythonObjectClassloaderZZZ extends ObjectZZZ implements Closeable, IProjectUserZZZ {
	
	protected IProjectZZZ objProject = null;
	protected JythonObjectFactoryZZZ objFactory = null;
		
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

	//### aus Closeable
	@Override
	public void close() throws IOException {
		if(this.objFactory != null) {
			this.objFactory.close();
		}
	}

}
