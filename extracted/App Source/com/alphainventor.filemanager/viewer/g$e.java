// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p1 > 0) {
            Object var1 = this.d.get((p1 + p1));
            boolean var2 = var1.a();
            if (var2) {
            } else {
            }
            p0.v.setVisibility(4);
        }
        return;
    }

    public void L(g$d p0) {
        p0.u.setText(2131952023);
        int var1 = this.d.size();
        if (0 < var1) {
            Object var2 = this.d.get(0);
            boolean var3 = var2.a();
            if (var3) {
            } else {
                continue;
            }
        }
        if (1 != 0) {
        } else {
        }
        p0.v.setVisibility(4);
        g$e$a var4 = new g$e$a(this);
        p0.a.setOnClickListener(var4);
        return;
    }

    public void N(String p0) {
        g$h var1 = g.c(this.h);
        if (var1 != null) {
            g$h var2 = g.c(this.h);
            var2.a(true);
        }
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
