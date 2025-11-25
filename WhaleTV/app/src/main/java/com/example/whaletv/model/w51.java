package com.example.whaletv.model;

import org.jsoup.nodes.Element;

public class w51 {
    public Object SSSww;

    public w51(Object obj) {
        this.SSSww = obj;
    }

//    public List<w51> SSSww(String str) {
//        if (!(this.SSSww instanceof Element)) {
//            return null;
//        }
//        return new v51(new Elements((Element) this.SSSww)).SSSww(str);
//    }

    public String toString() {
        Object obj = this.SSSww;
        return obj instanceof Element ? ((Element) obj).toString() : String.valueOf(obj);
    }
}
