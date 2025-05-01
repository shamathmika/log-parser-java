package sjsu.shamathmika.core;

import sjsu.shamathmika.factory.LogEntryFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Parses a log file and allows the factory and handler chain to handle each log entry.
 *
 */
public class LogParser
{
    public static void main( String[] args )
    {
        if(args.length != 2 || !args[0].equals("--file"))
        {
            System.out.println("Invalid command. Usage: ./LogParser.sh --file <log_file>.txt");
            return;
        }
        
        String fileName = args[1];
        if(!fileName.endsWith(".txt"))
        {
            System.out.println("Invalid file name. File name must end with .txt");
        }
        
        LogHandler handlerChain = LogEntryFactory.createHandlerChain();
        
        try
        {
            List<String> logEntries = Files.readAllLines(Paths.get(fileName));
            
            for(String logEntry : logEntries)
            {
                handlerChain.handle(logEntry);
            }
            
            System.out.println("Parsed all the entries. Flushing JSON to file...");
            handlerChain.flush();
            
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }
    }
}
