# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 7 registers

.class public final Lax/c1/e;
.super Landroid/view/inputmethod/InputConnectionWrapper;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lax/c1/d;


# direct methods
.method public constructor <init>(Landroid/view/inputmethod/InputConnection;Lax/c1/d;)V
    .locals 0

    #@0
    .line 1
    iput-object p2, p0, Lax/c1/e;->a:Lax/c1/d;

    .line 2
    #@2
    .line 3
    const/4 p2, 0x0

    #@3
    .line 4
    invoke-direct {p0, p1, p2}, Landroid/view/inputmethod/InputConnectionWrapper;-><init>(Landroid/view/inputmethod/InputConnection;Z)V

    .line 5
    .line 6
    #@6
    .line 7
    return-void
.end method


# virtual methods
.method public final commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    if-nez p1, :cond_0

    .line 3
    #@3
    .line 4
    goto :goto_0

    #@4
    .line 5
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    #@6
    .line 7
    const/16 v2, 0x19

    .line 8
    #@8
    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    #@a
    .line 11
    goto :goto_0

    #@b
    .line 12
    :cond_1
    new-instance v0, Lax/c1/g;

    .line 13
    #@d
    .line 14
    new-instance v1, Lax/c1/g$a;

    .line 15
    #@f
    .line 16
    invoke-direct {v1, p1}, Lax/c1/g$a;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    #@12
    .line 19
    invoke-direct {v0, v1}, Lax/c1/g;-><init>(Lax/c1/g$a;)V

    .line 20
    .line 21
    #@15
    .line 22
    :goto_0
    iget-object v1, p0, Lax/c1/e;->a:Lax/c1/d;

    .line 23
    #@17
    .line 24
    invoke-virtual {v1, v0, p2, p3}, Lax/c1/d;->b(Lax/c1/g;ILandroid/os/Bundle;)Z

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v0

    #@1b
    .line 28
    if-eqz v0, :cond_2

    .line 29
    #@1d
    .line 30
    const/4 p1, 0x1

    #@1e
    .line 31
    return p1

    #@1f
    .line 32
    :cond_2
    invoke-super {p0, p1, p2, p3}, Landroid/view/inputmethod/InputConnectionWrapper;->commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result p1

    #@23
    .line 36
    return p1
.end method
