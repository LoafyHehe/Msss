// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.shizuku.c$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

class c$c implements ServiceConnection {

    final c q;

    public c$c(c p0) {
        this.q = p0;
        super();
        return;
    }

    public void onServiceConnected(ComponentName p0, IBinder p1) {
        if (p1 != null) {
            boolean var1 = p1.pingBinder();
            if (var1) {
                a var2 = a$a.n(p1);
                c.h(this.q, var2);
                l$a var3 = c.e(this.q);
                if (var3 != null) {
                    l$a var4 = c.e(this.q);
                    var4.b();
                    l$a var5 = c.f(this.q, null);
                }
            }
        }
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        c.i(this.q);
        return;
    }
}
