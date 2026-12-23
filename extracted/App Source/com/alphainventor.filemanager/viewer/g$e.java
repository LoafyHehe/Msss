// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.g$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import java.util.List;

public final class g$e extends g$g {

    final g h;

    public g$e(g p0, Context p1, g$c p2) {
        this.h = p0;
        super(p0, p1, p2);
        return;
    }

    public void K(g$d p0, int p1) {
        super.K(p0, p1);
        if (p1 <= 0) {
            // jump to target [offset 26]
        }
        Object var5 = this.d.get(p1);
        boolean var6 = var5.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        p0.v.setVisibility(4);
        return;
    }

    public void L(g$d p0) {
        p0.u.setText(2131952023);
        int var2 = this.d.size();
        if (0 >= var2) {
            // jump to target [offset 21]
        }
        Object var6 = this.d.get(0);
        boolean var7 = var6.a();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        p0.v.setVisibility(4);
        g$e$a var15 = new g$e$a(this);
        p0.a.setOnClickListener(var15);
        return;
    }

    public void N(String p0) {
        g$h var1 = g.c(this.h);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        g$h var5 = g.c(this.h);
        var5.a(1);
        return;
    }

    public void O(List p0) {
        this.d = p0;
        return;
    }

    public void w(RecyclerView$e0 p0, int p1) {
        this.K(p0, p1);
        return;
    }
}
