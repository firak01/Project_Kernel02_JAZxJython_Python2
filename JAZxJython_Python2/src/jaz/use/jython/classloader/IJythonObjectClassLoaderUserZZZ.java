package jaz.use.jython.classloader;

import basic.zBasic.ExceptionZZZ;

public interface IJythonObjectClassLoaderUserZZZ {
	public JythonObjectClassloaderZZZ getJythonObjectClassloader() throws ExceptionZZZ;
	public void setJythonObjectClassloader(JythonObjectClassloaderZZZ objClassloader) throws ExceptionZZZ;
	
	public JythonObjectClassloaderZZZ createJythonObjectClassloader() throws ExceptionZZZ;
}
