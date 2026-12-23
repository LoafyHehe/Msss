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
        this(p0, p1, p2);
        return;
    }

    private void w(k p0, String p1, j p2) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p2);
        int var3 = var1.size();
        if (var3 > 0) {
            Object var4 = var1.pop();
            boolean var5 = var4.h();
            if (!var5) { continue; }
            List var6 = p0.f0(var4);
            Iterator var7 = var6.iterator();
            boolean var8 = var7.hasNext();
            if (!var8) { continue; }
            Object var9 = var7.next();
            String var10 = var9.s();
            boolean var11 = d0.o2(var10);
            if (var11) {
                String var12 = var9.v();
                boolean var13 = var12.equals(p1);
                if (var13) {
                    continue;
                }
                long var14 = var9.j();
                if (Long.compare(var14, this.h) >= 0) { continue; }
                p0.m(var9);
                continue;
            }
            boolean var15 = var9.isDirectory();
            if (!var15) { continue; }
            Object var16 = var1.push(var9);
            continue;
        }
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
        var4.printStackTrace();
        Object var5 = d0.X1();
        HashSet var6 = d0.Y1();
        boolean var7 = var6.remove(this.i);
        return null;
        throw var8;
    }
}
