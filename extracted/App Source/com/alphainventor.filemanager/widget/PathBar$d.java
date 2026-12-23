// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.PathBar$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

class PathBar$d implements Runnable {

    final PathBar q;

    public PathBar$d(PathBar p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        HorizontalScrollView var1 = PathBar.f(this.q);
        boolean var2 = var1.fullScroll(66);
        return;
    }
}
