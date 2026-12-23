// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.r0 == null) {
            int var1 = super.read();
            if (this.r0 == null) {
                return var1;
            }
            IOException var2 = new IOException("Error raised", this.r0);
            throw var2;
        } else {
            IOException var4 = new IOException("Error raised", this.r0);
            throw var4;
        }
        throw var3;
    }

    public void x(Throwable p0) {
        this.r0 = p0;
        return;
    }
}
