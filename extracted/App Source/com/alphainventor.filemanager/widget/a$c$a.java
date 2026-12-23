// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.a$c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

class a$c$a implements Runnable {

    final a$c q;

    public a$c$a(a$c p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        c0 var1 = a$c.e(this.q);
        if (var1 == c0.v0) {
            boolean var2 = a$c.f(this.q, true);
            int var3 = a$c.g(this.q, 2131231265);
            ImageView var4 = a$c.h(this.q);
            var4.setImageResource(2131231265);
            ImageView var5 = a$c.h(this.q);
            var5.setVisibility(0);
            ImageView var6 = a$c.h(this.q);
            var6.setBackgroundResource(0);
            return;
        }
        String var7 = a$c.i(this.q);
        boolean var8 = "epub".equals(var7);
        if (var8) {
            boolean var9 = a$c.f(this.q, true);
            int var10 = a$c.g(this.q, 2131231264);
            ImageView var11 = a$c.h(this.q);
            var11.setImageResource(2131231264);
            ImageView var12 = a$c.h(this.q);
            var12.setVisibility(0);
            ImageView var13 = a$c.h(this.q);
            var13.setBackgroundResource(0);
            return;
        }
        c0 var14 = a$c.e(this.q);
        if (var14 != c0.Z) {
            String var15 = a$c.j(this.q);
            if (var15 != null) {
                String var16 = a$c.j(this.q);
                boolean var17 = var16.startsWith("video");
                if (var17) {
                } else {
                    c0 var18 = a$c.e(this.q);
                    if (var18 == c0.n0) {
                        String var19 = a$c.i(this.q);
                        boolean var20 = d0.V(var19);
                        if (var20) {
                            boolean var21 = a$c.f(this.q, true);
                            int var22 = a$c.g(this.q, 2131231266);
                            ImageView var23 = a$c.h(this.q);
                            var23.setImageResource(2131231266);
                            ImageView var24 = a$c.h(this.q);
                            var24.setVisibility(0);
                            ImageView var25 = a$c.h(this.q);
                            var25.setBackgroundResource(0);
                        }
                    }
                    return;
                }
            }
        }
        ImageView var26 = a$c.k(this.q);
        var26.setVisibility(0);
        return;
    }
}
