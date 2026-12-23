// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.g$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.view.ViewGroup;
import java.util.List;

public abstract class g$g extends RecyclerView$f {

    protected List d;
    protected Context e;
    protected g$c f;
    final g g;

    public g$g(g p0, Context p1, g$c p2) {
        this.g = p0;
        super();
        ArrayList var3 = new ArrayList();
        this.d = var3;
        this.e = p1;
        this.f = p2;
        return;
    }

    public void I() {
        this.d = Collections.EMPTY_LIST;
        return;
    }

    public Context J() {
        return this.e;
    }

    public void K(g$d p0, int p1) {
        d0 var1 = this.g.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        this.L(p0);
        return;
        Object var11 = this.d.get(p1);
        k0 var12 = var11.a.a();
        m0 var13 = var1.j0();
        Object var14 = var13.D.get(var12);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 9]
        }
        boolean var18 = var11.a();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        p0.u.setText(var11.c);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        p0.v.setVisibility(4);
        g$g$a var27 = new g$g$a(this, var1, var11);
        p0.a.setOnClickListener(var27);
        return;
    }

    public abstract void L(g$d p0);

    public g$d M(ViewGroup p0, int p1) {
        Context var1 = this.J();
        LayoutInflater var2 = LayoutInflater.from(var1);
        View var3 = var2.inflate(2131558538, p0, 0);
        g$d var4 = new g$d(var3);
        return var4;
    }

    public abstract void N(String p0);

    public int i() {
        boolean var1 = this.d.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var6 = this.d.size();
        return var6;
    }

    public void w(RecyclerView$e0 p0, int p1) {
        this.K(p0, p1);
        return;
    }

    public RecyclerView$e0 y(ViewGroup p0, int p1) {
        g$d var1 = this.M(p0, p1);
        return var1;
    }
}
