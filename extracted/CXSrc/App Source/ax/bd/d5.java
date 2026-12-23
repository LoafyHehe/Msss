# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 7 registers

.class public final Lax/bd/d5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Ljava/lang/Object;

.field public final synthetic Z:J

.field public final synthetic n0:Lax/bd/z5;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/z5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/d5;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/d5;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/d5;->Y:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    iput-wide p5, p0, Lax/bd/d5;->Z:J

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/d5;->n0:Lax/bd/z5;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    #@0
    .line 1
    iget-object v3, p0, Lax/bd/d5;->Y:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/bd/d5;->Z:J

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/d5;->n0:Lax/bd/z5;

    .line 6
    #@6
    .line 7
    iget-object v4, p0, Lax/bd/d5;->q:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    iget-object v5, p0, Lax/bd/d5;->X:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    invoke-virtual/range {v0 .. v5}, Lax/bd/z5;->t(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method
