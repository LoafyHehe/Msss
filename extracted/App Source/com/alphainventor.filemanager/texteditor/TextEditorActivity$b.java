// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.TextEditorActivity$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

enum TextEditorActivity$b {

    public static TextEditorActivity$b X;
    public static TextEditorActivity$b Y;
    public static TextEditorActivity$b Z;
    public static TextEditorActivity$b n0;
    private static final TextEditorActivity$b[] o0;
    public static TextEditorActivity$b q;

    static {
        TextEditorActivity$b var1 = new TextEditorActivity$b("UNDEFINED", 0);
        TextEditorActivity$b.q = var1;
        TextEditorActivity$b var2 = new TextEditorActivity$b("LOADED", 1);
        TextEditorActivity$b.X = var2;
        TextEditorActivity$b var3 = new TextEditorActivity$b("MODIFIED", 2);
        TextEditorActivity$b.Y = var3;
        TextEditorActivity$b var4 = new TextEditorActivity$b("SAVED", 3);
        TextEditorActivity$b.Z = var4;
        TextEditorActivity$b var5 = new TextEditorActivity$b("DISCARDED", 4);
        TextEditorActivity$b.n0 = var5;
        TextEditorActivity$b[] var6 = TextEditorActivity$b.c();
        TextEditorActivity$b.o0 = var6;
        return;
    }

    private TextEditorActivity$b(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static TextEditorActivity$b[] c() {
        new TextEditorActivity$b[5][0] = TextEditorActivity$b.q;
        new TextEditorActivity$b[5][1] = TextEditorActivity$b.X;
        new TextEditorActivity$b[5][2] = TextEditorActivity$b.Y;
        new TextEditorActivity$b[5][3] = TextEditorActivity$b.Z;
        new TextEditorActivity$b[5][4] = TextEditorActivity$b.n0;
        return new TextEditorActivity$b[5];
    }

    public static TextEditorActivity$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(TextEditorActivity$b.class, p0);
        return var1;
    }

    public static TextEditorActivity$b[] values() {
        Object var1 = TextEditorActivity$b.o0.clone();
        return var1;
    }
}
