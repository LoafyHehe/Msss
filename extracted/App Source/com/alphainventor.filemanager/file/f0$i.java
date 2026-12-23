// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.l0;
import java.io.InputStream;

class f0$i extends l0 {

    f0$e X;
    boolean Y;
    final f0 Z;

    public f0$i(f0 p0, f0$e p1, InputStream p2) {
        this.Z = p0;
        super(p2);
        this.Y = 0;
        this.X = p1;
        return;
    }

    public void close() {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 13]
        }
        super.close();
        this.X.j();
        this.Y = 1;
        return;
    }
}
