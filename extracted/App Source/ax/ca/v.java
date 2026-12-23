// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class v extends k1 {

    protected final String b;
    protected final String c;

    public v(boolean p0, String p1, String p2) {
        new k1(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 50]
        }
        boolean var5 = Pattern.matches("[-_0-9a-zA-Z:]+", p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 36]
        }
        new k1(p0).b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 29]
        }
        int var13 = p2.length();
        if (var13 < 40) {
            // jump to target [offset 15]
        }
        int var17 = p2.length();
        if (var17 > 40) {
            // jump to target [offset 3]
        }
        g.l("String 'modifiedBy' is longer than 40");
        throw 0;
        g.l("String 'modifiedBy' is shorter than 40");
        throw 0;
        new k1(p0).c = p2;
        return;
        g.l("String 'parentSharedFolderId' does not match pattern");
        throw 0;
        g.l("Required value for 'parentSharedFolderId' is null");
        throw 0;
    }

    public String a() {
        String var1 = v$a.b.j(this, 1);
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
            // jump to target [offset 37]
        }
        if (this.a != p0.a) {
            // jump to target [offset 29]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var21 = this.b.equals(p0.b);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 17]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var31 = this.c.equals(p0.c);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.b;
        array[idx] = this.c;
        int var3 = Arrays.hashCode(new Object[2]);
        int var4 = super.hashCode();
        return var4;
    }

    public String toString() {
        String var1 = v$a.b.j(this, 0);
        return var1;
    }
}
