// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.i;
import ax.nk.e;
import ax.ok.d;
import com.microsoft.graph.extensions.DriveItem;
import java.util.concurrent.atomic.AtomicReference;

class OneDriveFileHelper$f implements e {

    final i a;
    final AtomicReference b;
    final OneDriveFileHelper c;

    public OneDriveFileHelper$f(OneDriveFileHelper p0, i p1, AtomicReference p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(long p0, long p1) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.a.a(p0, r3, p1, r5);
        return;
    }

    public void b(d p0) {
        this.b.set(p0);
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(DriveItem p0) {
        return;
    }
}
