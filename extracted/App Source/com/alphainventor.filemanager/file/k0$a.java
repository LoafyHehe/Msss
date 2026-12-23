// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.k0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.q7.o;

class k0$a extends o {

    Context h;
    c$a i;
    k0 j;
    String k;

    public k0$a(Context p0, k0 p1, c$a p2) {
        super(o$e.X);
        this.h = p0;
        this.i = p2;
        this.j = p1;
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Boolean w(String[] p0) {
        q var1 = q.i();
        boolean var2 = var1.e(this.h);
        q var3 = q.i();
        e var4 = var3.k();
        this.j.q0(var4);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        return Boolean.FALSE;
        return Boolean.TRUE;
        return Boolean.FALSE;
        int var12 = Boolean.FALSE.a();
        if (var12 != 7) {
            // jump to target [offset 25]
        }
        String var16 = this.h.getString(2131952484);
        new Object[1][0] = var16;
        String var18 = this.h.getString(2131952477, new Object[1]);
        this.k = 0;
        return Boolean.FALSE;
        String var21 = this.h.getString(2131952670);
        this.k = var21;
        return Boolean.FALSE;
    }

    public void x(Boolean p0) {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 22]
        }
        boolean var4 = p0.booleanValue();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 8]
        }
        this.i.W(1, 0);
        return;
        this.i.W(0, this.k);
        return;
    }
}
