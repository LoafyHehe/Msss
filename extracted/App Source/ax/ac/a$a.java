// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ac.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ac;

public final class a$a {

    public final String a;
    public final boolean b;

    @Deprecated
    public a$a(String p0, boolean p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final String toString() {
        String var1 = String.valueOf(this.a);
        int var2 = var1.length();
        new StringBuilder(var2);
        StringBuilder var4 = new StringBuilder(var2).append("{");
        StringBuilder var5 = new StringBuilder(var2).append(this.a);
        StringBuilder var6 = new StringBuilder(var2).append("}");
        StringBuilder var7 = new StringBuilder(var2).append(this.b);
        String var8 = new StringBuilder(var2).toString();
        return var8;
    }
}
