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
        if (!var1) {
            boolean var2 = "application/x-emsg".equals(p0.o);
            if (!var2) {
                boolean var3 = "application/x-scte35".equals(p0.o);
                if (!var3) {
                    boolean var4 = "application/x-icy".equals(p0.o);
                    if (!var4) {
                        boolean var5 = "application/vnd.dvb.ait".equals(p0.o);
                        if (var5) {
                        } else {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public a b(s p0) {
        if (p0.o != null) {
            int var1 = p0.o.hashCode();
            switch (var1) { /* cases omitted */ }
            boolean var2 = p0.o.equals("application/x-scte35");
            if (!var2) {
            } else {
                boolean var3 = p0.o.equals("application/x-emsg");
                if (!var3) {
                } else {
                    boolean var4 = p0.o.equals("application/id3");
                    if (!var4) {
                    } else {
                        boolean var5 = p0.o.equals("application/x-icy");
                        if (!var5) {
                        } else {
                            boolean var6 = p0.o.equals("application/vnd.dvb.ait");
                            if (!var6) {
                            } else {
                            }
                        }
                    }
                }
            }
            switch (0) { /* cases omitted */ }
            c var7 = new c();
            return var7;
            b var8 = new b();
            return var8;
            g var9 = new g();
            return var9;
            a var10 = new a();
            return var10;
            b var11 = new b();
            return var11;
        }
        String var12 = e.a("Attempted to create decoder for unsupported MIME type: ", p0.o);
        g.l(var12);
        return null;
    }
}
