package com.example.whaletv.util;

public class StrHash {
    public static int hashCode(String str, int i, int i2) {
        return (str.hashCode() + i) * i2;
    }
}
