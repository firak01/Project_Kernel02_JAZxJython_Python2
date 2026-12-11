# -*- coding: utf-8 -*-

'''
Created on 22.11.2026

@author: Fritz Lindhauer
'''


# Classpath konfigurieren
# Das reicht, da in __init__.py der JythonKernelZZZ "nach aussen kommuniziert" wird.
# WICHTG: Da man eine Klasse aus dem src-Sourcefolder importiert,
#         muss diese "Hello..." Klasse/diese PythonDatei auch im src-Sourcefolder liegen, sonst wird sie nicht gefunden.

# Weitere Importbedingungen:
# Ohne den Import geht das Interface nicht einzubinden, wenn man dieses Script als "Jython startet"
#from jyz.basic.jython.jazkernel import *

# Mit dem Import geht das Script nicht per Java Startend einzubinden "no module jyz found" 
# man kann das package auch nicht "faken", selbst wenn man die Scripte redundant an der Stelle jaz ablegen würde. 
#oJythonKernel = JythonKernelJYZ()
#oJythonKernel.addProject('JAZDummy', 'Projekt_Kernel02_JAZDummy\JAZDummy')
#oJythonKernel.addProject('JAZKernelEngine', 'Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine')
#oJythonKernel.loadProjectPaths()

# Nun das Java Interface importieren, wenn man das Script aus Java startet reicht das.
from alternative.jython.test import IDummyForJythonZZZ

# Python Klasse, erbt von Java Interface
# Dann müssen auch die Methoden implementiert werden, sonst gibt es einen Fehler wie:
#     hallo.setSurname('src: Weltenbummler')
#     NotImplementedError: 'HelloSrcWithInterfaceJYZ' object does not implement abstract method 'setSurname' from 'alternative.jython.test.IDummyForJythonZZZ'
class HelloSrcWithInterfaceJAZ(IDummyForJythonZZZ):
    sSurname=''
    sFirstname=''
    
    def __init__(self):
       pass
   
    def setSurname(self, sSurname):
        self.sSurname = sSurname
            
    def getSurname(self):
       return self.sSurname
       
    def setFirstname(self, sFirstname):
       self.sFirstname = sFirstname
       
    def getFirstname(self):
       return self.sFirstname
   
    def computeNameTotal(self):
        return self.sFirstname + ' ' + self.sSurname
    

    
# Code zum Test am Schluss, nur wenn diese Klasse direkt gestartet wird
if __name__ == "__main__":
    #Instanziere die Klasse mit dem passenden Namen
    hallo = HelloSrcWithInterfaceJAZ()
    hallo.setSurname('src: Weltenbummler')
    hallo.setFirstname('Firak01')
    
    erg01 = hallo.computeNameTotal()
    print(erg01) 
    
   
    
    