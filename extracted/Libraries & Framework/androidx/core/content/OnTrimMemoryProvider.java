// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.core.content.OnTrimMemoryProvider (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.core.content;

import androidx.core.util.Consumer;

public interface OnTrimMemoryProvider {

    public abstract void addOnTrimMemoryListener(Consumer p0);

    public abstract void removeOnTrimMemoryListener(Consumer p0);
}
