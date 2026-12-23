// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.k$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import java.io.FilterOutputStream;
import java.io.OutputStream;

class k$a extends FilterOutputStream {

    final k q;

    public k$a(k p0, OutputStream p1) {
        this.q = p0;
        super(p1);
        return;
    }

    public void close() {
        this.flush();
        return;
    }
}
