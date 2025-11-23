package structural.facade;

public class VideoConverterFacade {

    public void convertVideo(String filename, FileFormat fileFormat) {
        FileReader fileReader = new FileReader();
        CodecCompressor compressor = new CodecCompressor();
        FileWriter fileWriter = new FileWriter();

        fileReader.read(filename);
        compressor.compress(filename, fileFormat);
        fileWriter.save(filename);
    }
}
