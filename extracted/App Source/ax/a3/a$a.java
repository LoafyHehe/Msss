// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a3.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a3;

import ax.j2.s;
import ax.t3.a;

class a$a implements a {

    public a$a() {
        super();
        return;
    }

    public boolean a(s p0) {
        boolean var1 = "application/id3".equals(p0.o);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 37]
        }
        boolean var5 = "application/x-emsg".equals(p0.o);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 29]
        }
        boolean var9 = "application/x-scte35".equals(p0.o);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 21]
        }
        boolean var13 = "application/x-icy".equals(p0.o);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 13]
        }
        boolean var17 = "application/vnd.dvb.ait".equals(p0.o);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public a b(s p0) {
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 99]
        }
        int var4 = p0.o.hashCode();
        boolean var5 = p0.o.equals("application/x-scte35");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        boolean var9 = p0.o.equals("application/x-emsg");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        boolean var13 = p0.o.equals("application/id3");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        boolean var17 = p0.o.equals("application/x-icy");
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        boolean var21 = p0.o.equals("application/vnd.dvb.ait");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        c var25 = new c();
        return var25;
        b var27 = new b();
        return var27;
        g var29 = new g();
        return var29;
        a var31 = new a();
        return var31;
        b var33 = new b();
        return var33;
        String var35 = e.a("Attempted to create decoder for unsupported MIME type: ", var33);
        g.l(var35);
        return 0;
    }
}
