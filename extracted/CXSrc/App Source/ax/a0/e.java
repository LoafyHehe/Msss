# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 6 methods • 1 annotations • max 4 registers

.class public abstract Lax/a0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Lax/yp/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;",
        "Lax/yp/a;"
    }
.end annotation


# instance fields
.field public X:I

.field public Y:Z

.field public q:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput p1, p0, Lax/a0/e;->q:I

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract a(I)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation
.end method

.method public abstract b(I)V
.end method

.method public final hasNext()Z
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/a0/e;->X:I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/e;->q:I

    .line 4
    #@4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    return v0

    #@8
    .line 9
    :cond_0
    const/4 v0, 0x0

    #@9
    .line 10
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/e;->hasNext()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    iget v0, p0, Lax/a0/e;->X:I

    .line 8
    #@8
    .line 9
    invoke-virtual {p0, v0}, Lax/a0/e;->a(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    iget v1, p0, Lax/a0/e;->X:I

    .line 14
    #@e
    .line 15
    const/4 v2, 0x1

    #@f
    .line 16
    add-int/2addr v1, v2

    #@10
    .line 17
    iput v1, p0, Lax/a0/e;->X:I

    .line 18
    #@12
    .line 19
    iput-boolean v2, p0, Lax/a0/e;->Y:Z

    .line 20
    #@14
    .line 21
    return-object v0

    #@15
    .line 22
    :cond_0
    invoke-static {}, Lax/bg/u;->q()V

    .line 23
    .line 24
    #@18
    .line 25
    const/4 v0, 0x0

    #@19
    .line 26
    return-object v0
.end method

.method public final remove()V
    .locals 1

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/e;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget v0, p0, Lax/a0/e;->X:I

    .line 6
    #@6
    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    #@8
    .line 9
    iput v0, p0, Lax/a0/e;->X:I

    .line 10
    #@a
    .line 11
    invoke-virtual {p0, v0}, Lax/a0/e;->b(I)V

    .line 12
    .line 13
    #@d
    .line 14
    iget v0, p0, Lax/a0/e;->q:I

    .line 15
    #@f
    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    #@11
    .line 18
    iput v0, p0, Lax/a0/e;->q:I

    .line 19
    #@13
    .line 20
    const/4 v0, 0x0

    #@14
    .line 21
    iput-boolean v0, p0, Lax/a0/e;->Y:Z

    .line 22
    #@16
    .line 23
    return-void

    #@17
    .line 24
    :cond_0
    const-string v0, "Call next() before removing an element."

    .line 25
    #@19
    .line 26
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 27
    .line 28
    #@1c
    .line 29
    return-void
.end method
