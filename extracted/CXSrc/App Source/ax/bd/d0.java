# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 11 fields • 3 methods • 0 annotations • max 30 registers

.class public final Lax/bd/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:Ljava/lang/Long;

.field public final i:Ljava/lang/Long;

.field public final j:Ljava/lang/Long;

.field public final k:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V
    .locals 13

    #@0
    .line 1
    move-wide/from16 v0, p3

    .line 2
    #@2
    .line 3
    move-wide/from16 v2, p5

    .line 4
    #@4
    .line 5
    move-wide/from16 v4, p7

    .line 6
    #@6
    .line 7
    move-wide/from16 v6, p11

    .line 8
    #@8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-static {p2}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 16
    .line 17
    #@11
    .line 18
    const/4 v8, 0x0

    #@12
    .line 19
    const/4 v9, 0x1

    #@13
    .line 20
    const-wide/16 v10, 0x0

    .line 21
    #@15
    .line 22
    cmp-long v12, v0, v10

    .line 23
    #@17
    .line 24
    if-ltz v12, :cond_0

    .line 25
    #@19
    .line 26
    const/4 v12, 0x1

    #@1a
    .line 27
    goto :goto_0

    #@1b
    .line 28
    :cond_0
    const/4 v12, 0x0

    #@1c
    .line 29
    :goto_0
    invoke-static {v12}, Lax/ic/k;->a(Z)V

    .line 30
    .line 31
    #@1f
    .line 32
    cmp-long v12, v2, v10

    .line 33
    #@21
    .line 34
    if-ltz v12, :cond_1

    .line 35
    #@23
    .line 36
    const/4 v12, 0x1

    #@24
    .line 37
    goto :goto_1

    #@25
    .line 38
    :cond_1
    const/4 v12, 0x0

    #@26
    .line 39
    :goto_1
    invoke-static {v12}, Lax/ic/k;->a(Z)V

    .line 40
    .line 41
    #@29
    .line 42
    cmp-long v12, v4, v10

    .line 43
    #@2b
    .line 44
    if-ltz v12, :cond_2

    .line 45
    #@2d
    .line 46
    const/4 v12, 0x1

    #@2e
    .line 47
    goto :goto_2

    #@2f
    .line 48
    :cond_2
    const/4 v12, 0x0

    #@30
    .line 49
    :goto_2
    invoke-static {v12}, Lax/ic/k;->a(Z)V

    .line 50
    .line 51
    #@33
    .line 52
    cmp-long v12, v6, v10

    .line 53
    #@35
    .line 54
    if-ltz v12, :cond_3

    .line 55
    #@37
    .line 56
    const/4 v8, 0x1

    #@38
    .line 57
    :cond_3
    invoke-static {v8}, Lax/ic/k;->a(Z)V

    .line 58
    .line 59
    #@3b
    .line 60
    iput-object p1, p0, Lax/bd/d0;->a:Ljava/lang/String;

    .line 61
    #@3d
    .line 62
    iput-object p2, p0, Lax/bd/d0;->b:Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    iput-wide v0, p0, Lax/bd/d0;->c:J

    .line 65
    #@41
    .line 66
    iput-wide v2, p0, Lax/bd/d0;->d:J

    .line 67
    #@43
    .line 68
    iput-wide v4, p0, Lax/bd/d0;->e:J

    .line 69
    #@45
    .line 70
    move-wide/from16 p1, p9

    .line 71
    #@47
    .line 72
    iput-wide p1, p0, Lax/bd/d0;->f:J

    .line 73
    #@49
    .line 74
    iput-wide v6, p0, Lax/bd/d0;->g:J

    .line 75
    #@4b
    .line 76
    move-object/from16 p1, p13

    .line 77
    #@4d
    .line 78
    iput-object p1, p0, Lax/bd/d0;->h:Ljava/lang/Long;

    .line 79
    #@4f
    .line 80
    move-object/from16 p1, p14

    .line 81
    #@51
    .line 82
    iput-object p1, p0, Lax/bd/d0;->i:Ljava/lang/Long;

    .line 83
    #@53
    .line 84
    move-object/from16 p1, p15

    .line 85
    #@55
    .line 86
    iput-object p1, p0, Lax/bd/d0;->j:Ljava/lang/Long;

    .line 87
    #@57
    .line 88
    move-object/from16 p1, p16

    .line 89
    #@59
    .line 90
    iput-object p1, p0, Lax/bd/d0;->k:Ljava/lang/Boolean;

    .line 91
    #@5b
    .line 92
    return-void
.end method


# virtual methods
.method public final a(J)Lax/bd/d0;
    .locals 18

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    new-instance v1, Lax/bd/d0;

    .line 4
    #@4
    .line 5
    iget-wide v6, v0, Lax/bd/d0;->d:J

    .line 6
    #@6
    .line 7
    iget-wide v8, v0, Lax/bd/d0;->e:J

    .line 8
    #@8
    .line 9
    iget-object v2, v0, Lax/bd/d0;->a:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    iget-object v3, v0, Lax/bd/d0;->b:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    iget-wide v4, v0, Lax/bd/d0;->c:J

    .line 14
    #@e
    .line 15
    iget-wide v12, v0, Lax/bd/d0;->g:J

    .line 16
    #@10
    .line 17
    iget-object v14, v0, Lax/bd/d0;->h:Ljava/lang/Long;

    .line 18
    #@12
    .line 19
    iget-object v15, v0, Lax/bd/d0;->i:Ljava/lang/Long;

    .line 20
    #@14
    .line 21
    iget-object v10, v0, Lax/bd/d0;->j:Ljava/lang/Long;

    .line 22
    #@16
    .line 23
    iget-object v11, v0, Lax/bd/d0;->k:Ljava/lang/Boolean;

    .line 24
    #@18
    .line 25
    move-object/from16 v16, v10

    .line 26
    #@1a
    .line 27
    move-object/from16 v17, v11

    .line 28
    #@1c
    .line 29
    move-wide/from16 v10, p1

    .line 30
    #@1e
    .line 31
    invoke-direct/range {v1 .. v17}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 32
    .line 33
    #@21
    .line 34
    return-object v1
.end method

.method public final b(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lax/bd/d0;
    .locals 18

    #@0
    .line 1
    move-object/from16 v0, p0

    .line 2
    #@2
    .line 3
    new-instance v1, Lax/bd/d0;

    .line 4
    #@4
    .line 5
    iget-object v2, v0, Lax/bd/d0;->a:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget-object v3, v0, Lax/bd/d0;->b:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    iget-wide v4, v0, Lax/bd/d0;->c:J

    .line 10
    #@a
    .line 11
    iget-wide v6, v0, Lax/bd/d0;->d:J

    .line 12
    #@c
    .line 13
    iget-wide v8, v0, Lax/bd/d0;->e:J

    .line 14
    #@e
    .line 15
    iget-wide v10, v0, Lax/bd/d0;->f:J

    .line 16
    #@10
    .line 17
    iget-wide v12, v0, Lax/bd/d0;->g:J

    .line 18
    #@12
    .line 19
    iget-object v14, v0, Lax/bd/d0;->h:Ljava/lang/Long;

    .line 20
    #@14
    .line 21
    move-object/from16 v15, p1

    .line 22
    #@16
    .line 23
    move-object/from16 v16, p2

    .line 24
    #@18
    .line 25
    move-object/from16 v17, p3

    .line 26
    #@1a
    .line 27
    invoke-direct/range {v1 .. v17}, Lax/bd/d0;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 28
    .line 29
    #@1d
    .line 30
    return-object v1
.end method
