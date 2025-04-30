package sjsu.shamathmika.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class LogParserTest {
    
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    
    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(output));
    }
    
    @Test
    public void testInvalidArgsHandled() {
        LogParser.main(new String[]{});
        assertTrue(output.toString().contains("Invalid command"));
    }
    
    @Test
    public void testInvalidNoFileGivenHandled() {
        LogParser.main(new String[]{"--file"});
        assertTrue(output.toString().contains("Invalid command"));
    }
    
    @Test
    public void testInvalidArg0TypoHandled() {
        LogParser.main(new String[]{"--fil", "log.txt"});
        assertTrue(output.toString().contains("Invalid command"));
    }
    
    @Test
    public void testInvalidFileExtensionHandled() {
        LogParser.main(new String[]{"--file", "invalidfile.csv"});
        assertTrue(output.toString().contains("Invalid file name"));
    }
    
    @Test
    public void testValidFileIsParsed() throws IOException {
        Path tempFile = Files.createTempFile("sample", ".txt");
        Files.write(tempFile, "metric=cpu_usage_percent value=88".getBytes());
        
        LogParser.main(new String[]{"--file", tempFile.toAbsolutePath().toString()});
        assertTrue(output.toString().contains("APMLogHandler handled"));
        
        Files.delete(tempFile);
    }
    
    @Test
    public void testMissingFileHandledGracefully() {
        String missingFile = "nonexistent.txt";
        LogParser.main(new String[]{"--file", missingFile});
        assertTrue(output.toString().contains("Error reading log file"));
    }
}