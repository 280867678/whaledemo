package com.example.whaletv.encrypt;


import android.net.Uri;
import android.text.TextUtils;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;

import javax.crypto.Cipher;

//import Wwww;
//import r40;


public class SKUtils implements sk0 {
    public static RSAPrivateKey Wwwwwwwwwwwwwwwwwwwwwww;
    public static RSAPublicKey Wwwwwwwwwwwwwwwwwwwwwwww;

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) {
        try {
            byte[] var2 = zu0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0.getBytes("utf-8"));
            return var2;
        } catch (Exception var1) {
            return new byte[0];
        }
    }

    public static PrivateKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) throws Exception {
        try {
            byte[] var5 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0);
            PKCS8EncodedKeySpec var1 = new PKCS8EncodedKeySpec(var5);
            PrivateKey var6 = KeyFactory.getInstance("RSA").generatePrivate(var1);
            return var6;
        } catch (NoSuchAlgorithmException var2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException var3) {
            throw new Exception("私钥非法");
        } catch (NullPointerException var4) {
            throw new Exception("私钥数据为空");
        }
    }

    public static PublicKey Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) throws Exception {
        try {
            byte[] var1 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0);
            X509EncodedKeySpec var5 = new X509EncodedKeySpec(var1);
            PublicKey var6 = KeyFactory.getInstance("RSA").generatePublic(var5);
            return var6;
        } catch (NoSuchAlgorithmException var2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException var3) {
            throw new Exception("公钥非法");
        } catch (NullPointerException var4) {
            throw new Exception("公钥数据为空");
        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) throws XZNUrlException {
        String var1 = "";
        if (Wwwwwwwwwwwwwwwwwwwwwwww == null || Wwwwwwwwwwwwwwwwwwwwwww == null) {
            try {
                Wwwwwwwwwwwwwwwwwwwwwwww = (RSAPublicKey)Wwwwwwwwwwwwwwwwwwwwwwwwwwww("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDNUHuOnUckC9MGeyx1eT0b2+jaF57ApJZVi5PKrj1IFa4whaunrEOBBFuFZyoNT58OF/CnYLU4wkXwxZE4Gw8X1wFZq0p9ecid/kVo9whHkJSmulT/hBrtdTRgf+0Nizh23VYuqiaGY9I8e+ydWUHzhcW1g13C7AayUg7jF/S0PQIDAQAB");
                Wwwwwwwwwwwwwwwwwwwwwww = (RSAPrivateKey)Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAM1Qe46dRyQL0wZ7LHV5PRvb6NoXnsCkllWLk8quPUgVrjCFq6esQ4EEW4VnKg1Pnw4X8KdgtTjCRfDFkTgbDxfXAVmrSn15yJ3+RWj3CEeQlKa6VP+EGu11NGB/7Q2LOHbdVi6qJoZj0jx77J1ZQfOFxbWDXcLsBrJSDuMX9LQ9AgMBAAECgYASyy40NMNhUk/DxRyhuDJWzX94Dzdx7N7x/6/MmrxzT8C9Ik8/Lu6S7cIu6O2ZgFNP5/MYbyrHgkkCrCMJ3rg3zW7iJ1tdXRX1YR3S/Ivg6A1Sx2tU5By8klqoHphaZl6NB3bhPOaoVJ4spIzRRxapdc6+OjkteKR5lpCW/iT+YQJBAO4yNIUt/IfFus4jMOAgW3edOViAzp+bd8HgHp5n0HgYjqo64uaPD7zywuo1y06wipGaQv1bV7ZcaYXp3Ax9bFUCQQDcqRkE7oNmtddoJ9j/GYhURfRI8gG4FyLIDxAc0RzeKyfpMxP0wZ2EEoBopG94B2EqyJIafzW/P2tci4x/PZBJAkBp8HJjeVyDlnHLFOO8CygjPw4uSrubSS4uUFvN4CZcA7AQDji0ipRZWS9Ps7VEvkgjEhURUfrk5J0aLjTsaSwxAkA3YFx+B1mEqjfv1Kg5hO/YrmGa+NkDmRLKgDU79iK3gr8WYBIvB3P/VCFToYiz564z7Xf1HF2hrEnGROMyf4G5AkEAtNhfSXba8bkVuvz8PzHzvuqxXHMXRc8/H4MRqdAlfEei/QBziq0IRyvQUqeiKAphjzxlGPoDwXofWWjU35lthw==");
            } catch (Exception var9) {
                var9.printStackTrace();
            }
        }

        boolean var3;
        label69: {
            try {
                var3 = TextUtils.isEmpty(var0);
            } catch (Exception var10) {
                break label69;
            }

            if (var3) {
                return "";
            }
        }

        boolean var4;
        label65: {
            if (!TextUtils.isEmpty(var0)) {
                Uri var2 = Uri.parse(var0);
                if (!var2.isOpaque() && !TextUtils.isEmpty(var2.getQueryParameter("xyz"))) {
                    var4 = true;
                    break label65;
                }
            }

            var4 = false;
        }

        String var11 = var0;
        if (var4) {
            String var5 = Uri.parse(var0).getQueryParameter("xyz");
            if (TextUtils.isEmpty(var5)) {
                return var0;
            }

            int var12 = var5.indexOf(45);
            if (var12 == -1) {
                throw new XZNUrlException(1);
            }

            var11 = var5.substring(0, var12);
            var5 = var5.substring(var12 + 1);
            var3 = var11.equals("v2");
            if (!var3) {
                throw new XZNUrlException(2);
            }

            var11 = var5.substring(0, var5.length() - 32);
            var5 = var5.substring(var5.length() - 32);

            try {
                var11 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var11, var3);
            } catch (Exception var8) {
                throw new XZNUrlException(2);
            }

            if (var11.startsWith("url=")) {
                var1 = var11.substring(4);

                try {
                    var1 = URLDecoder.decode(var1, "UTF-8");
                } catch (UnsupportedEncodingException var7) {
                    var1 = var11.substring(4);
                }
            }

            String var6 = Wwwwwwwwwwwwwwwwwwwwwwwwwww(var11);
            var11 = var0;
            if (var6 != null) {
                var11 = var0;
                if (var6.toLowerCase().equals(var5.toLowerCase())) {
                    var11 = var1;
                }
            }
        }

        return var11;
    }



    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0, boolean var1) throws Exception {
        Cipher var2 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        var2.init(2, Wwwwwwwwwwwwwwwwwwwwwwww);
        byte[] var10;
        if (var1) {
            try {
                var10 = zu0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0.getBytes("utf-8"));
            } catch (Exception var9) {
                var10 = new byte[0];
            }
        } else {
            var10 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0);
        }

        int var3 = var10.length;
        ByteArrayOutputStream var4 = new ByteArrayOutputStream();
        int var5 = 0;
        int var6 = 0;

        while(true) {
            int var7 = var3 - var5;
            if (var7 <= 0) {
                var10 = var4.toByteArray();
                var4.close();
                return new String(var10);
            }

            byte[] var8;
            if (var7 > 128) {
                var8 = var2.doFinal(var10, var5, 128);
            } else {
                var8 = var2.doFinal(var10, var5, var7);
            }

            var4.write(var8, 0, var8.length);
            ++var6;
            var5 = var6 * 128;
        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) {
        byte[] var1;
        try {
            var1 = MessageDigest.getInstance("MD5").digest(var0.getBytes("UTF-8"));
        } catch (NoSuchAlgorithmException var5) {
            var5.printStackTrace();
            return null;
        } catch (UnsupportedEncodingException var6) {
            var6.printStackTrace();
            return null;
        }

        StringBuilder var7 = new StringBuilder(var1.length * 2);
        int var2 = var1.length;

        for(int var3 = 0; var3 < var2; ++var3) {
            int var4 = var1[var3] & 255;
            if (var4 < 16) {
                var7.append("0");
            }

            var7.append(Integer.toHexString(var4));
        }

        return var7.toString().toLowerCase();
    }












    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) throws XZNUrlException {
        String var1 = "";

        label56: {
            boolean var2;
            try {
                var2 = TextUtils.isEmpty(var0);
            } catch (Exception var8) {
                break label56;
            }

            if (var2) {
                var0 = var1;
                return var0;
            }
        }

        String var3;
        label50: {
            var3 = r40.Wwwwwwwwwwwwwwwwwwwwwwww(var0);
            var0 = "tita://";
            if (!var3.startsWith("tita://")) {
                var0 = "whale://";
                if (!var3.startsWith("whale://")) {
                    var0 = "";
                    break label50;
                }
            }

            var0 = var3.replace(var0, "");
        }

        if (!TextUtils.isEmpty(var0)) {
            var0 = var0.substring(2, var0.length() - 1);

            try {
                var0 = URLDecoder.decode(var0, "UTF-8");
            } catch (UnsupportedEncodingException var7) {
                throw new XZNUrlException(2);
            }

            try {
                var0 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0);
            } catch (Exception var6) {
                throw new XZNUrlException(2);
            }

            try {
                byte[] var9 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0);
                var3 = new String(var9, "utf-8");
            } catch (Exception var5) {
                var3 = "";
            }

            var0 = var1;
            if (var3.startsWith("codes=")) {
                var0 = var3.substring(6);

                try {
                    var0 = URLDecoder.decode(var0, "UTF-8");
                } catch (UnsupportedEncodingException var4) {
                    var0 = var3.substring(6);
                }
            }
        } else {
            var0 = var3;
        }

        return var0;
    }


    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) {
        byte[] var7 = var0.getBytes();
        char[] var1 = new char[var7.length];
        int var2 = var7.length;

        for(int var3 = 0; var3 < var2; ++var3) {
            int var9;
            label44: {
                byte var4 = var7[var3];
                byte var5 = 48;
                int var8;
                if (var4 >= 48 && var4 <= 57) {
                    var8 = (var4 - 48 + 5) % 10;
                } else {
                    var5 = 65;
                    if (var4 >= 65 && var4 <= 90) {
                        var8 = var4 - 65;
                    } else {
                        byte var6 = 97;
                        var9 = var4;
                        if (var4 < 97) {
                            break label44;
                        }

                        var9 = var4;
                        if (var4 > 122) {
                            break label44;
                        }

                        var8 = var4 - 97;
                        var5 = var6;
                    }

                    var8 = (var8 + 13) % 26;
                }

                var9 = var8 + var5;
            }

            var1[var3] = (char)var9;
        }

        return String.valueOf(var1);
    }


    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String var0) {
        if (var0.startsWith("whale://")) {
            return var0;
        } else {
            String var8;
            label44: {
                try {
                    StringBuilder var1 = new StringBuilder();
                    var1.append("codes=");
                    var1.append(URLEncoder.encode(var0, "UTF-8"));
                    var8 = var1.toString();
                } catch (UnsupportedEncodingException var7) {
                    var7.printStackTrace();
                    break label44;
                }

                var0 = var8;
            }

            label40: {
                label39: {
                    boolean var10001;
                    byte[] var10;
                    try {
                        var10 = var0.getBytes("utf-8");
                    } catch (Exception var6) {
                        var10001 = false;
                        break label39;
                    }

                    try {
                        var8 = zu0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var10);
                        break label40;
                    } catch (Exception var5) {
                        Exception var11 = var5;

                        try {
                            RuntimeException var2 = new RuntimeException(var11);
                            throw var2;
                        } catch (Exception var4) {
                            var10001 = false;
                        }
                    }
                }

                var8 = "";
            }

            var8 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var8);
            String var12 = Wwwwwwwwwwwwwwwwwwwwwwwwwww(var0);

            StringBuilder var9;
            try {
                var9 = new StringBuilder();
                var9.append("whale://");
                var9.append(var12.substring(4, 6));
                var9.append(URLEncoder.encode(var8, "UTF-8"));
                var9.append(var12.substring(0, 1));
                var0 = var9.toString();
            } catch (UnsupportedEncodingException var3) {
                var9 = Wwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("whale://");
                var9.append(var12.substring(4, 6));
                var9.append(var8);
                var9.append(var12.substring(0, 1));
                var0 = var9.toString();
            }

            return var0;
        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int var0) {
        char[] var1;
        boolean var10001;
        Random var2;
        StringBuilder var3;
        try {
            var1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
            var2 = new Random();
            var3 = new StringBuilder();
        } catch (Exception var7) {
            var10001 = false;
            return "uKCMpDUabgudKDkhbvpKDJSqeFhJYksMppLDJAfhCxSW".substring(0, var0);
        }

        for(int var4 = 0; var4 < var0; ++var4) {
            try {
                var3.append(var1[var2.nextInt(var1.length)]);
            } catch (Exception var6) {
                var10001 = false;
                return "uKCMpDUabgudKDkhbvpKDJSqeFhJYksMppLDJAfhCxSW".substring(0, var0);
            }
        }

        try {
            String var8 = var3.toString();
            return var8;
        } catch (Exception var5) {
            var10001 = false;
            return "uKCMpDUabgudKDkhbvpKDJSqeFhJYksMppLDJAfhCxSW".substring(0, var0);
        }
    }

    public static class XZNUrlException extends RuntimeException {
        public static final int ERROR_CODE_DECRYPT_FAILED = 3;
        public static final int ERROR_CODE_INVALID_FORMAT = 1;
        public static final int ERROR_CODE_NEW_VERSION = 2;
        public final int mErrorCode;

        public XZNUrlException(int var1) {
            this.mErrorCode = var1;
        }

        public int getErrorCode() {
            return this.mErrorCode;
        }
    }





}
