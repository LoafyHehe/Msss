// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        a var2 = a.i();
        a$b var3 = var2.m("navigation", "open_folder_back");
        o0 var4 = PathBar.a(this.X);
        i var5 = var4.d();
        String var6 = var5.A();
        a$b var7 = var3.c("loc", var6);
        a$b var8 = var7.c("by", "pathbar_directory");
        var8.e();
        return;
    }
}
