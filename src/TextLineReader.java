import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class TextLineReader {
	File f;
	ArrayList<String> fileLines;
	public TextLineReader(String filename) throws FileNotFoundException{
		f = new File(filename);
		fileLines = new ArrayList<String>();
		Scanner reader = new Scanner(f);
		while(reader.hasNextLine()) {
			fileLines.add(reader.nextLine());
		}
		reader.close();
	}
	
	public String get() {
		if(fileLines.size() > 0)
		return fileLines.get(0);
		else return "";
	}
	
	public String get(int lineNum) {
		if(fileLines.size() < 1) {
			return "";
		}
		if(fileLines.size() < lineNum) {
			return fileLines.get(fileLines.size() - 1);
		}
		else return fileLines.get(lineNum - 1);
	}
}
