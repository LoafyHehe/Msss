// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import ax.vn.g;
import java.nio.charset.Charset;

public final class f implements Runnable {

    public final int X;
    public final Charset Y;
    public final String Z;
    public final long n0;
    public final long o0;
    public final g p0;
    public final k q;

    public f(k p0, int p1, Charset p2, String p3, long p4, long p5, g p6) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        this.n0 = p4;
        this.o0 = p5;
        this.p0 = p6;
        return;
    }

    public final void run() {
        k.a(this.q, this.X, this.Y, this.Z, this.n0, r5, this.o0, r7, this.p0);
        return;
    }
}
