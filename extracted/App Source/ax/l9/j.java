// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

public class j extends Exception {

    private final String q;

    public j(String p0, String p1) {
        new Exception(p1);
        new Exception(p1).q = p0;
        return;
    }

    public j(String p0, String p1, Throwable p2) {
        new Exception(p1, p2);
        new Exception(p1, p2).q = p0;
        return;
    }

    public j(String p0, Throwable p1) {
        new j(0, p0, p1);
        return;
    }
}
