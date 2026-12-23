// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hb;

import ax.bb.a;
import ax.eb.b;
import ax.gb.b;
import java.util.List;

public class a implements b {

    private static final String b = "a";
    List a;

    public a(a p0, b p1) {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        int var4 = Log.i(a.b, "Found a device without partition table, yay!");
        long var5 = p1.b();
        int var6 = p0.b();
        long var7 = p1.b();
        int var8 = p0.b();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 7]
        }
        int var12 = Log.w(a.b, "fs capacity is not multiple of block size");
        int var13 = p1.a();
        new c(var13, 0, r2);
        boolean var15 = new Object().a.add(new c(var13, 0, r2));
        return;
    }

    public List a() {
        return this.a;
    }
}
