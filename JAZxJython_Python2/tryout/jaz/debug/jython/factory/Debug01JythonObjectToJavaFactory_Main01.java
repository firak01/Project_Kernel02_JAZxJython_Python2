package jaz.debug.jython.factory;


import org.jython.book03.util.JythonObjectFactory;
import org.jython.book03.interfaces.BuildingType;

/**Verwendet die Beispielklasse aus dem Buch.
 * 
 * @author Fritz Lindhauer
 *
 */
public class Debug01JythonObjectToJavaFactory_Main01 {

    private static void print(BuildingType building) {
        System.out.println("Building Info: " +
                building.getBuildingId() + " " +
                building.getBuildingName() + " " +
                building.getBuildingAddress());

    }

    public static void main(String[] args) {
        JythonObjectFactory factory = new JythonObjectFactory(BuildingType.class, "building03", "Building");
       
        BuildingType building = (BuildingType) factory.createObject();

        building.setBuildingName("BUIDING-A");
        building.setBuildingAddress("100 MAIN ST.");
        building.setBuildingId(1);

        System.out.println(building.getBuildingId() + " " + building.getBuildingName() + " " +
                building.getBuildingAddress());
    }
}
