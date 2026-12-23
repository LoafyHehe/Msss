// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.g$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import ax.j2.m0;
import java.util.List;

public final class g$b extends g$g {

    final g h;

    public g$b(g p0, Context p1, g$c p2) {
        this.h = p0;
        super(p0, p1, p2);
        return;
    }

    private boolean O(m0 p0) {
        int var1 = this.d.size();
        if (0 >= var1) {
            // jump to target [offset 29]
        }
        Object var5 = this.d.get(0);
        k0 var6 = var5.a.a();
        boolean var7 = p0.D.containsKey(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void L(g$d p0) {
        p0.u.setText(2131952022);
        d0 var2 = this.h.h();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        Object var7 = a.e(var2);
        m0 var8 = var7.j0();
        boolean var9 = this.O(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        p0.v.setVisibility(0);
        g$b$a var14 = new g$b$a(this, var2);
        p0.a.setOnClickListener(var14);
        return;
    }

    public void N(String p0) {
        return;
    }

    public void P(List p0) {
        this.d = p0;
        return;
    }
}
