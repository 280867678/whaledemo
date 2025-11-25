package com.example.whaletv.encrypt;

import android.text.TextUtils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class r40 {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;




    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var0) {
        String var3;
        if (var0 == null) {
            var3 = null;
        } else {
            try {
                var3 = new String(var0, "UTF-8");
            } catch (UnsupportedEncodingException var2) {
                StringBuilder var1 = new StringBuilder();
                var1.append("UTF-8");
                var1.append(": ");
                var1.append(var2);
                throw new IllegalStateException(var1.toString());
            }
        }

        return var3;
    }


    public static String Wwwwwwwwwwwwwwwwwwwwwwww(String var0) {
        label24: {
            boolean var1;
            try {
                var1 = TextUtils.isEmpty(var0);
            } catch (Exception var4) {
                break label24;
            }

            if (var1) {
                return "";
            }
        }

        String var2 = "titav2://";
        if (!var0.startsWith("titav2://")) {
            String var3 = "whalev2://";
            var2 = var0;
            if (!var0.startsWith("whalev2://")) {
                return var2;
            }

            var2 = var3;
        }

        var2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0.replace(var2, "").substring(10), true);
        return var2;
    }



    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, boolean z) {
        // $FF: Couldn't be decompiled
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        Throwable th;
        IOException e2;
        String str2;
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
        } catch (Exception e3) {
        }
        if (z) {
            str = SKUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str);
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayInputStream = new ByteArrayInputStream(zu0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str.getBytes("utf-8")));
            } catch (IOException e4) {
                e = e4;
                byteArrayInputStream = null;
                gZIPInputStream = null;
                try {
                    e.printStackTrace();
                    if (gZIPInputStream != null) {
                    }
                    if (byteArrayInputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                gZIPInputStream = null;
                byteArrayInputStream = null;
                if (gZIPInputStream != null) {
                }
                if (byteArrayInputStream != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                throw th;
            }
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = gZIPInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    str2 = byteArrayOutputStream.toString();
                    try {
                        gZIPInputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                        return str2;
                    } catch (IOException e10) {
                        e2 = e10;
                    }
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        return "";
                    }
                    try {
                        byteArrayOutputStream.close();
                        return "";
                    } catch (IOException e14) {
                        e2 = e14;
                        str2 = "";
                        e2.printStackTrace();
                        return str2;
                    }
                }
            } catch (IOException e15) {
                e = e15;
                gZIPInputStream = null;
                e.printStackTrace();
                if (gZIPInputStream != null) {
                }
                if (byteArrayInputStream != null) {
                }
                if (byteArrayOutputStream != null) {
                }
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream = null;
                if (gZIPInputStream != null) {
                }
                if (byteArrayInputStream != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                throw th;
            }
        } catch (IOException e16) {
            e = e16;
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
            gZIPInputStream = null;
            e.printStackTrace();
            if (gZIPInputStream != null) {
            }
            if (byteArrayInputStream != null) {
            }
            if (byteArrayOutputStream != null) {
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            gZIPInputStream = null;
            byteArrayInputStream = null;
            if (gZIPInputStream != null) {
            }
            if (byteArrayInputStream != null) {
            }
            if (byteArrayOutputStream != null) {
            }
            try {
                throw th;
            } catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }

        return null;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        // $FF: Couldn't be decompiled
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        String str2 = "";
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Wwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("whalev2://");
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(SKUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(10));
        if (!(str == null || str.length() == 0)) {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(str.getBytes());
                    gZIPOutputStream.close();
                    str2 = zu0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteArrayOutputStream.toByteArray());
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } catch (IOException e3) {
                    e = e3;
                    try {
                        e.printStackTrace();
                        if (byteArrayOutputStream != null) {
                        }
                        str2 = "";
                        str = SKUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str2);
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(str);
                        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.toString();
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        if (byteArrayOutputStream != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
//                    th = th2;
                    if (byteArrayOutputStream != null) {
                    }
//                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                byteArrayOutputStream = null;
                e.printStackTrace();
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                str2 = "";
                str = SKUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str2);
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(str);
                return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.toString();
            } catch (Throwable th3) {
//                th = th3;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
//                throw th;
            }
            str = SKUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str2);
        }
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(str);
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.toString();
    }



}
