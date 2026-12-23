# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 0 annotations • max 3 registers

.class public final Lax/bd/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public final q:Ljava/util/Iterator;


# direct methods
.method public constructor <init>(Lax/bd/f0;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p1, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 5
    #@5
    .line 6
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p1

    #@d
    .line 14
    iput-object p1, p0, Lax/bd/e0;->q:Ljava/util/Iterator;

    .line 15
    #@f
    .line 16
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e0;->q:Ljava/util/Iterator;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/e0;->q:Ljava/util/Iterator;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    #@8
    .line 9
    return-object v0
.end method

.method public final remove()V
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    #@2
    .line 3
    const-string v1, "Remove not supported"

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    throw v0
.end method
