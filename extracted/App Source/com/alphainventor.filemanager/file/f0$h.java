// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var2) {
            ChannelSftp var3 = this.h();
        } else {
            boolean var5 = var1.s();
            if (!var5) {
                var1.c();
            }
            return var1;
        }
        var4.printStackTrace();
        b var6 = c.h();
        b var7 = var6.f();
        b var8 = var7.d("SFTP CHANNEL OPEN ERROR 1");
        b var9 = var8.l(var4);
        var9.h();
        k0 var10 = new k0("Could not acquire channel", var4);
        throw var10;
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
        b var6 = var5.l(var2);
        var6.h();
        k0 var7 = new k0("Could not open channel", var2);
        throw var7;
    }

    public void i(ChannelSftp p0) {
        if (p0 == null) {
            Logger var1 = f0.s0();
            var1.severe("Null channel object error");
            return;
        }
        boolean var2 = p0.s();
        if (var2) {
            super.e(p0);
        }
        return;
    }
}
