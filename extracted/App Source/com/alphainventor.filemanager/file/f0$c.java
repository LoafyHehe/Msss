// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.i;
import ax.q7.c;
import com.jcraft.jsch.SftpProgressMonitor;

class f0$c implements SftpProgressMonitor {

    long a;
    final i b;
    final long c;
    final c d;
    final f0 e;

    public f0$c(f0 p0, i p1, long p2, c p3) {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p0;
        super();
        this.a = 0L;
        return;
    }

    public boolean a(long p0) {
        this.a = this.a;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        this.b.a(this.a, r1, this.c, r3);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 10]
        }
        boolean var9 = this.d.isCancelled();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public void b(int p0, String p1, String p2, long p3) {
        this.a = 0L;
        return;
    }

    public void end() {
        return;
    }
}
