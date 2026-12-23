// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import androidx.work.impl.WorkDatabase_Impl;
import ax.eg.a;
import ax.f6.r;
import ax.wc.q0;
import java.util.ArrayList;
import java.util.EnumMap;

public final class n implements a, r, q0 {

    public final Object X;
    public final byte q;

    public n(byte p0) {
        this.q = p0;
        switch (p0) { /* cases omitted */ }
        super();
        EnumMap var1 = new EnumMap(k4.class);
        this.X = var1;
        return;
        super();
        n var2 = new n();
        this.X = var2;
        return;
    }

    public n(WorkDatabase_Impl p0) {
        this.q = 2;
        super();
        this.X = p0;
        m var1 = new m(p0);
        return;
    }

    public n(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public n(EnumMap p0) {
        this.q = 0;
        super();
        EnumMap var1 = new EnumMap(k4.class);
        this.X = var1;
        var1.putAll(p0);
        return;
    }

    public Object a() {
        f var1 = new f(this.X.q);
        return var1;
    }

    public void b(Bundle p0) {
        this.X.e("clx", "_ae", p0);
        return;
    }

    public ArrayList c(String p0) {
        k var1 = k.c(1, "SELECT name FROM workname WHERE work_spec_id=?");
        if (p0 == null) {
            var1.j0(1);
        } else {
            var1.u(1, p0);
        }
        this.X.b();
        Cursor var2 = this.X.k(var1);
        int var3 = var2.getCount();
        ArrayList var4 = new ArrayList(var3);
        boolean var5 = var2.moveToNext();
        if (var5) {
            boolean var6 = var2.isNull(0);
            if (var6) {
            } else {
                String var7 = var2.getString(0);
            }
            boolean var8 = var4.add(var7);
            continue;
        } else {
            var2.close();
            var1.d();
            return var4;
        }
        var2.close();
        var1.d();
        throw var9;
    }

    public void d(k4 p0, int p1) {
        if (p1 != -30) {
            if (p1 != -20) {
                if (p1 != -10) {
                    if (p1 == 0) { break; }
                    if (p1 != 30) {
                    } else {
                    }
                }
            }
        }
        Object var1 = this.X.put(p0, m.q0);
        return;
    }

    public void e(k4 p0, m p1) {
        Object var1 = this.X.put(p0, p1);
        return;
    }

    public String toString() {
        switch (this.q) { /* cases omitted */ }
        String var1 = super.toString();
        return var1;
        StringBuilder var2 = new StringBuilder("1");
        k4[] var3 = k4.values();
        if (0 < var3.length) {
            Object var4 = this.X.get(var3[0]);
            if (var4 == null) {
            }
            var2.append(var4.q);
            continue;
        }
        String var5 = var2.toString();
        return var5;
    }
}
