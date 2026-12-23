// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

public final class d implements b {

    public final Object a;
    public final Object b;

    public d(Context p0) {
        new Object();
        k.g(p0);
        Resources var3 = p0.getResources();
        new Object().a = var3;
        String var5 = var3.getResourcePackageName(2131951780);
        new Object().b = var5;
        return;
    }

    public d(WorkDatabase_Impl p0) {
        new Object();
        new Object().a = p0;
        new m(p0);
        new Object().b = new m(p0);
        return;
    }

    public ArrayList a(String p0) {
        k var1 = k.c(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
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

    public void b(a p0) {
        this.a.b();
        this.a.c();
        this.b.e(p0);
        this.a.m();
        this.a.j();
        return;
        this.a.j();
        throw p0;
    }

    public boolean c(String p0) {
        k var1 = k.c(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.a.b();
        Cursor var8 = this.a.k(var1);
        boolean var9 = var8.moveToFirst();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 14]
        }
        int var13 = var8.getInt(0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        var8.close();
        var1.d();
        return 0;
        var8.close();
        var1.d();
        throw var13;
    }

    public boolean d(String p0) {
        k var1 = k.c(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.a.b();
        Cursor var8 = this.a.k(var1);
        boolean var9 = var8.moveToFirst();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 14]
        }
        int var13 = var8.getInt(0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        var8.close();
        var1.d();
        return 0;
        var8.close();
        var1.d();
        throw var13;
    }

    public String e(String p0) {
        int var1 = this.a.getIdentifier(p0, "string", this.b);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = this.a.getString(0);
        return var6;
    }
}
