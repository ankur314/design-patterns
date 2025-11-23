package structural.facade;

public class MpegCompressor implements ICompressors{
    @Override
    public void compress(String file) {
        System.out.println("Compressing Mpeg file " + file);
    }
}
