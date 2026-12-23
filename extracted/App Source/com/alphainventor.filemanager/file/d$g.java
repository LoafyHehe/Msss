// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ab.a;

public class d$g extends a {

    Throwable r0;

    public d$g(int p0) {
        super(p0);
        return;
    }

    public int read() {
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 22]
        }
        int var4 = super.read();
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 4]
        }
        return var4;
        IOException var9 = new IOException("Error raised", this.r0);
        throw var9;
        IOException var11 = new IOException("Error raised", var9);
        throw var11;
        throw var9;
    }

    public void x(Throwable p0) {
        this.r0 = p0;
        return;
    }
}
