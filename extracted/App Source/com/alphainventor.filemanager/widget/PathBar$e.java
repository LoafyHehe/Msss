// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.PathBar$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;

class PathBar$e implements View$OnClickListener {

    final PathBar q;

    public PathBar$e(PathBar p0) {
        this.q = p0;
        super();
        return;
    }

    public void onClick(View p0) {
        PathBar$h var1 = PathBar.b(this.q);
        var1.a("pathbar_home");
        return;
    }
}
