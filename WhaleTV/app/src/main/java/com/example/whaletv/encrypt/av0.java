package com.example.whaletv.encrypt;

public abstract class av0 {
    public int Wwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwww;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public av0(int var1, int var2, int var3, int var4) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = var1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = var2;
        if (var3 > 0 && var4 > 0) {
            var1 = var3 / var2 * var2;
        } else {
            var1 = 0;
        }

        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = var1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = var4;
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var1, int var2, int var3) {
        byte[] var4 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        byte var5 = 0;
        int var6 = 0;
        if (var4 != null) {
            if (var4 != null) {
                var6 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww - this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
            }

            var3 = Math.min(var6, var3);
            System.arraycopy(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww, var1, var2, var3);
            var2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww + var3;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = var2;
            if (var2 >= this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
            }

            return var3;
        } else {
            byte var7 = var5;
            if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwww) {
                var7 = -1;
            }

            return var7;
        }
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var1, int var2, int var3);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int var1) {
        byte[] var2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (var2 == null || var2.length < this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww + var1) {
            var2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (var2 == null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new byte[8192];
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
            } else {
                byte[] var3 = new byte[var2.length * 2];
                System.arraycopy(var2, 0, var3, 0, var2.length);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = var3;
            }
        }

    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] var1, int var2, int var3);
}

