package com.example.etl.split;

import org.datavec.api.split.CollectionInputSplit;
import org.datavec.api.split.FileSplit;

import java.io.File;
import java.net.URI;
import java.util.Iterator;

/**
 * {@link org.datavec.api.split.CollectionInputSplit} is a basic implementation of
 * {@link org.datavec.api.split.InputSplit} that's useful when we want to create InputSplit from a list/collection of
 * URIs
 */
public class Ex02_CollectionSplitExample {

    public static String dataLocalPath = "/Users/guo/IdeaProjects/learn-dn4j/dl4j-examples-data/datavec-examples/inputsplit";


    public static void main(String[] args) throws Exception {
        File directoryToLook = new File(dataLocalPath, "files/cats");

        /*
          Creating a FileSplit this just to receive a list of URIs. From those URIs we'll create the CollectionInputSplit.
          Specify the allowed extensions using an array of String where each entry denotes an extension to be included.
          Added extensions with an intuitive approach. eg: ".jpg", ".png" etc.
         */
        FileSplit fileSplit = new FileSplit(directoryToLook, new String[]{".jpg"}, false);

        /*
          Now you can create the CollectionInputSplit and print it as follows.
         */
        CollectionInputSplit collectionInputSplit = new CollectionInputSplit(fileSplit.locations());
        System.out.println("--------------- Printing the input splits from CollectionInputSplit ---------------");
        Iterator<URI> collectionInputSplitIterator = collectionInputSplit.locationsIterator();
        while (collectionInputSplitIterator.hasNext()) {
            System.out.println(collectionInputSplitIterator.next());
        }
        System.out.println("---------------------------------------------------------------------------\n\n\n");
    }
}
