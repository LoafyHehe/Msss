// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class u {

    public final Class a;
    public final String b;
    public final String c;
    public final int d;
    public AccessibleObject e;

    public u(Class p0, String p1, String p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        int var1 = p0.hashCode();
        int var2 = p1.hashCode();
        int var3 = p2.hashCode();
        this.d = (var3 + ((var2 + ((var1 + 527) * 31)) * 31));
        return;
    }

    public final boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if ((p0 instanceof u)) {
            if (this.d == p0.d) {
                boolean var1 = this.c.equals(p0.c);
                if (var1) {
                    boolean var2 = this.b.equals(p0.b);
                    if (var2) {
                        boolean var3 = this.a.equals(p0.a);
                        if (var3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }
}
