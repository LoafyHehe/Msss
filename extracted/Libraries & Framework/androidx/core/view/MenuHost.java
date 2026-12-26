// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.core.view.MenuHost (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.core.view;

import androidx.lifecycle.LifecycleOwner;

public interface MenuHost {

    public abstract void addMenuProvider(MenuProvider p0);

    public abstract void addMenuProvider(MenuProvider p0, LifecycleOwner p1);

    public abstract void addMenuProvider(MenuProvider p0, LifecycleOwner p1, Lifecycle$State p2);

    public abstract void invalidateMenu();

    public abstract void removeMenuProvider(MenuProvider p0);
}
