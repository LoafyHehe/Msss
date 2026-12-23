// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.PathBar$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;

class PathBar$g implements View$OnClickListener {

    final PathBar X;
    final String q;

    public PathBar$g(PathBar p0, String p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void onClick(View p0) {
        PathBar$h var1 = PathBar.b(this.X);
        var1.b(this.q);
        a var3 = a.i();
        a$b var4 = var3.m("navigation", "open_folder_back");
        o0 var5 = PathBar.a(this.X);
        i var6 = var5.d();
        String var7 = var6.A();
        a$b var8 = var4.c("loc", var7);
        a$b var9 = var8.c("by", "pathbar_directory");
        var9.e();
        return;
    }
}
