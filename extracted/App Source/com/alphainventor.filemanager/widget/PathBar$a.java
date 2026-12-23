// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.PathBar$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;

class PathBar$a implements View$OnClickListener {

    final PathBar q;

    public PathBar$a(PathBar p0) {
        this.q = p0;
        super();
        return;
    }

    public void onClick(View p0) {
        a var1 = a.i();
        a$b var2 = var1.m("navigation", "open_folder_back");
        o0 var3 = PathBar.a(this.q);
        i var4 = var3.d();
        String var5 = var4.A();
        a$b var6 = var2.c("loc", var5);
        a$b var7 = var6.c("by", "pathbar_root");
        var7.e();
        PathBar$h var9 = PathBar.b(this.q);
        o0 var10 = PathBar.a(this.q);
        String var11 = var10.e();
        var9.b(var11);
        return;
    }
}
