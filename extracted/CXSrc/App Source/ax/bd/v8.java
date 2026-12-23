# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/v8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Landroid/os/Bundle;

.field public final synthetic Z:Lax/bd/x8;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/x8;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/v8;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/v8;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/v8;->Y:Landroid/os/Bundle;

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/bd/v8;->Z:Lax/bd/x8;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/v8;->Z:Lax/bd/x8;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/x8;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/b9;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/bd/b9;->k0()Lax/bd/j9;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object v1

    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v2

    #@e
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    #@11
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    #@14
    .line 21
    move-result-wide v5

    #@15
    .line 22
    const-string v4, "auto"

    .line 23
    #@17
    .line 24
    const/4 v7, 0x0

    #@18
    .line 25
    iget-object v2, p0, Lax/bd/v8;->X:Ljava/lang/String;

    .line 26
    #@1a
    .line 27
    iget-object v3, p0, Lax/bd/v8;->Y:Landroid/os/Bundle;

    .line 28
    #@1c
    .line 29
    invoke-virtual/range {v1 .. v7}, Lax/bd/j9;->M(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)Lax/bd/h0;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    invoke-static {v1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 34
    .line 35
    #@23
    .line 36
    iget-object v2, p0, Lax/bd/v8;->q:Ljava/lang/String;

    .line 37
    #@25
    .line 38
    invoke-virtual {v0, v1, v2}, Lax/bd/b9;->h(Lax/bd/h0;Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-void
.end method
