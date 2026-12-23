// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (p1 == null || p1 == 0) {
            // jump to target [offset 40]
        }
        boolean var4 = p1.pingBinder();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 34]
        }
        a var8 = a$a.n(p1);
        c.h(this.q, var8);
        l$a var10 = c.e(this.q);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 17]
        }
        l$a var14 = c.e(this.q);
        var14.b();
        l$a var16 = c.f(this.q, 0);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        c.i(this.q);
        return;
    }
}
