// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerUtilities (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

final class UnityPlayerUtilities {

    private Method m_DumpReferenceTables;
    private boolean m_DumpReferenceTablesMethodQueried;

    UnityPlayerUtilities() {
        super();
        this.m_DumpReferenceTablesMethodQueried = false;
        return;
    }

    public boolean dumpReferenceTables() {
        if (!this.m_DumpReferenceTablesMethodQueried) {
            this.m_DumpReferenceTablesMethodQueried = true;
            Class var1 = Class.forName("android.os.Debug");
            Method var2 = var1.getDeclaredMethod("dumpReferenceTables", null);
            this.m_DumpReferenceTables = var2;
            var2.setAccessible(true);
            var3.printStackTrace();
            System.err.println(var4);
        }
        if (this.m_DumpReferenceTables != null) {
            Object var5 = this.m_DumpReferenceTables.invoke(null, null);
            return true;
            var6.printStackTrace();
        }
        return false;
        throw var7;
    }
}
