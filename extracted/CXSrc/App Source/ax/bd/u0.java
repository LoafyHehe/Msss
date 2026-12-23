# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 4 registers

.class public final Lax/bd/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Lax/bd/v0;

.field public final synthetic q:J


# direct methods
.method public constructor <init>(Lax/bd/v0;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p2, p0, Lax/bd/u0;->q:J

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/u0;->X:Lax/bd/v0;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u0;->X:Lax/bd/v0;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/bd/u0;->q:J

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, v1, v2}, Lax/bd/v0;->o(J)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method
