// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.q0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public final class q0 implements o0 {

    public final WorkDatabase_Impl a;
    public final p0 b;

    public q0(WorkDatabase_Impl p0) {
        new Object();
        new Object().a = p0;
        new m(p0);
        new Object().b = new m(p0);
        new x(p0, 1);
        return;
    }

    public final void a(String p0, LinkedHashSet p1) {
        Iterator var1 = p1.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 38]
        }
        Object var6 = var1.next();
        new n0(var6, p0);
        this.a.b();
        this.a.c();
        this.b.e(new n0(var6, p0));
        this.a.m();
        this.a.j();
        this.a.j();
        throw p0;
        return;
    }

    public final ArrayList b(String p0) {
        k var1 = k.c(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.a.b();
        Cursor var8 = this.a.k(var1);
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
}
