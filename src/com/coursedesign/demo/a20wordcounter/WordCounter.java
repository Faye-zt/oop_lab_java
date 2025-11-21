package com.coursedesign.demo.a20wordcounter;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class WordCounter {
    public static void main(String[] args) throws IOException {
        String filename = "words.txt";
        int wordCount = 0;
        
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        
        String line;
        while((line = br.readLine()) != null){
            String[] words = line.split("[^a-zA-Z]+");
            for (String word : words) {
                if(!word.isEmpty()){
                    wordCount++;
                    System.out.println(word);
                }
            }
        }

        System.out.println("单词总数为：" + wordCount);

    }
}
