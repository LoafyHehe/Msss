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
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public final String toString() {
        String var1 = String.valueOf(this.a);
        int var2 = var1.length();
        StringBuilder var3 = new StringBuilder((var2 + var2));
        var3.append("{");
        var3.append(this.a);
        var3.append("}");
        var3.append(this.b);
        String var4 = var3.toString();
        return var4;
    }
}
