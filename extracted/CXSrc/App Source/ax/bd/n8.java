# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 0 annotations • max 4 registers

.class public abstract Lax/bd/n8;
.super Lax/bd/g8;
.source "SourceFile"


# instance fields
.field public Y:Z


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/g8;-><init>(Lax/bd/b9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 5
    #@5
    .line 6
    iget v0, p1, Lax/bd/b9;->A0:I

    .line 7
    #@7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    #@9
    .line 10
    iput v0, p1, Lax/bd/b9;->A0:I

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final j()V
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/n8;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    return-void

    #@5
    .line 6
    :cond_0
    const-string v0, "Not initialized"

    .line 7
    #@7
    .line 8
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    return-void
.end method

.method public final k()V
    .locals 3

    #@0
    .line 1
    iget-boolean v0, p0, Lax/bd/n8;->Y:Z

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Lax/bd/n8;->l()V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v0, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 9
    #@9
    .line 10
    iget v1, v0, Lax/bd/b9;->B0:I

    .line 11
    #@b
    .line 12
    const/4 v2, 0x1

    #@c
    .line 13
    add-int/2addr v1, v2

    #@d
    .line 14
    iput v1, v0, Lax/bd/b9;->B0:I

    .line 15
    #@f
    .line 16
    iput-boolean v2, p0, Lax/bd/n8;->Y:Z

    .line 17
    #@11
    .line 18
    return-void

    #@12
    .line 19
    :cond_0
    const-string v0, "Can\'t initialize twice"

    .line 20
    #@14
    .line 21
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-void
.end method

.method public l()V
    .locals 0

    #@0
    .line 1
    return-void
.end method
