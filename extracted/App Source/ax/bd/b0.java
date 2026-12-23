// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class b0 extends g4 {

    public long Y;
    public String Z;

    public final boolean j() {
        Calendar var1 = Calendar.getInstance();
        int var2 = var1.get(15);
        int var3 = var1.get(16);
        this.Y = var3;
        Locale var5 = Locale.getDefault();
        String var6 = var5.getLanguage();
        String var7 = var6.toLowerCase(Locale.ENGLISH);
        String var8 = var5.getCountry();
        String var9 = var8.toLowerCase(Locale.ENGLISH);
        String var10 = String.valueOf(var7);
        int var11 = var10.length();
        String var12 = String.valueOf(var9);
        int var13 = var12.length();
        StringBuilder var14 = new StringBuilder(var11);
        String var15 = a0.c(var14, var7, "-", var9);
        this.Z = var15;
        return 0;
    }

    public final long m() {
        this.k();
        return this.Y;
    }

    public final String n() {
        this.k();
        return this.Z;
    }
}
