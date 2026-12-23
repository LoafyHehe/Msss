// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.b$t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import java.util.List;

class b$t {

    b$e a;
    String b;
    List c;
    List d;

    public b$t(b$e p0, String p1) {
        new Object();
        new Object().a = 0;
        new Object().b = 0;
        new Object().c = 0;
        new Object().d = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        new Object().a = b$e.q;
        new Object().b = p1;
        return;
    }

    public void a(String p0, b$c p1, String p2) {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.c = new ArrayList();
        new b$b(p0, p1, p2);
        boolean var7 = new ArrayList().add(new b$b(p0, p1, p2));
        return;
    }

    public void b(b$g p0) {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.d = new ArrayList();
        boolean var6 = new ArrayList().add(p0);
        return;
    }

    public String toString() {
        new StringBuilder();
        if (this.a != b$e.X) {
            // jump to target [offset 8]
        }
        StringBuilder var5 = new StringBuilder().append("> ");
        if ("> " != b$e.Y) {
            // jump to target [offset 7]
        }
        StringBuilder var9 = new StringBuilder().append("+ ");
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var13 = new StringBuilder().append("*");
        if (this.c == null || this.c == 0) {
            // jump to target [offset 86]
        }
        Iterator var17 = this.c.iterator();
        boolean var18 = var17.hasNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 76]
        }
        Object var22 = var17.next();
        StringBuilder var23 = new StringBuilder().append(91);
        StringBuilder var24 = new StringBuilder().append(var22.a);
        int var25 = var22.b.ordinal();
        if (b$a.a[idx] == 1) {
            // jump to target [offset 31]
        }
        if (b$a.a[idx] == 2) {
            // jump to target [offset 17]
        }
        if (b$a.a[idx] == 3) {
            // jump to target [offset 3]
        }
        StringBuilder var35 = new StringBuilder().append("|=");
        StringBuilder var36 = new StringBuilder().append(var22.c);
        StringBuilder var37 = new StringBuilder().append("~=");
        StringBuilder var38 = new StringBuilder().append(var22.c.c);
        StringBuilder var39 = new StringBuilder().append(61);
        StringBuilder var40 = new StringBuilder().append(var22.c.c.c);
        StringBuilder var41 = new StringBuilder().append(93);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 27]
        }
        Iterator var45 = this.d.iterator();
        boolean var46 = var45.hasNext();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 17]
        }
        Object var50 = var45.next();
        StringBuilder var51 = new StringBuilder().append(58);
        StringBuilder var52 = new StringBuilder().append(var50);
        String var53 = new StringBuilder().toString();
        return var53;
    }
}
