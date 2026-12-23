// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

class f0$a implements Runnable {

    final f0 q;

    public f0$a(f0 p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        Object var1 = f0.p0(this.q);
        boolean var2 = f0.q0(this.q);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 19]
        }
        Logger var6 = f0.s0();
        var6.fine("SFTP session idle timeout disconnect");
        f0.t0(this.q);
        return;
        throw this.q;
    }
}
