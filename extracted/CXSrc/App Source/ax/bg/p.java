# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 4 methods • 2 annotations • max 4 registers

.class public final Lax/bg/p;
.super Lax/c0/a;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/ScheduledFuture;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/bg/p$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lax/c0/a<",
        "TV;>;",
        "Ljava/util/concurrent/ScheduledFuture<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final q0:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/bg/p$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/bg/p$b<",
            "TV;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Lax/c0/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Lax/bg/p$a;

    .line 5
    #@5
    .line 6
    invoke-direct {v0, p0}, Lax/bg/p$a;-><init>(Lax/bg/p;)V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-interface {p1, v0}, Lax/bg/p$b;->a(Lax/bg/p$a;)Ljava/util/concurrent/ScheduledFuture;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    iput-object p1, p0, Lax/bg/p;->q0:Ljava/util/concurrent/ScheduledFuture;

    .line 14
    #@e
    .line 15
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 1

    #@0
    .line 1
    check-cast p1, Ljava/util/concurrent/Delayed;

    .line 2
    #@2
    .line 3
    iget-object v0, p0, Lax/bg/p;->q0:Ljava/util/concurrent/ScheduledFuture;

    .line 4
    #@4
    .line 5
    invoke-interface {v0, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 6
    .line 7
    #@7
    .line 8
    move-result p1

    #@8
    .line 9
    return p1
.end method

.method public final g()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bg/p;->q0:Ljava/util/concurrent/ScheduledFuture;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c0/a;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    instance-of v2, v1, Lax/c0/a$b;

    .line 6
    #@6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    #@8
    .line 9
    check-cast v1, Lax/c0/a$b;

    .line 10
    #@a
    .line 11
    iget-boolean v1, v1, Lax/c0/a$b;->a:Z

    .line 12
    #@c
    .line 13
    if-eqz v1, :cond_0

    .line 14
    #@e
    .line 15
    const/4 v1, 0x1

    #@f
    .line 16
    goto :goto_0

    #@10
    .line 17
    :cond_0
    const/4 v1, 0x0

    #@11
    .line 18
    :goto_0
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 19
    .line 20
    #@14
    .line 21
    return-void
.end method

.method public final getDelay(Ljava/util/concurrent/TimeUnit;)J
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bg/p;->q0:Ljava/util/concurrent/ScheduledFuture;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/concurrent/Delayed;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    return-wide v0
.end method
