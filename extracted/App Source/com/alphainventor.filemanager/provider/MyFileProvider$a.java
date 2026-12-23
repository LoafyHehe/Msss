// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.provider.MyFileProvider$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.provider;

import java.io.File;
import java.io.IOException;

class MyFileProvider$a implements ParcelFileDescriptor$OnCloseListener {

    final a$d a;
    final File b;
    final MyFileProvider c;

    public MyFileProvider$a(MyFileProvider p0, a$d p1, File p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void onClose(IOException p0) {
        this.a.a(this.b, p0);
        return;
    }
}
