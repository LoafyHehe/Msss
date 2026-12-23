// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (0 < var1) {
            Object var2 = this.d.get(0);
            k0 var3 = var2.a.a();
            boolean var4 = p0.D.containsKey(var3);
            if (var4) {
                return true;
            }
            continue;
        }
        return false;
    }

    public void L(g$d p0) {
        p0.u.setText(2131952022);
        d0 var1 = this.h.h();
        if (var1 == null) {
            return;
        }
        Object var2 = a.e(var1);
        m0 var3 = var2.j0();
        boolean var4 = this.O(var3);
        if (var4) {
        } else {
        }
        p0.v.setVisibility(0);
        g$b$a var5 = new g$b$a(this, var1);
        p0.a.setOnClickListener(var5);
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
