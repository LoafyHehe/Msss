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
        this.Y = (((long) (var3 + var2)) / 60000L);
        Locale var4 = Locale.getDefault();
        String var5 = var4.getLanguage();
        String var6 = var5.toLowerCase(Locale.ENGLISH);
        String var7 = var4.getCountry();
        String var8 = var7.toLowerCase(Locale.ENGLISH);
        String var9 = String.valueOf(var6);
        int var10 = var9.length();
        String var11 = String.valueOf(var8);
        int var12 = var11.length();
        StringBuilder var13 = new StringBuilder(((var10 + 1) + var12));
        String var14 = a0.c(var13, var6, "-", var8);
        this.Z = var14;
        return false;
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
