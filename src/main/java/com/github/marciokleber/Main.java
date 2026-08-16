package com.github.marciokleber;

import com.github.marciokleber.binarysearch.BinarySearch;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        BinarySearch binarySearch = new BinarySearch();
        binarySearch.algorithms(new ArrayList<>(), 1024,35);
    }
}
