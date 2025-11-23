You are developing a media processing application that needs to convert video files from one format to another (e.g., MP4 to OGG). This process is highly complex, requiring interactions with a file reader, a codec compressor, and a file writer.

Problem Statement
Design a system using the Facade Pattern to simplify the video conversion process for the client application.

Create a complex subsystem composed of at least three classes:

1. FileReader: Reads the input file and identifies the format.

2. CodecCompressor: Handles the low-level data compression logic (e.g., uses MPEG4Codec or OGGCodec).

3. FileWriter: Writes the final, compressed data to the output path.

4. Create a VideoConverterFacade class that provides a single, simple method: convertVideo(String fileName, String format).

5. The client should only call this one method, without needing to manually instantiate or sequence the three subsystem classes.