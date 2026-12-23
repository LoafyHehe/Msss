# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 8 methods • 1 annotations • max 5 registers

.class public final Lax/c0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/rf/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lax/rf/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final X:Lax/c0/d$a;

.field public final q:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lax/c0/b<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/c0/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c0/b<",
            "TT;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/c0/d$a;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p0}, Lax/c0/d$a;-><init>(Lax/c0/d;)V

    .line 7
    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 10
    #@a
    .line 11
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 12
    #@c
    .line 13
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    #@f
    .line 16
    iput-object v0, p0, Lax/c0/d;->q:Ljava/lang/ref/WeakReference;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1, p2}, Lax/c0/a;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public final cancel(Z)Z
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d;->q:Ljava/lang/ref/WeakReference;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Lax/c0/b;

    .line 8
    #@8
    .line 9
    iget-object v1, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 10
    #@a
    .line 11
    invoke-virtual {v1, p1}, Lax/c0/a;->cancel(Z)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result p1

    #@e
    .line 15
    if-eqz p1, :cond_0

    .line 16
    #@10
    .line 17
    if-eqz v0, :cond_0

    .line 18
    #@12
    .line 19
    const/4 v1, 0x0

    #@13
    .line 20
    iput-object v1, v0, Lax/c0/b;->a:Ljava/lang/Object;

    .line 21
    #@15
    .line 22
    iput-object v1, v0, Lax/c0/b;->b:Lax/c0/d;

    .line 23
    #@17
    .line 24
    iget-object v0, v0, Lax/c0/b;->c:Lax/c0/e;

    .line 25
    #@19
    .line 26
    invoke-virtual {v0, v1}, Lax/c0/a;->o(Ljava/lang/Object;)Z

    .line 27
    .line 28
    #@1c
    .line 29
    :cond_0
    return p1
.end method

.method public final get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c0/a;->get()Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method

.method public final get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    #@0
    .line 8
    iget-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    #@2
    invoke-virtual {v0, p1, p2, p3}, Lax/c0/a;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    #@5
    move-result-object p1

    #@6
    return-object p1
.end method

.method public final isCancelled()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    instance-of v0, v0, Lax/c0/a$b;

    .line 6
    #@6
    .line 7
    return v0
.end method

.method public final isDone()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c0/a;->isDone()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c0/d;->X:Lax/c0/d$a;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/c0/a;->toString()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method
