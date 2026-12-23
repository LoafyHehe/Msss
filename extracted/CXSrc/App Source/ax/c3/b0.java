# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 2 methods • 0 annotations • max 12 registers

.class public final Lax/c3/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Lax/j2/s;

.field public final d:I

.field public final e:Ljava/lang/Object;

.field public final f:J

.field public final g:J


# direct methods
.method public constructor <init>(I)V
    .locals 10

    #@0
    .line 1
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    #@5
    .line 6
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    #@a
    .line 11
    const/4 v2, -0x1

    #@b
    .line 12
    const/4 v3, 0x0

    #@c
    .line 13
    const/4 v4, 0x0

    #@d
    .line 14
    const/4 v5, 0x0

    #@e
    .line 15
    move-object v0, p0

    #@f
    .line 16
    move v1, p1

    #@10
    .line 17
    invoke-direct/range {v0 .. v9}, Lax/c3/b0;-><init>(IILax/j2/s;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    #@13
    .line 20
    return-void
.end method

.method public constructor <init>(IILax/j2/s;ILjava/lang/Object;JJ)V
    .locals 0

    #@0
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    .line 22
    iput p1, p0, Lax/c3/b0;->a:I

    #@5
    .line 23
    iput p2, p0, Lax/c3/b0;->b:I

    #@7
    .line 24
    iput-object p3, p0, Lax/c3/b0;->c:Lax/j2/s;

    #@9
    .line 25
    iput p4, p0, Lax/c3/b0;->d:I

    #@b
    .line 26
    iput-object p5, p0, Lax/c3/b0;->e:Ljava/lang/Object;

    #@d
    .line 27
    iput-wide p6, p0, Lax/c3/b0;->f:J

    #@f
    .line 28
    iput-wide p8, p0, Lax/c3/b0;->g:J

    #@11
    return-void
.end method
