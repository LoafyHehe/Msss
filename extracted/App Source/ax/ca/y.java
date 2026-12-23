// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class y extends k1 {

    protected final String b;
    protected final String c;
    protected final boolean d;
    protected final boolean e;

    public y(boolean p0, String p1, String p2, boolean p3, boolean p4) {
        new k1(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 15]
        }
        boolean var5 = Pattern.matches("[-_0-9a-zA-Z:]+", p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'parentSharedFolderId' does not match pattern");
        throw 0;
        new k1(p0).b = "String 'parentSharedFolderId' does not match pattern";
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        boolean var15 = Pattern.matches("[-_0-9a-zA-Z:]+", p2);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'sharedFolderId' does not match pattern");
        throw 0;
        new k1(p0).c = p2;
        new k1(p0).d = p3;
        new k1(p0).e = p4;
        return;
    }

    public String a() {
        String var1 = y$a.b.j(this, 1);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 51]
        }
        if (this.a != p0.a) {
            // jump to target [offset 43]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        boolean var24 = this.b.equals(p0.b);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 29]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 21]
        }
        boolean var34 = this.c.equals(p0.c);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 15]
        }
        if (this.d != p0.d) {
            // jump to target [offset 9]
        }
        if (this.e != p0.e) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.d);
        Boolean var2 = Boolean.valueOf(this.e);
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = var1;
        array[idx] = var2;
        int var7 = Arrays.hashCode(new Object[4]);
        int var8 = super.hashCode();
        return var8;
    }

    public String toString() {
        String var1 = y$a.b.j(this, 0);
        return var1;
    }
}
