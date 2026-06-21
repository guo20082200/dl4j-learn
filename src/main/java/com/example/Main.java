package com.example;

import com.example.util.DownloaderUtility;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        String download = DownloaderUtility.INPUTSPLIT.Download();
        System.out.println(download);
    }
}