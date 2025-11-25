package com.example.whaletv.encrypt;




public class zu0 extends av0 {
    public static final byte[] Wwwwwwwwwwwwwww = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};
    public static final byte[] Wwwwwwwwwwwwwwww = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    public static final byte[] Wwwwwwwwwwwwwwwww = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] Wwwwwwwwwwwwwwwwww = new byte[]{13, 10};
    public int Wwwwwwwwwwwwwwwwwww;
    public final int Wwwwwwwwwwwwwwwwwwww;
    public final int Wwwwwwwwwwwwwwwwwwwww;
    public final byte[] Wwwwwwwwwwwwwwwwwwwwww;
    public final byte[] Wwwwwwwwwwwwwwwwwwwwwww;
    public final byte[] Wwwwwwwwwwwwwwwwwwwwwwww;

    public zu0(int var1, byte[] var2, boolean var3) {
        super(3, 4, var1, var2 == null ? 0 :  var2.length);
        int var4;
        if (var2 == null) {
            var4 = 0;
        } else {
            var4 = var2.length;
        }

        label56: {

            this.Wwwwwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwww;
            if (var2 != null) {
                int var5 = var2.length;
                var4 = 0;

                byte[] var7;
                boolean var8;
                label52: {
                    while(true) {
                        if (var4 >= var5) {
                            var8 = false;
                            break label52;
                        }

                        byte var6 = var2[var4];
                        if (61 == var6) {
                            break;
                        }

                        boolean var9;
                        label48: {
                            if (var6 >= 0) {
                                var7 = this.Wwwwwwwwwwwwwwwwwwwwwww;
                                if (var6 < var7.length && var7[var6] != -1) {
                                    var9 = true;
                                    break label48;
                                }
                            }

                            var9 = false;
                        }

                        if (var9) {
                            break;
                        }

                        ++var4;
                    }

                    var8 = true;
                }

                if (var8) {
                    throw new IllegalArgumentException(Wwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("lineSeparator must not contain base64 characters: [", r40.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var2), "]"));
                }

                if (var1 > 0) {
                    this.Wwwwwwwwwwwwwwwwwwww = var2.length + 4;
                    var7 = new byte[var2.length];
                    this.Wwwwwwwwwwwwwwwwwwwwww = var7;
                    System.arraycopy(var2, 0, var7, 0, var2.length);
                    break label56;
                }
            }

            this.Wwwwwwwwwwwwwwwwwwww = 4;
            this.Wwwwwwwwwwwwwwwwwwwwww = null;
        }

        this.Wwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwww - 1;
        if (var3) {
            var2 = Wwwwwwwwwwwwwwww;
        } else {
            var2 = Wwwwwwwwwwwwwwwww;
        }

        this.Wwwwwwwwwwwwwwwwwwwwwwww = var2;
    }


    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var0) {
        zu0 var1 = new zu0(0, Wwwwwwwwwwwwwwwwww, false);
        var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
        var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
        var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
        var1.Wwwwwwwwwwwwwwwwwwwwwwwwww = 0;
        var1.Wwwwwwwwwwwwwwwwwwwwwwwww = 0;
        var1.Wwwwwwwwwwwwwwwwwwwwwwwwwww = false;
        byte[] var2 = var0;
        if (var0 != null) {
            if (var0.length == 0) {
                var2 = var0;
            } else {
                var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0, 0, var0.length);
                var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0, 0, -1);
                int var3 = var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                var2 = new byte[var3];
                var1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var2, 0, var3);
            }
        }

        return var2;
    }


    @Override
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var1, int var2, int var3) {
        if (!super.Wwwwwwwwwwwwwwwwwwwwwwwwwww) {
            byte[] var4;
            int var5;
            int var6;
            if (var3 < 0) {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwww = true;
                if (super.Wwwwwwwwwwwwwwwwwwwwwwwww == 0 && super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 0) {
                    return;
                }

                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwww);
                var2 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                var3 = super.Wwwwwwwwwwwwwwwwwwwwwwwww;
                if (var3 != 1) {
                    if (var3 == 2) {
                        var4 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                        var5 = var2 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var5;
                        var1 = this.Wwwwwwwwwwwwwwwwwwwwwwww;
                        var3 = this.Wwwwwwwwwwwwwwwwwww;
                        var4[var2] = var1[var3 >> 10 & 63];
                        var6 = var5 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var6;
                        var4[var5] = var1[var3 >> 4 & 63];
                        var5 = var6 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var5;
                        var4[var6] = var1[var3 << 2 & 63];
                        if (var1 == Wwwwwwwwwwwwwwwww) {
                            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var5 + 1;
                            var4[var5] = 61;
                        }
                    }
                } else {
                    var4 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    var6 = var2 + 1;
                    super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var6;
                    var1 = this.Wwwwwwwwwwwwwwwwwwwwwwww;
                    var5 = this.Wwwwwwwwwwwwwwwwwww;
                    var4[var2] = var1[var5 >> 2 & 63];
                    var3 = var6 + 1;
                    super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var3;
                    var4[var6] = var1[var5 << 4 & 63];
                    if (var1 == Wwwwwwwwwwwwwwwww) {
                        var6 = var3 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var6;
                        var4[var3] = 61;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var6 + 1;
                        var4[var6] = 61;
                    }
                }

                var6 = super.Wwwwwwwwwwwwwwwwwwwwwwwwww;
                var3 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                var2 = var3 - var2 + var6;
                super.Wwwwwwwwwwwwwwwwwwwwwwwwww = var2;
                if (super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww > 0 && var2 > 0) {
                    var1 = this.Wwwwwwwwwwwwwwwwwwwwww;
                    System.arraycopy(var1, 0, super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, var3, var1.length);
                    super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww += this.Wwwwwwwwwwwwwwwwwwwwww.length;
                }
            } else {
                for(var6 = 0; var6 < var3; ++var2) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwww);
                    super.Wwwwwwwwwwwwwwwwwwwwwwwww = (super.Wwwwwwwwwwwwwwwwwwwwwwwww + 1) % 3;
                    byte var7 = var1[var2];
                    var5 = var7;
                    if (var7 < 0) {
                        var5 = var7 + 256;
                    }

                    var5 += this.Wwwwwwwwwwwwwwwwwww << 8;
                    this.Wwwwwwwwwwwwwwwwwww = var5;
                    if (super.Wwwwwwwwwwwwwwwwwwwwwwwww == 0) {
                        var4 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                        int var10 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                        int var8 = var10 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var8;
                        byte[] var9 = this.Wwwwwwwwwwwwwwwwwwwwwwww;
                        var4[var10] = var9[var5 >> 18 & 63];
                        var10 = var8 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var10;
                        var4[var8] = var9[var5 >> 12 & 63];
                        var8 = var10 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var8;
                        var4[var10] = var9[var5 >> 6 & 63];
                        var10 = var8 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var10;
                        var4[var8] = var9[var5 & 63];
                        var5 = super.Wwwwwwwwwwwwwwwwwwwwwwwwww + 4;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwww = var5;
                        var8 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                        if (var8 > 0 && var8 <= var5) {
                            var9 = this.Wwwwwwwwwwwwwwwwwwwwww;
                            System.arraycopy(var9, 0, var4, var10, var9.length);
                            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww += this.Wwwwwwwwwwwwwwwwwwwwww.length;
                            super.Wwwwwwwwwwwwwwwwwwwwwwwwww = 0;
                        }
                    }

                    ++var6;
                }
            }

        }
    }

    @Override
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var1, int var2, int var3) {
        if (!super.Wwwwwwwwwwwwwwwwwwwwwwwwwww) {
            if (var3 < 0) {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwww = true;
            }

            int var4;
            for(var4 = 0; var4 < var3; ++var2) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwww);
                byte var5 = var1[var2];
                if (var5 == 61) {
                    super.Wwwwwwwwwwwwwwwwwwwwwwwwwww = true;
                    break;
                }

                if (var5 >= 0) {
                    byte[] var6 = Wwwwwwwwwwwwwww;
                    if (var5 < var6.length) {
                        var5 = var6[var5];
                        if (var5 >= 0) {
                            int var7 = (super.Wwwwwwwwwwwwwwwwwwwwwwwww + 1) % 4;
                            super.Wwwwwwwwwwwwwwwwwwwwwwwww = var7;
                            int var9 = (this.Wwwwwwwwwwwwwwwwwww << 6) + var5;
                            this.Wwwwwwwwwwwwwwwwwww = var9;
                            if (var7 == 0) {
                                var6 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                                int var8 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                                var7 = var8 + 1;
                                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var7;
                                var6[var8] = (byte)(var9 >> 16 & 255);
                                var8 = var7 + 1;
                                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var8;
                                var6[var7] = (byte)(var9 >> 8 & 255);
                                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var8 + 1;
                                var6[var8] = (byte)(var9 & 255);
                            }
                        }
                    }
                }

                ++var4;
            }

            if (super.Wwwwwwwwwwwwwwwwwwwwwwwwwww && super.Wwwwwwwwwwwwwwwwwwwwwwwww != 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwww);
                var2 = super.Wwwwwwwwwwwwwwwwwwwwwwwww;
                if (var2 != 2) {
                    if (var2 == 3) {
                        var4 = this.Wwwwwwwwwwwwwwwwwww >> 2;
                        this.Wwwwwwwwwwwwwwwwwww = var4;
                        var1 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                        var2 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                        var3 = var2 + 1;
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var3;
                        var1[var2] = (byte)(var4 >> 8 & 255);
                        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = var3 + 1;
                        var1[var3] = (byte)(var4 & 255);
                    }
                } else {
                    var2 = this.Wwwwwwwwwwwwwwwwwww >> 4;
                    this.Wwwwwwwwwwwwwwwwwww = var2;
                    var1 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    var3 = super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww++;
                    var1[var3] = (byte)(var2 & 255);
                }
            }

        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var0) {
        byte[] var1 = var0;
        if (var0 != null) {
            if (var0.length == 0) {
                var1 = var0;
            } else {
                zu0 var2 = new zu0(0, Wwwwwwwwwwwwwwwwww, false);
                int var3 = var0.length;
                int var4 = var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                long var5 = (long)((var3 + var4 - 1) / var4) * (long)var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                var4 = var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                long var7 = var5;
                if (var4 > 0) {
                    var7 = (long)var4;
                    var7 = var5 + (var7 + var5 - 1L) / var7 * (long)var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                }

                if (var7 > (long)2147483647) {
                    StringBuilder var9 = new StringBuilder();
                    var9.append("Input array too big, the output array would be bigger (");
                    var9.append(var7);
                    var9.append(") than the specified maximum size of ");
                    var9.append(2147483647);
                    throw new IllegalArgumentException(var9.toString());
                }

                var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
                var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
                var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
                var2.Wwwwwwwwwwwwwwwwwwwwwwwwww = 0;
                var2.Wwwwwwwwwwwwwwwwwwwwwwwww = 0;
                var2.Wwwwwwwwwwwwwwwwwwwwwwwwwww = false;
                if (var0.length == 0) {
                    var1 = var0;
                } else {
                    var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0, 0, var0.length);
                    var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var0, 0, -1);
                    var4 = var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww - var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    var1 = new byte[var4];
                    var2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var1, 0, var4);
                }
            }
        }

        return r40.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(var1);
    }
    
    
    
    
    
    
}
