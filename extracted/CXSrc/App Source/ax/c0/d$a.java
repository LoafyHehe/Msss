# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 3 annotations • max 4 registers

.class public final Lax/c0/d$a;
.super Lax/c0/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/c0/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic q0:Lax/c0/d;


# direct methods
.method public constructor <init>(Lax/c0/d;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c0/d$a;->q0:Lax/c0/d;

    .line 2
    #@2
    .line 3
    invoke-direct {p0}, Lax/c0/a;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final m()Ljava/lang/String;
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d$a;->q0:Lax/c0/d;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/c0/d;->q:Ljava/lang/ref/WeakReference;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    check-cast v0, Lax/c0/b;

    .line 10
    #@a
    .line 11
    if-nez v0, :cond_0

    .line 12
    #@c
    .line 13
    const-string v0, "Completer object has been garbage collected, future will fail soon"

    .line 14
    #@e
    .line 15
    return-object v0

    #@f
    .line 16
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    #@11
    .line 18
    const-string v2, "tag=["

    .line 19
    #@13
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    #@16
    .line 23
    iget-object v0, v0, Lax/c0/b;->a:Ljava/lang/Object;

    .line 24
    #@18
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    #@1b
    .line 28
    const-string v0, "]"

    .line 29
    #@1d
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v0

    #@24
    .line 37
    return-object v0
.end method
