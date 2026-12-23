// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.b$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.database.Cursor;
import ax.e2.b;
import com.alphainventor.filemanager.file.k;
import java.util.ArrayList;
import java.util.List;

public class b$e extends b {

    ArrayList w;
    k x;

    public b$e(Context p0, List p1, k p2) {
        super(p0);
        ArrayList var2 = new ArrayList();
        this.w = var2;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        boolean var7 = var2.addAll(p1);
        this.x = p2;
        return;
    }

    public Object I() {
        Cursor var1 = this.M();
        return var1;
    }

    public Cursor M() {
        MatrixCursor var1 = b.M0(this.w, this.x);
        return var1;
    }
}
