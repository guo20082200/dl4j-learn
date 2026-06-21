package com.example.etl.split;

import org.datavec.api.split.FileSplit;

import java.io.File;


public class Ex06_InputStreamInputSplitExample {

    public static String dataLocalPath = "/Users/guo/IdeaProjects/learn-dn4j/dl4j-examples-data/datavec-examples/inputsplit";

    public static void main(String[] args) throws Exception {

        FileSplit fileSplit = new FileSplit(new File(dataLocalPath, "files"));


    }

}
