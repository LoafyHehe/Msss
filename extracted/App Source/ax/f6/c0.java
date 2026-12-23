// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import ax.e5.m;

public final class c0 extends m {

    public final String b() {
        return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
    }
}
