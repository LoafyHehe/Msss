# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 4 registers

.class public final synthetic Lax/bd/r1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/fd/e;


# instance fields
.field public final synthetic X:J

.field public final synthetic q:Lax/bd/s1;


# direct methods
.method public synthetic constructor <init>(Lax/bd/s1;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/r1;->q:Lax/bd/s1;

    .line 5
    #@5
    .line 6
    iput-wide p2, p0, Lax/bd/r1;->X:J

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic e(Ljava/lang/Exception;)V
    .locals 2

    #@0
    .line 1
    iget-wide v0, p0, Lax/bd/r1;->X:J

    .line 2
    #@2
    .line 3
    iget-object p1, p0, Lax/bd/r1;->q:Lax/bd/s1;

    .line 4
    #@4
    .line 5
    iget-object p1, p1, Lax/bd/s1;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 6
    #@6
    .line 7
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 8
    .line 9
    #@9
    .line 10
    return-void
.end method
