# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 1 methods • 0 annotations • max 12 registers

.class public final Lax/bd/i5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/bd/i9;


# instance fields
.field public q:Ljava/lang/Object;


# virtual methods
.method public k(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 8

    #@0
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result p1

    #@4
    .line 5
    iget-object p2, p0, Lax/bd/i5;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    move-object v0, p2

    #@7
    .line 8
    check-cast v0, Lax/bd/z5;

    .line 9
    #@9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    #@b
    .line 12
    iget-object p1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 13
    #@d
    .line 14
    check-cast p1, Lax/bd/d3;

    .line 15
    #@f
    .line 16
    iget-object p1, p1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 17
    #@11
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    #@14
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    #@17
    .line 24
    move-result-wide v6

    #@18
    .line 25
    const-string v1, "auto"

    .line 26
    #@1a
    .line 27
    const-string v2, "_err"

    .line 28
    #@1c
    .line 29
    const/4 v4, 0x1

    #@1d
    .line 30
    const/4 v5, 0x1

    #@1e
    .line 31
    move-object v3, p3

    #@1f
    .line 32
    invoke-virtual/range {v0 .. v7}, Lax/bd/z5;->n(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V

    .line 33
    .line 34
    #@22
    .line 35
    return-void

    #@23
    .line 36
    :cond_0
    const-string p1, "Unexpected call on client side"

    .line 37
    #@25
    .line 38
    invoke-static {p1}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method
