package jaz.use.jython.object;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.workspace.AbstractWorkspaceUseObjectZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import jaz.use.jython.classloader.JythonObjectClassloaderZZZ;

public abstract class AbstractJythonObjectOperatorZZZ<T> extends AbstractWorkspaceUseObjectZZZ<T> implements IJythonObjectOperatorZZZ {
	private static final long serialVersionUID = -1824028257304071597L;
	
	protected JythonObjectClassloaderZZZ objClassloader = null;
	protected IProjectZZZ objJythonProject = null;
	
	public AbstractJythonObjectOperatorZZZ() throws ExceptionZZZ {
		super();
	}

	//### aus IJythonObjectClassLoaderUserZZZ
	@Override
	public JythonObjectClassloaderZZZ getJythonObjectClassloader() throws ExceptionZZZ {
		if(this.objClassloader==null) {
			this.objClassloader = this.createJythonObjectClassloader();
		}
		return this.objClassloader;
	}

	@Override
	public void setJythonObjectClassloader(JythonObjectClassloaderZZZ objClassloader) throws ExceptionZZZ {
		this.objClassloader = objClassloader;
	}
	
	@Override
	public JythonObjectClassloaderZZZ createJythonObjectClassloader() throws ExceptionZZZ {
		JythonObjectClassloaderZZZ objReturn = null;
		main:{
			objReturn = new JythonObjectClassloaderZZZ();
			
			//1. Welches Projekt verwenden
	    	String sRepoProject=this.getRepoProjectName();       //"Project_PYZKernelEngine";
	    	String sEclipseProject=this.getEclipseProjectName(); //"PYZKernelEngine";
	    	IProjectZZZ objProject = new ProjectZZZ(sRepoProject, sEclipseProject);
	    		    	
	    	objReturn.setProject(objProject);
		}//end main:
		return objReturn;
	
	}


	
	//### aus IProjectUserZZZ
	@Override
	public IProjectZZZ getProject() throws ExceptionZZZ {
		if(this.objJythonProject==null) {
			
		}
		return this.objJythonProject;
	}

	@Override
	public void setProject(IProjectZZZ objJythonProject) throws ExceptionZZZ {
		this.objJythonProject = objJythonProject;
	}

	//### aus IEclipseProjectUserZZZ
	@Override
	public abstract String getEclipseProjectNameDefault() throws ExceptionZZZ;
	
	//### aus IRepoProjectUserZZZ
	@Override
	public abstract String getRepoProjectNameDefault() throws ExceptionZZZ;
		

	

	

}
