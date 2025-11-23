package structural.facade;

public class CodecCompressor {

    private ICompressors getCompressor(FileFormat fileFormat) {
        switch(fileFormat) {
            case OGGCodec:
                return new OGGCompressor();
            case MPEG4Codec:
                return new MpegCompressor();
            default:
                System.out.println("Incorrect configuration provided !!");
        }
        return null;
    }

    public void compress(String file, FileFormat fileFormat) {
        ICompressors compressor = getCompressor(fileFormat);
        compressor.compress(file);
    }
}
