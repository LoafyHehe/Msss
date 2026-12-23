// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.s$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.d1;

class s$c extends d1 {

    t X;
    s Y;
    boolean Z;

    public s$c(s p0, t p1, boolean p2, boolean p3) {
        File var1 = p1.w0();
        FileOutputStream var2 = new FileOutputStream(var1, p2);
        super(var2);
        this.Y = p0;
        this.X = p1;
        this.Z = p3;
        return;
    }

    public void close() {
        super.close();
        s.q0(this.Y, this.X, false, false, false, this.Z);
        return;
    }
}
