// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.d0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public class d0$c {

    String a;
    String b;
    String c;

    public d0$c(String p0, String p1, String p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        return;
    }

    public boolean a() {
        if (this.c != null) {
            if (this.a != null) {
                if (this.b == null) {
                } else {
                    boolean var1 = h1.C(this.b);
                    if (var1) {
                        boolean var2 = h1.C(this.c);
                        if (!var2) {
                        } else {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
