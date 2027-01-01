// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerForActivityOrService$MemoryUsage (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public enum UnityPlayerForActivityOrService$MemoryUsage {

    private static final UnityPlayerForActivityOrService$MemoryUsage[] $VALUES;
    public static UnityPlayerForActivityOrService$MemoryUsage Critical;
    public static UnityPlayerForActivityOrService$MemoryUsage High;
    public static UnityPlayerForActivityOrService$MemoryUsage Low;
    public static UnityPlayerForActivityOrService$MemoryUsage Medium;
    public final int value;

    private static UnityPlayerForActivityOrService$MemoryUsage[] $values() {
        return tmp;
    }

    static {
        UnityPlayerForActivityOrService$MemoryUsage var1 = new UnityPlayerForActivityOrService$MemoryUsage("Low", 0, 1);
        UnityPlayerForActivityOrService$MemoryUsage.Low = var1;
        UnityPlayerForActivityOrService$MemoryUsage var2 = new UnityPlayerForActivityOrService$MemoryUsage("Medium", 1, 2);
        UnityPlayerForActivityOrService$MemoryUsage.Medium = var2;
        UnityPlayerForActivityOrService$MemoryUsage var3 = new UnityPlayerForActivityOrService$MemoryUsage("High", 2, 3);
        UnityPlayerForActivityOrService$MemoryUsage.High = var3;
        UnityPlayerForActivityOrService$MemoryUsage var4 = new UnityPlayerForActivityOrService$MemoryUsage("Critical", 3, 4);
        UnityPlayerForActivityOrService$MemoryUsage.Critical = var4;
        UnityPlayerForActivityOrService$MemoryUsage[] var5 = UnityPlayerForActivityOrService$MemoryUsage.$values();
        UnityPlayerForActivityOrService$MemoryUsage.$VALUES = var5;
        return;
    }

    private UnityPlayerForActivityOrService$MemoryUsage(String p0, int p1, int p2) {
        super(p0, p1);
        this.value = p2;
        return;
    }

    public static UnityPlayerForActivityOrService$MemoryUsage valueOf(String p0) {
        Enum var1 = Enum.valueOf(UnityPlayerForActivityOrService$MemoryUsage.class, p0);
        return var1;
    }

    public static UnityPlayerForActivityOrService$MemoryUsage[] values() {
        Object var1 = UnityPlayerForActivityOrService$MemoryUsage.$VALUES.clone();
        return var1;
    }
}
