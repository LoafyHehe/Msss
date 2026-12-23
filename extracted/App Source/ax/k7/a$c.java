// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.os.FileObserver;
import java.io.File;

class a$c {

    private String a;
    private long b;
    private boolean c;
    private long d;
    private String e;
    private FileObserver f;
    private int g;
    private boolean h;
    private int i;
    private boolean j;

    public a$c(File p0, String p1) {
        new Object();
        String var2 = p0.getAbsolutePath();
        new Object().a = var2;
        long var4 = p0.lastModified();
        new Object().b = var4;
        long var6 = p0.length();
        new Object().d = var6;
        new Object().c = 0;
        new Object().e = p1;
        new Object().h = 0;
        new Object().i = 0;
        return;
    }

    public static String a(a$c p0) {
        return p0.a;
    }

    public static boolean b(a$c p0) {
        return p0.j;
    }

    public static boolean c(a$c p0, boolean p1) {
        p0.j = p1;
        return p1;
    }

    public static FileObserver d(a$c p0) {
        return p0.f;
    }

    public static FileObserver e(a$c p0, FileObserver p1) {
        p0.f = p1;
        return p1;
    }

    public static int f(a$c p0) {
        return p0.g;
    }

    public static int g(a$c p0, int p1) {
        p0.g = p1;
        return p1;
    }

    public static int h(a$c p0) {
        p0.g = r1;
        return p0.g;
    }

    public static int i(a$c p0) {
        return p0.i;
    }

    public static int j(a$c p0, int p1) {
        p0.i = p1;
        return p1;
    }

    public static long k(a$c p0) {
        return p0.b;
    }

    public static long l(a$c p0, long p1) {
        p0.b = p1;
        return p1;
    }

    public static long m(a$c p0) {
        return p0.d;
    }

    public static long n(a$c p0, long p1) {
        p0.d = p1;
        return p1;
    }

    public static boolean o(a$c p0) {
        return p0.c;
    }

    public static boolean p(a$c p0, boolean p1) {
        p0.c = p1;
        return p1;
    }

    public static String q(a$c p0) {
        return p0.e;
    }

    public static boolean r(a$c p0) {
        return p0.h;
    }

    public static boolean s(a$c p0, boolean p1) {
        p0.h = p1;
        return p1;
    }
}
