// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

public final class o implements k {

    public final WorkDatabase_Impl a;
    public final l b;
    public final m c;
    public final n d;

    public o(WorkDatabase_Impl p0) {
        new Object();
        new Object().a = p0;
        new m(p0);
        new Object().b = new m(p0);
        new m(p0, 0);
        new Object().c = new m(p0, 0);
        new n(p0, 0);
        new Object().d = new n(p0, 0);
        return;
    }

    public final ArrayList a() {
        k var1 = k.c(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        this.a.b();
        Cursor var3 = this.a.k(var1);
        int var4 = var3.getCount();
        new ArrayList(var4);
        boolean var6 = var3.moveToNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 20]
        }
        boolean var10 = var3.isNull(0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        String var14 = var3.getString(0);
        boolean var15 = new ArrayList(var4).add(var14);
        var3.close();
        var1.d();
        return new ArrayList(var4);
        var3.close();
        var1.d();
        throw 0;
    }

    public final j b(p p0) {
        k var1 = k.c(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (p0.a != null && p0.a != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0.a);
        var1.L(2, 1, r4);
        this.a.b();
        Cursor var9 = this.a.k(var1);
        int var10 = a.c(var9, "work_spec_id");
        int var11 = a.c(var9, "generation");
        int var12 = a.c(var9, "system_id");
        boolean var13 = var9.moveToFirst();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 30]
        }
        boolean var17 = var9.isNull(var10);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        String var21 = var9.getString(var10);
        int var22 = var9.getInt(var11);
        int var23 = var9.getInt(var12);
        new j(var21, var22, var23);
        var9.close();
        var1.d();
        return new j(var21, var22, var23);
        var9.close();
        var1.d();
        throw var22;
    }

    public final void c(p p0) {
        this.a.b();
        f var2 = this.c.a();
        if (p0.a != null && p0.a != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0.a);
        var2.L(2, 1, r5);
        this.a.c();
        int var10 = var2.z();
        this.a.m();
        this.a.j();
        this.c.c(var2);
        return;
        this.a.j();
        this.c.c(var2);
        throw p0.b;
    }

    public final void d(j p0) {
        this.a.b();
        this.a.c();
        this.b.e(p0);
        this.a.m();
        this.a.j();
        return;
        this.a.j();
        throw p0;
    }

    public final void e(String p0) {
        this.a.b();
        f var2 = this.d.a();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0);
        this.a.c();
        int var9 = var2.z();
        this.a.m();
        this.a.j();
        this.d.c(var2);
        return;
        this.a.j();
        this.d.c(var2);
        throw p0;
    }
}
