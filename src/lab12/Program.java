package lab12;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.google.gson.Gson;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;

public class Program {

	public static void main(String[] args) throws IOException{
		String[] courses = readCSV("src/course.txt");
		String[] trainers = readCSV("src/trainer.txt");
		
		FileWriter writer = new FileWriter("trainersAndCourses.txt");
		writer.write(String.join(",", courses));
		writer.write("\n");
		writer.write(String.join(",", trainers));
		writer.close();

		    Gson gson = new Gson();

		    String fileName = "src/customers.json";

		    String content = new String(Files.readAllBytes(Paths.get(fileName)));

		    Customer[] customers = gson.fromJson(content, Customer[].class);

		    System.out.println(customers[0].CustomerID);
		}


	
	private static String[] readCSV(String inFile) throws IOException {
		BufferedReader reader = new BufferedReader (new FileReader(inFile));
		String line = reader.readLine();
		String[] values = line.split(",");
		reader.close();
		return values;

	}
}
