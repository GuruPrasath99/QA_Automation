package tests;

import org.testng.annotations.Test;

import java.io.*;

public class FileHandling {

    @Test
    public void test() throws Exception {


        FileReader fr = new FileReader("F://selenium.txt");

        BufferedReader br = new BufferedReader(fr);

        String line;

        while((line = br.readLine()) != null)
        {
            System.out.println(line);
        }





    }
}
