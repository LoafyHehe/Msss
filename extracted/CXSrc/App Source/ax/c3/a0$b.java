# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 7 methods • 2 annotations • max 26 registers

.class public final Lax/c3/a0$b;
.super Lax/j2/i0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final e:Lax/j2/v;


# direct methods
.method public constructor <init>(Lax/j2/v;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/j2/i0;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/a0$b;->e:Lax/j2/v;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)I
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    #@4
    .line 5
    const/4 p1, 0x0

    #@5
    .line 6
    return p1

    #@6
    .line 7
    :cond_0
    const/4 p1, -0x1

    #@7
    .line 8
    return p1
.end method

.method public g(ILax/j2/i0$b;Z)Lax/j2/i0$b;
    .locals 11

    #@0
    .line 1
    const/4 p1, 0x0

    #@1
    .line 2
    if-eqz p3, :cond_0

    .line 3
    #@3
    .line 4
    const/4 v0, 0x0

    #@4
    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    move-object v2, v0

    #@9
    .line 10
    goto :goto_0

    #@a
    .line 11
    :cond_0
    move-object v2, p1

    #@b
    .line 12
    :goto_0
    if-eqz p3, :cond_1

    .line 13
    #@d
    .line 14
    sget-object p1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    :cond_1
    move-object v3, p1

    #@10
    .line 17
    sget-object v9, Lax/j2/b;->g:Lax/j2/b;

    .line 18
    #@12
    .line 19
    const/4 v10, 0x1

    #@13
    .line 20
    const/4 v4, 0x0

    #@14
    .line 21
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    #@19
    .line 26
    const-wide/16 v7, 0x0

    .line 27
    #@1b
    .line 28
    move-object v1, p2

    #@1c
    .line 29
    invoke-virtual/range {v1 .. v10}, Lax/j2/i0$b;->u(Ljava/lang/Object;Ljava/lang/Object;IJJLax/j2/b;Z)Lax/j2/i0$b;

    .line 30
    .line 31
    #@1f
    .line 32
    return-object v1
.end method

.method public i()I
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public m(I)Ljava/lang/Object;
    .locals 0

    #@0
    .line 1
    sget-object p1, Lax/c3/a0$a;->h:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    return-object p1
.end method

.method public o(ILax/j2/i0$c;J)Lax/j2/i0$c;
    .locals 21

    #@0
    .line 1
    sget-object v1, Lax/j2/i0$c;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    move-object/from16 v0, p0

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/c3/a0$b;->e:Lax/j2/v;

    .line 6
    #@6
    .line 7
    const/16 v18, 0x0

    .line 8
    #@8
    .line 9
    const-wide/16 v19, 0x0

    .line 10
    #@a
    .line 11
    const/4 v3, 0x0

    #@b
    .line 12
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    #@10
    .line 17
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    .line 19
    .line 20
    .line 21
    #@15
    .line 22
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    #@1a
    .line 27
    const/4 v10, 0x0

    #@1b
    .line 28
    const/4 v11, 0x1

    #@1c
    .line 29
    const/4 v12, 0x0

    #@1d
    .line 30
    const-wide/16 v13, 0x0

    .line 31
    #@1f
    .line 32
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    #@24
    .line 37
    const/16 v17, 0x0

    .line 38
    #@26
    .line 39
    move-object/from16 v0, p2

    .line 40
    #@28
    .line 41
    invoke-virtual/range {v0 .. v20}, Lax/j2/i0$c;->g(Ljava/lang/Object;Lax/j2/v;Ljava/lang/Object;JJJZZLax/j2/v$g;JJIIJ)Lax/j2/i0$c;

    .line 42
    .line 43
    #@2b
    .line 44
    const/4 v1, 0x1

    #@2c
    .line 45
    iput-boolean v1, v0, Lax/j2/i0$c;->k:Z

    .line 46
    #@2e
    .line 47
    return-object v0
.end method

.method public p()I
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method
