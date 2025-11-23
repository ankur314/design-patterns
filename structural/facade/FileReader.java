package structural.facade;

public class FileReader implements IFileReader{


    @Override
    public void read(String filename) {
        System.out.println("Reading file: " + filename);
    }
}
