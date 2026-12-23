// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.o;
import ax.x6.o0;

class d0$b extends o {

    long h;
    o0 i;
    String j;

    private d0$b(long p0, o0 p1, String p2) {
        super(o$e.o0);
        this.h = p0;
        this.i = p1;
        this.j = p2;
        return;
    }

    public d0$b(long p0, o0 p1, String p2, d0$a p3) {
        this(p0, r2, p1, p2);
        return;
    }

    private void w(k p0, String p1, j p2) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p2);
        int var3 = var1.size();
        if (var3 <= 0) {
            // jump to target [offset 79]
        }
        Object var7 = var1.pop();
        boolean var8 = var7.h();
        if (var8 == null || var8 == 0) {
            // jump to target [offset -16]
        }
        List var12 = p0.f0(var7);
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset -30]
        }
        Object var18 = var13.next();
        String var19 = var18.s();
        boolean var20 = d0.o2(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 27]
        }
        String var24 = var18.v();
        boolean var25 = var24.equals(p1);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        long var29 = var18.j();
        if (r6 >= 0) {
            // jump to target [offset -41]
        }
        p0.m(var18);
        boolean var34 = var18.isDirectory();
        if (var34 == null || var34 == 0) {
            // jump to target [offset -51]
        }
        Object var38 = var1.push(var18);
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.x(p0);
        return var1;
    }

    public Void x(Void[] p0) {
        k var1 = z.e(this.i);
        j var2 = var1.A(this.j);
        String var3 = d0.f2(this.i);
        this.w(var1, var3, var2);
        var1.printStackTrace();
        Object var6 = d0.X1();
        HashSet var7 = d0.Y1();
        boolean var8 = var7.remove(this.i);
        return 0;
        throw var7;
    }
}
