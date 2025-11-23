package structural.facade;

public class OGGCompressor implements ICompressors{
    @Override
    public void compress(String file) {
        System.out.println("Compressing OGG file " + file);
    }
}
