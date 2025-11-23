package structural.facade;

public class FileWriter implements IFileWriter {

    @Override
    public void save(String filename) {
        System.out.println("Saving file: " + filename);
    }
}
