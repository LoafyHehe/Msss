# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 1 annotations • max 5 registers

.class public final Lax/c0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Lax/c0/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/c0/d<",
            "TT;>;"
        }
    .end annotation
.end field

.field public c:Lax/c0/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/c0/e<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/c0/e;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Lax/c0/a;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/c0/b;->c:Lax/c0/e;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final finalize()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/b;->b:Lax/c0/d;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 6
    #@6
    .line 7
    invoke-virtual {v0}, Lax/c0/a;->isDone()Z

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-nez v1, :cond_0

    .line 12
    #@c
    .line 13
    new-instance v1, Lax/c0/c;

    .line 14
    #@e
    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    #@10
    .line 17
    const-string v3, "The completer object was garbage collected - this future would otherwise never complete. The tag was: "

    .line 18
    #@12
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    #@15
    .line 22
    iget-object v3, p0, Lax/c0/b;->a:Ljava/lang/Object;

    .line 23
    #@17
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v2

    #@1e
    .line 31
    invoke-direct {v1, v2}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    #@21
    .line 34
    invoke-virtual {v0, v1}, Lax/c0/a;->p(Ljava/lang/Throwable;)Z

    .line 35
    .line 36
    #@24
    .line 37
    :cond_0
    iget-boolean v0, p0, Lax/c0/b;->d:Z

    .line 38
    #@26
    .line 39
    if-nez v0, :cond_1

    .line 40
    #@28
    .line 41
    iget-object v0, p0, Lax/c0/b;->c:Lax/c0/e;

    .line 42
    #@2a
    .line 43
    if-eqz v0, :cond_1

    .line 44
    #@2c
    .line 45
    const/4 v1, 0x0

    #@2d
    .line 46
    invoke-virtual {v0, v1}, Lax/c0/a;->o(Ljava/lang/Object;)Z

    .line 47
    .line 48
    #@30
    .line 49
    :cond_1
    return-void
.end method
