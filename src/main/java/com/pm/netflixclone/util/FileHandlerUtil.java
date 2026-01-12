package com.pm.netflixclone.util;

import org.springframework.core.io.Resource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.UrlResource;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class FileHandlerUtil {

    private FileHandlerUtil(){// Since utility class so private. We cannot create object of this class.
    }

    public static String extractFileExtension(String originalFileName) {
        String fileExtention = "";
        if(originalFileName != null && originalFileName.contains(".")) {
            fileExtention = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        return fileExtention;
    }

    public static Path findFileByUuid(Path directory, String uuid) throws Exception {
        return Files.list(directory)
                .filter(path -> path.getFileName().toString().startsWith(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("File Not Found for UUID: " + uuid));
    }

    private static final Map<String, String> VIDEO_TYPES = Map.ofEntries(
            Map.entry(".mp4", "video/mp4"),
            Map.entry(".webm", "video/webm"),
            Map.entry(".ogg", "video/ogg"),
            Map.entry(".mkv", "video/x-matroska"),
            Map.entry(".avi", "video/x-msvideo"),
            Map.entry(".mov", "video/quicktime"),
            Map.entry(".flv", "video/x-flv"),
            Map.entry(".wmv", "video/x-ms-wmv"),
            Map.entry(".m4v", "video/x-m4v"),
            Map.entry(".3gp", "video/3gpp"),
            Map.entry(".mpg", "video/mpeg"),
            Map.entry(".mpeg", "video/mpeg"),
            Map.entry(".ts", "video/mp2t"),
            Map.entry(".m2ts", "video/mp2t")
    );

    public static String detectVideoContentType(String filename) { // Spring TIP => Use MediaType instead of string(MediaType.IMAGE_JPEG_VALUE)

        if (filename == null || filename.isBlank()) return "video/mp4";

        // filename = filename.toLowerCase(); ❌ convert filename to a lower variable
        final String normalizedFilename = filename.toLowerCase();

        return VIDEO_TYPES.entrySet().stream()
                .filter(e -> normalizedFilename.endsWith(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse("video/mp4");
    }
    private static final Map<String, String> IMAGE_TYPES = Map.ofEntries(
            Map.entry(".jpg",  "image/jpeg"),
            Map.entry(".jpeg", "image/jpeg"),
            Map.entry(".png",  "image/png"),
            Map.entry(".gif",  "image/gif"),
            Map.entry(".webp", "image/webp")
    );

    public static String detectImageContentType(String filename) {
        if (filename == null || filename.isBlank()) {
            return "image/jpeg";
        }

        final String normalizedFilename = filename.toLowerCase();

        return IMAGE_TYPES.entrySet().stream()
                .filter(e -> normalizedFilename.endsWith(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse("image/jpeg");
    }

    // Parses HTTP Range header (example: "bytes=0-1023") and returns the byte range to be streamed.
    public static long[] parseRangeHeader(String rangeHeader, long fileLength) {
        // Remove "bytes=" prefix and split the range by "-" Example: "bytes=0-1023" → ["0", "1023"]
        // Example: "bytes=500-"   → ["500", ""]
        String[] ranges = rangeHeader.replace("bytes=", "").split("-");
        // Parse the starting byte position Example: "0" → 0
        long rangeStart = Long.parseLong(ranges[0]);
        // Determine the ending byte position
        // Case 1: End byte is provided → use it
        // Case 2: End byte is missing → stream till end of file (fileLength - 1)
        long rangeEnd = (ranges.length > 1 && !ranges[1].isEmpty())
                ? Long.parseLong(ranges[1])
                : fileLength - 1;
        // Return the parsed byte range as {startByte, endByte}
        return new long[]{rangeStart, rangeEnd};
    }

    public static Resource createRangeResource(Path filePath, long rangeStart, long rangeLength) throws IOException {
            RandomAccessFile fileReader = new RandomAccessFile(filePath.toFile(), "r");

            fileReader.seek(rangeStart);

            InputStream partialContentStream =
                    new InputStream() {
                private long totalBytesRead = 0;
                        @Override
                        public int read() throws IOException {
                            if(totalBytesRead >= rangeLength) {
                                fileReader.close();
                                return -1;
                            }
                            totalBytesRead++;
                            return fileReader.read();
                        }
                        @Override
                        public int read(byte[] buffer, int offset, int length) throws IOException {
                            if (totalBytesRead >= rangeLength) {
                                fileReader.close();
                                return -1;
                            }

                            long remainingBytes = rangeLength - totalBytesRead;

                            int bytesToRead = (int) Math.min(length, remainingBytes);
                            int bytesActuallyRead = fileReader.read(buffer, offset, bytesToRead);

                            if(bytesActuallyRead > 0) {
                                totalBytesRead += bytesActuallyRead;
                            }

                            if(totalBytesRead >= rangeLength) {
                                fileReader.close();
                            }
                            return bytesActuallyRead;
                        }
                        @Override
                        public void close() throws IOException {
                            fileReader.close();
                        }
                    };

            return new InputStreamResource(partialContentStream){
                @Override
                public long contentLength(){
                    return rangeLength;
                }
            };
    }

    public static Resource createFullResource(Path filePath) throws IOException {
        Resource resource = new UrlResource(filePath.toUri());
        if(!resource.exists() || !resource.isReadable()) {
            throw new IOException("File not found or not readable: " + filePath);
        }
        return resource;
    }
}
