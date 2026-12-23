// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

class b$m implements b$g {

    private boolean a;
    private String b;

    public b$m(boolean p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public boolean a(b$q p0, g$l0 p1) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 7]
        }
        String var7 = p1.o();
        if (p1.b == null || p1.b == 0) {
            // jump to target [offset 40]
        }
        List var11 = p1.b.b();
        Iterator var12 = var11.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 26]
        }
        Object var17 = var12.next();
        if (this.b == null || this.b == 0) {
            // jump to target [offset 12]
        }
        String var21 = var17.o();
        boolean var22 = var21.equals(this.b);
        if (var22 == null || var22 == 0) {
            // jump to target [offset -24]
        }
        if (1 != 1) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public String toString() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        String var4 = e.b("only-of-type <", this.b, ">");
        return var4;
        return "only-child";
    }
}
