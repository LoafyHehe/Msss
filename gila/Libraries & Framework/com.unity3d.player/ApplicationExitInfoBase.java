// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.ApplicationExitInfoBase (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public abstract class ApplicationExitInfoBase {

    public ApplicationExitInfoBase() {
        super();
        return;
    }

    public abstract int describeContents();

    public abstract int getDefiningUid();

    public abstract String getDescription();

    public abstract int getImportance();

    public abstract int getPackageUid();

    public abstract int getPid();

    public abstract String getProcessName();

    public abstract byte[] getProcessStateSummary();

    public abstract long getPss();

    public abstract int getRealUid();

    public abstract int getReason();

    public abstract long getRss();

    public abstract int getStatus();

    public abstract long getTimestamp();

    public abstract byte[] getTrace();

    public abstract String getTraceString();

    public int hashCode() {
        int var1 = this.getPid();
        int var2 = this.getRealUid();
        int var3 = this.getPackageUid();
        int var4 = this.getDefiningUid();
        int var5 = this.getReason();
        int var6 = this.getImportance();
        int var7 = this.getStatus();
        long var8 = this.getPss();
        long var9 = this.getRss();
        long var10 = this.getTimestamp();
        int var11 = Long.hashCode(var10);
        String var12 = this.getProcessName();
        int var13 = Objects.hashCode(var12);
        String var14 = this.getDescription();
        int var15 = Objects.hashCode(var14);
        return (var15 + ((var13 + ((var11 + ((((((var7 + ((var6 + ((var5 + ((var4 + ((var3 + ((var2 + (var1 * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + ((int) var8)) * 31) + ((int) var9)) * 31)) * 31)) * 31));
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder("ApplicationExitInfo [");
        int var2 = this.hashCode();
        var1.append(var2);
        var1.append("]");
        String var3 = System.lineSeparator();
        var1.append(var3);
        var1.append("{");
        long var4 = this.getTimestamp();
        String var5 = System.lineSeparator();
        var1.append(var5);
        var1.append("timestamp : ");
        var1.append(var4);
        String var6 = System.lineSeparator();
        var1.append(var6);
        var1.append("date : ");
        SimpleDateFormat var7 = new SimpleDateFormat("yyyy MM dd HH:mm:ss");
        Long var8 = Long.valueOf(var4);
        String var9 = var7.format(var8);
        var1.append(var9);
        String var10 = System.lineSeparator();
        var1.append(var10);
        var1.append("pid : ");
        int var11 = this.getPid();
        var1.append(var11);
        String var12 = System.lineSeparator();
        var1.append(var12);
        var1.append("realUid : ");
        int var13 = this.getRealUid();
        var1.append(var13);
        String var14 = System.lineSeparator();
        var1.append(var14);
        var1.append("packageUid : ");
        int var15 = this.getPackageUid();
        var1.append(var15);
        String var16 = System.lineSeparator();
        var1.append(var16);
        var1.append("definingUid : ");
        int var17 = this.getDefiningUid();
        var1.append(var17);
        String var18 = System.lineSeparator();
        var1.append(var18);
        var1.append("process : ");
        String var19 = this.getProcessName();
        var1.append(var19);
        String var20 = System.lineSeparator();
        var1.append(var20);
        var1.append("reason : ");
        int var21 = this.getReason();
        var1.append(var21);
        String var22 = System.lineSeparator();
        var1.append(var22);
        var1.append("status : ");
        int var23 = this.getStatus();
        var1.append(var23);
        String var24 = System.lineSeparator();
        var1.append(var24);
        var1.append("importance : ");
        int var25 = this.getImportance();
        var1.append(var25);
        String var26 = System.lineSeparator();
        var1.append(var26);
        var1.append("pss : ");
        long var27 = this.getPss();
        var1.append(var27);
        String var28 = System.lineSeparator();
        var1.append(var28);
        var1.append("rss : ");
        long var29 = this.getRss();
        var1.append(var29);
        String var30 = System.lineSeparator();
        var1.append(var30);
        var1.append("description : ");
        String var31 = this.getDescription();
        var1.append(var31);
        byte[] var32 = this.getProcessStateSummary();
        String var33 = System.lineSeparator();
        var1.append(var33);
        var1.append("state : ");
        if (var32 != null) {
            if (var32.length != 0) {
                StringBuilder var34 = new StringBuilder();
                String var35 = Integer.toString(var32.length);
                var34.append(var35);
                var34.append(" bytes");
                String var36 = var34.toString();
            }
        }
        var1.append("empty");
        byte[] var37 = this.getTrace();
        String var38 = System.lineSeparator();
        var1.append(var38);
        var1.append("trace : ");
        if (var37 != null) {
            StringBuilder var39 = new StringBuilder();
            String var40 = Integer.toString(var37.length);
            var39.append(var40);
            var39.append(" bytes");
            String var41 = var39.toString();
        }
        var1.append(var41);
        String var42 = System.lineSeparator();
        var1.append(var42);
        var1.append("}");
        String var43 = var1.toString();
        return var43;
    }
}
