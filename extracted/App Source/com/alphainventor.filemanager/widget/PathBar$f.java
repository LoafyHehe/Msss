// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.PathBar$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;

class PathBar$f implements View$OnClickListener {

    final PathBar q;

    public PathBar$f(PathBar p0) {
        this.q = p0;
        super();
        return;
    }

    public void onClick(View p0) {
        PathBar$h var1 = PathBar.b(this.q);
        var1.d("pathbar_home");
        return;
    }
}
