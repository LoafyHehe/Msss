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
        new Object();
        new EnumMap(k4.class);
        new Object().X = new EnumMap(k4.class);
        return;
        new Object();
        new n();
        new Object().X = new n();
        return;
    }

    public n(WorkDatabase_Impl p0) {
        this.q = 2;
        new Object();
        new Object().X = p0;
        new m(p0);
        return;
    }

    public n(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public n(EnumMap p0) {
        this.q = 0;
        new Object();
        new EnumMap(k4.class);
        new Object().X = new EnumMap(k4.class);
        new EnumMap(k4.class).putAll(p0);
        return;
    }

    public Object a() {
        new f(this.X.q);
        return new f(this.X.q);
    }

    public void b(Bundle p0) {
        this.X.e("clx", "_ae", p0);
        return;
    }

    public ArrayList c(String p0) {
        k var1 = k.c(1, "SELECT name FROM workname WHERE work_spec_id=?");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.X.b();
        Cursor var8 = this.X.k(var1);
        int var9 = var8.getCount();
        new ArrayList(var9);
        boolean var11 = var8.moveToNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 21]
        }
        boolean var15 = var8.isNull(0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 4]
        }
        String var19 = var8.getString(0);
        boolean var20 = new ArrayList(var9).add(var19);
        var8.close();
        var1.d();
        return new ArrayList(var9);
        var8.close();
        var1.d();
        throw new ArrayList(var9);
    }

    public void d(k4 p0, int p1) {
        if (p1 == -30) {
            // jump to target [offset 28]
        }
        if (p1 == -20) {
            // jump to target [offset 21]
        }
        if (p1 == -10) {
            // jump to target [offset 14]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 15]
        }
        if (p1 == 30) {
            // jump to target [offset 5]
        }
        Object var16 = this.X.put(p0, m.q0);
        return;
    }

    public void e(k4 p0, m p1) {
        Object var1 = this.X.put(p0, p1);
        return;
    }

    public String toString() {
        String var1 = super.toString();
        return var1;
        new StringBuilder("1");
        k4[] var4 = k4.values();
        if (0 >= r2) {
            // jump to target [offset 26]
        }
        Object var8 = this.X.get(var4[idx]);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var12 = new StringBuilder("1").append(m.X.q);
        String var13 = new StringBuilder("1").toString();
        return var13;
    }
}
