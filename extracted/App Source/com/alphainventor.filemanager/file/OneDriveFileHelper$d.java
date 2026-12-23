// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.i;
import ax.nk.e;
import ax.nk.f;
import ax.ok.d;
import com.microsoft.graph.extensions.DriveItem;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

class OneDriveFileHelper$d implements e {

    final i a;
    final f b;
    final AtomicBoolean c;
    final AtomicReference d;
    final OneDriveFileHelper e;

    public OneDriveFileHelper$d(OneDriveFileHelper p0, i p1, f p2, AtomicBoolean p3, AtomicReference p4) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p0;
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
        this.c.set(0);
        this.d.set(p0);
        this.b.a();
        return;
    }

    public void c(Object p0) {
        this.d(p0);
        return;
    }

    public void d(DriveItem p0) {
        this.b.a();
        this.c.set(1);
        return;
    }
}
