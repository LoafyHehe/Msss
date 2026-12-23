// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.r;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.Session;

class f0$h extends r {

    Session b;

    public f0$h(Session p0) {
        super();
        this.b = p0;
        return;
    }

    public void c(Object p0) {
        this.g(p0);
        return;
    }

    public Object d() {
        ChannelSftp var1 = this.h();
        return var1;
    }

    public ChannelSftp f() {
        Object var1 = super.a();
        boolean var2 = var1.r();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        ChannelSftp var6 = this.h();
        boolean var7 = var6.s();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 5]
        }
        var6.c();
        return var6;
        var6.printStackTrace();
        b var14 = c.h();
        b var15 = var14.f();
        b var16 = var15.d("SFTP CHANNEL OPEN ERROR 1");
        b var17 = var16.l(var6);
        var17.h();
        k0 var19 = new k0("Could not acquire channel", var6);
        throw var19;
    }

    public void g(ChannelSftp p0) {
        p0.f();
        return;
    }

    public ChannelSftp h() {
        Channel var1 = this.b.K("sftp");
        return var1;
        b var3 = c.h();
        b var4 = var3.f();
        b var5 = var4.d("SFTP CHANNEL OPEN ERROR 2");
        b var6 = var5.l(var1);
        var6.h();
        k0 var8 = new k0("Could not open channel", var1);
        throw var8;
    }

    public void i(ChannelSftp p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 12]
        }
        Logger var4 = f0.s0();
        var4.severe("Null channel object error");
        return;
        boolean var7 = var4.s();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        super.e(var4);
        return;
    }
}
