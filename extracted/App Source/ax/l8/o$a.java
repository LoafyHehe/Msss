// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.o$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

final class o$a implements Appendable {

    private boolean X;
    private final Appendable q;

    public o$a(Appendable p0) {
        new Object();
        new Object().X = 1;
        new Object().q = p0;
        return;
    }

    private CharSequence a(CharSequence p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return "";
    }

    public Appendable append(char p0) {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 11]
        }
        this.X = 0;
        Appendable var5 = this.q.append("  ");
        if (p0 != 10) {
            // jump to target [offset 3]
        }
        this.X = 1;
        Appendable var10 = this.q.append(p0);
        return this;
    }

    public Appendable append(CharSequence p0) {
        CharSequence var1 = this.a(p0);
        int var2 = var1.length();
        Appendable var3 = this.append(var1, 0, var2);
        return var3;
    }

    public Appendable append(CharSequence p0, int p1, int p2) {
        CharSequence var1 = this.a(p0);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 11]
        }
        this.X = 0;
        Appendable var6 = this.q.append("  ");
        int var7 = var1.length();
        if (var7 <= 0) {
            // jump to target [offset 13]
        }
        char var11 = var1.charAt(var7);
        if (var11 != 10) {
            // jump to target [offset 3]
        }
        this.X = 1;
        Appendable var16 = this.q.append(var1, p1, p2);
        return this;
    }
}
