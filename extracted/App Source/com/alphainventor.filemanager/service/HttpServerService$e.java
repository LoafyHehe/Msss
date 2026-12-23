// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.HttpServerService$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

public enum HttpServerService$e {

    public static HttpServerService$e X;
    public static HttpServerService$e Y;
    private static final HttpServerService$e[] Z;
    public static HttpServerService$e q;

    static {
        HttpServerService$e var1 = new HttpServerService$e("NOT_STARTED", 0);
        HttpServerService$e.q = var1;
        HttpServerService$e var2 = new HttpServerService$e("STARTED_NO_CLIENT", 1);
        HttpServerService$e.X = var2;
        HttpServerService$e var3 = new HttpServerService$e("STARTED_RUNNING_CLIENT", 2);
        HttpServerService$e.Y = var3;
        HttpServerService$e[] var4 = HttpServerService$e.c();
        HttpServerService$e.Z = var4;
        return;
    }

    private HttpServerService$e(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static HttpServerService$e[] c() {
        new HttpServerService$e[3][0] = HttpServerService$e.q;
        new HttpServerService$e[3][1] = HttpServerService$e.X;
        new HttpServerService$e[3][2] = HttpServerService$e.Y;
        return new HttpServerService$e[3];
    }

    public static HttpServerService$e valueOf(String p0) {
        Enum var1 = Enum.valueOf(HttpServerService$e.class, p0);
        return var1;
    }

    public static HttpServerService$e[] values() {
        Object var1 = HttpServerService$e.Z.clone();
        return var1;
    }
}
