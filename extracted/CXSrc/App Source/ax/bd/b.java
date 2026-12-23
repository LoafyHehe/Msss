# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 4 methods • 0 annotations • max 29 registers

.class public final Lax/bd/b;
.super Lax/bd/c;
.source "SourceFile"


# instance fields
.field public final g:Lax/xc/c3;

.field public final synthetic h:Lax/bd/e;


# direct methods
.method public constructor <init>(Lax/bd/e;Ljava/lang/String;ILax/xc/c3;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/b;->h:Lax/bd/e;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2, p3}, Lax/bd/c;-><init>(Ljava/lang/String;I)V

    .line 4
    .line 5
    #@5
    .line 6
    iput-object p4, p0, Lax/bd/b;->g:Lax/xc/c3;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/b;->g:Lax/xc/c3;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/xc/c3;->r()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public final c()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/b;->g:Lax/xc/c3;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/xc/c3;->w()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public final g(Ljava/lang/Long;Ljava/lang/Long;Lax/xc/k5;JLax/bd/d0;Z)Z
    .locals 21

    #@0
    move-object/from16 v0, p0

    #@2
    .line 1
    invoke-static {}, Lax/xc/jc;->a()V

    #@5
    iget-object v1, v0, Lax/bd/b;->h:Lax/bd/e;

    #@7
    iget-object v2, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    #@9
    check-cast v2, Lax/bd/d3;

    #@b
    .line 2
    iget-object v3, v2, Lax/bd/d3;->Z:Lax/bd/l;

    #@d
    iget-object v4, v2, Lax/bd/d3;->o0:Lax/bd/w1;

    #@f
    iget-object v2, v2, Lax/bd/d3;->s0:Lax/bd/p1;

    #@11
    .line 3
    sget-object v5, Lax/bd/a1;->G0:Lax/bd/z0;

    #@13
    .line 4
    iget-object v6, v0, Lax/bd/c;->a:Ljava/lang/String;

    #@15
    invoke-virtual {v3, v6, v5}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    #@18
    move-result v3

    #@19
    .line 5
    iget-object v5, v0, Lax/bd/b;->g:Lax/xc/c3;

    #@1b
    invoke-virtual {v5}, Lax/xc/c3;->B()Z

    #@1e
    move-result v7

    #@1f
    if-eqz v7, :cond_0

    #@21
    move-object/from16 v7, p6

    #@23
    iget-wide v7, v7, Lax/bd/d0;->e:J

    #@25
    goto :goto_0

    #@26
    :cond_0
    move-wide/from16 v7, p4

    #@28
    .line 6
    :goto_0
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@2b
    iget-object v9, v4, Lax/bd/w1;->w0:Lax/bd/u1;

    #@2d
    iget-object v10, v4, Lax/bd/w1;->r0:Lax/bd/u1;

    #@2f
    .line 7
    invoke-virtual {v4}, Lax/bd/w1;->o()Ljava/lang/String;

    #@32
    move-result-object v11

    #@33
    const/4 v12, 0x2

    #@34
    invoke-static {v11, v12}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    #@37
    move-result v11

    #@38
    iget v13, v0, Lax/bd/c;->b:I

    #@3a
    const/16 v16, 0x0

    #@3c
    if-eqz v11, :cond_6

    #@3e
    .line 8
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@41
    .line 9
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@44
    move-result-object v11

    #@45
    .line 10
    invoke-virtual {v5}, Lax/xc/c3;->q()Z

    #@48
    move-result v17

    #@49
    if-eqz v17, :cond_1

    #@4b
    invoke-virtual {v5}, Lax/xc/c3;->r()I

    #@4e
    move-result v17

    #@4f
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@52
    move-result-object v17

    #@53
    move-object/from16 v12, v17

    #@55
    goto :goto_1

    #@56
    :cond_1
    move-object/from16 v12, v16

    #@58
    .line 11
    :goto_1
    invoke-virtual {v5}, Lax/xc/c3;->s()Ljava/lang/String;

    #@5b
    move-result-object v15

    #@5c
    invoke-virtual {v2, v15}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@5f
    move-result-object v15

    #@60
    const-string v14, "Evaluating filter. audience, filter, event"

    #@62
    .line 12
    invoke-virtual {v9, v14, v11, v12, v15}, Lax/bd/u1;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    #@65
    .line 13
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@68
    .line 14
    iget-object v1, v1, Lax/bd/g8;->X:Lax/bd/b9;

    #@6a
    .line 15
    iget-object v1, v1, Lax/bd/b9;->p0:Lax/bd/e9;

    #@6c
    .line 16
    invoke-static {v1}, Lax/bd/b9;->T(Lax/bd/n8;)V

    #@6f
    .line 17
    new-instance v11, Ljava/lang/StringBuilder;

    #@71
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    #@74
    const-string v12, "\nevent_filter {\n"

    #@76
    .line 18
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    #@79
    invoke-virtual {v5}, Lax/xc/c3;->q()Z

    #@7c
    move-result v12

    #@7d
    if-eqz v12, :cond_2

    #@7f
    invoke-virtual {v5}, Lax/xc/c3;->r()I

    #@82
    move-result v12

    #@83
    .line 19
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@86
    move-result-object v12

    #@87
    const-string v14, "filter_id"

    #@89
    const/4 v15, 0x0

    #@8a
    invoke-static {v11, v15, v14, v12}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    #@8d
    goto :goto_2

    #@8e
    :cond_2
    const/4 v15, 0x0

    #@8f
    :goto_2
    iget-object v12, v1, Lax/bd/f4;->q:Ljava/lang/Object;

    #@91
    check-cast v12, Lax/bd/d3;

    #@93
    .line 20
    iget-object v12, v12, Lax/bd/d3;->s0:Lax/bd/p1;

    #@95
    .line 21
    invoke-virtual {v5}, Lax/xc/c3;->s()Ljava/lang/String;

    #@98
    move-result-object v14

    #@99
    .line 22
    invoke-virtual {v12, v14}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@9c
    move-result-object v12

    #@9d
    const-string v14, "event_name"

    #@9f
    .line 23
    invoke-static {v11, v15, v14, v12}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    #@a2
    invoke-virtual {v5}, Lax/xc/c3;->y()Z

    #@a5
    move-result v12

    #@a6
    invoke-virtual {v5}, Lax/xc/c3;->z()Z

    #@a9
    move-result v14

    #@aa
    invoke-virtual {v5}, Lax/xc/c3;->B()Z

    #@ad
    move-result v15

    #@ae
    .line 24
    invoke-static {v12, v14, v15}, Lax/bd/e9;->w(ZZZ)Ljava/lang/String;

    #@b1
    move-result-object v12

    #@b2
    .line 25
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    #@b5
    move-result v14

    #@b6
    if-nez v14, :cond_3

    #@b8
    const-string v14, "filter_type"

    #@ba
    const/4 v15, 0x0

    #@bb
    .line 26
    invoke-static {v11, v15, v14, v12}, Lax/bd/e9;->A(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    #@be
    :cond_3
    invoke-virtual {v5}, Lax/xc/c3;->w()Z

    #@c1
    move-result v12

    #@c2
    if-eqz v12, :cond_4

    #@c4
    .line 27
    invoke-virtual {v5}, Lax/xc/c3;->x()Lax/xc/h3;

    #@c7
    move-result-object v12

    #@c8
    const-string v14, "event_count_filter"

    #@ca
    const/4 v15, 0x1

    #@cb
    invoke-static {v11, v15, v14, v12}, Lax/bd/e9;->B(Ljava/lang/StringBuilder;ILjava/lang/String;Lax/xc/h3;)V

    #@ce
    .line 28
    :cond_4
    invoke-virtual {v5}, Lax/xc/c3;->u()I

    #@d1
    move-result v12

    #@d2
    if-lez v12, :cond_5

    #@d4
    const-string v12, "  filters {\n"

    #@d6
    .line 29
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    #@d9
    invoke-virtual {v5}, Lax/xc/c3;->t()Ljava/util/List;

    #@dc
    move-result-object v12

    #@dd
    .line 30
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@e0
    move-result-object v12

    #@e1
    :goto_3
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    #@e4
    move-result v14

    #@e5
    if-eqz v14, :cond_5

    #@e7
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@ea
    move-result-object v14

    #@eb
    check-cast v14, Lax/xc/e3;

    #@ed
    const/4 v15, 0x2

    #@ee
    .line 31
    invoke-virtual {v1, v11, v15, v14}, Lax/bd/e9;->t(Ljava/lang/StringBuilder;ILax/xc/e3;)V

    #@f1
    goto :goto_3

    #@f2
    :cond_5
    const/4 v15, 0x1

    #@f3
    .line 32
    invoke-static {v11, v15}, Lax/bd/e9;->u(Ljava/lang/StringBuilder;I)V

    #@f6
    const-string v1, "}\n}\n"

    #@f8
    .line 33
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    #@fb
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    #@fe
    move-result-object v1

    #@ff
    .line 34
    const-string v11, "Filter definition"

    #@101
    invoke-virtual {v9, v1, v11}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@104
    .line 35
    :cond_6
    invoke-virtual {v5}, Lax/xc/c3;->q()Z

    #@107
    move-result v1

    #@108
    if-eqz v1, :cond_7

    #@10a
    invoke-virtual {v5}, Lax/xc/c3;->r()I

    #@10d
    move-result v1

    #@10e
    const/16 v11, 0x100

    #@110
    if-le v1, v11, :cond_8

    #@112
    :cond_7
    move-object/from16 v19, v4

    #@114
    goto/16 :goto_19

    #@116
    .line 36
    :cond_8
    invoke-virtual {v5}, Lax/xc/c3;->y()Z

    #@119
    move-result v1

    #@11a
    .line 37
    invoke-virtual {v5}, Lax/xc/c3;->z()Z

    #@11d
    move-result v6

    #@11e
    .line 38
    invoke-virtual {v5}, Lax/xc/c3;->B()Z

    #@121
    move-result v11

    #@122
    if-nez v1, :cond_9

    #@124
    if-nez v6, :cond_9

    #@126
    if-eqz v11, :cond_a

    #@128
    :cond_9
    const/4 v1, 0x1

    #@129
    goto :goto_4

    #@12a
    :cond_a
    const/4 v1, 0x0

    #@12b
    :goto_4
    if-eqz p7, :cond_c

    #@12d
    if-nez v1, :cond_c

    #@12f
    .line 39
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@132
    .line 40
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@135
    move-result-object v1

    #@136
    .line 41
    invoke-virtual {v5}, Lax/xc/c3;->q()Z

    #@139
    move-result v2

    #@13a
    if-eqz v2, :cond_b

    #@13c
    invoke-virtual {v5}, Lax/xc/c3;->r()I

    #@13f
    move-result v2

    #@140
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@143
    move-result-object v16

    #@144
    :cond_b
    move-object/from16 v2, v16

    #@146
    const-string v3, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"

    #@148
    .line 42
    invoke-virtual {v9, v3, v1, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@14b
    const/4 v15, 0x1

    #@14c
    return v15

    #@14d
    :cond_c
    invoke-virtual/range {p3 .. p3}, Lax/xc/k5;->t()Ljava/lang/String;

    #@150
    move-result-object v6

    #@151
    .line 43
    invoke-virtual {v5}, Lax/xc/c3;->w()Z

    #@154
    move-result v11

    #@155
    const-wide/16 v12, 0x0

    #@157
    if-eqz v11, :cond_e

    #@159
    .line 44
    invoke-virtual {v5}, Lax/xc/c3;->x()Lax/xc/h3;

    #@15c
    move-result-object v11

    #@15d
    .line 45
    :try_start_0
    new-instance v14, Ljava/math/BigDecimal;

    #@15f
    invoke-direct {v14, v7, v8}, Ljava/math/BigDecimal;-><init>(J)V

    #@162
    invoke-static {v14, v11, v12, v13}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    #@165
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    #@166
    goto :goto_5

    #@167
    :catch_0
    nop

    #@168
    move-object/from16 v7, v16

    #@16a
    :goto_5
    if-nez v7, :cond_d

    #@16c
    :goto_6
    move/from16 v20, v3

    #@16e
    move-object/from16 v19, v4

    #@170
    goto/16 :goto_13

    #@172
    .line 46
    :cond_d
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    #@175
    move-result v7

    #@176
    if-nez v7, :cond_e

    #@178
    .line 47
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    #@17a
    goto :goto_6

    #@17b
    :cond_e
    new-instance v7, Ljava/util/HashSet;

    #@17d
    .line 48
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    #@180
    .line 49
    invoke-virtual {v5}, Lax/xc/c3;->t()Ljava/util/List;

    #@183
    move-result-object v8

    #@184
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@187
    move-result-object v8

    #@188
    :goto_7
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    #@18b
    move-result v11

    #@18c
    if-eqz v11, :cond_10

    #@18e
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@191
    move-result-object v11

    #@192
    check-cast v11, Lax/xc/e3;

    #@194
    .line 50
    invoke-virtual {v11}, Lax/xc/e3;->x()Ljava/lang/String;

    #@197
    move-result-object v14

    #@198
    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    #@19b
    move-result v14

    #@19c
    if-eqz v14, :cond_f

    #@19e
    .line 51
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@1a1
    .line 52
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@1a4
    move-result-object v2

    #@1a5
    const-string v6, "null or empty param name in filter. event"

    #@1a7
    .line 53
    invoke-virtual {v10, v2, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@1aa
    goto :goto_6

    #@1ab
    .line 54
    :cond_f
    invoke-virtual {v11}, Lax/xc/e3;->x()Ljava/lang/String;

    #@1ae
    move-result-object v11

    #@1af
    invoke-virtual {v7, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    #@1b2
    goto :goto_7

    #@1b3
    .line 55
    :cond_10
    new-instance v8, Lax/a0/a;

    #@1b5
    invoke-direct {v8}, Lax/a0/a;-><init>()V

    #@1b8
    invoke-virtual/range {p3 .. p3}, Lax/xc/k5;->q()Ljava/util/List;

    #@1bb
    move-result-object v11

    #@1bc
    .line 56
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@1bf
    move-result-object v11

    #@1c0
    :cond_11
    :goto_8
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    #@1c3
    move-result v14

    #@1c4
    if-eqz v14, :cond_17

    #@1c6
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@1c9
    move-result-object v14

    #@1ca
    check-cast v14, Lax/xc/n5;

    #@1cc
    .line 57
    invoke-virtual {v14}, Lax/xc/n5;->r()Ljava/lang/String;

    #@1cf
    move-result-object v15

    #@1d0
    invoke-virtual {v7, v15}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    #@1d3
    move-result v15

    #@1d4
    if-eqz v15, :cond_11

    #@1d6
    .line 58
    invoke-virtual {v14}, Lax/xc/n5;->u()Z

    #@1d9
    move-result v15

    #@1da
    if-eqz v15, :cond_13

    #@1dc
    .line 59
    invoke-virtual {v14}, Lax/xc/n5;->r()Ljava/lang/String;

    #@1df
    move-result-object v15

    #@1e0
    invoke-virtual {v14}, Lax/xc/n5;->u()Z

    #@1e3
    move-result v17

    #@1e4
    if-eqz v17, :cond_12

    #@1e6
    invoke-virtual {v14}, Lax/xc/n5;->v()J

    #@1e9
    move-result-wide v17

    #@1ea
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@1ed
    move-result-object v14

    #@1ee
    goto :goto_9

    #@1ef
    :cond_12
    move-object/from16 v14, v16

    #@1f1
    :goto_9
    invoke-virtual {v8, v15, v14}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@1f4
    goto :goto_8

    #@1f5
    .line 60
    :cond_13
    invoke-virtual {v14}, Lax/xc/n5;->y()Z

    #@1f8
    move-result v15

    #@1f9
    if-eqz v15, :cond_15

    #@1fb
    .line 61
    invoke-virtual {v14}, Lax/xc/n5;->r()Ljava/lang/String;

    #@1fe
    move-result-object v15

    #@1ff
    invoke-virtual {v14}, Lax/xc/n5;->y()Z

    #@202
    move-result v17

    #@203
    if-eqz v17, :cond_14

    #@205
    invoke-virtual {v14}, Lax/xc/n5;->z()D

    #@208
    move-result-wide v17

    #@209
    invoke-static/range {v17 .. v18}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    #@20c
    move-result-object v14

    #@20d
    goto :goto_a

    #@20e
    :cond_14
    move-object/from16 v14, v16

    #@210
    .line 62
    :goto_a
    invoke-virtual {v8, v15, v14}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@213
    goto :goto_8

    #@214
    .line 63
    :cond_15
    invoke-virtual {v14}, Lax/xc/n5;->s()Z

    #@217
    move-result v15

    #@218
    if-eqz v15, :cond_16

    #@21a
    .line 64
    invoke-virtual {v14}, Lax/xc/n5;->r()Ljava/lang/String;

    #@21d
    move-result-object v15

    #@21e
    invoke-virtual {v14}, Lax/xc/n5;->t()Ljava/lang/String;

    #@221
    move-result-object v14

    #@222
    invoke-virtual {v8, v15, v14}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    #@225
    goto :goto_8

    #@226
    .line 65
    :cond_16
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@229
    .line 66
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@22c
    move-result-object v6

    #@22d
    .line 67
    invoke-virtual {v14}, Lax/xc/n5;->r()Ljava/lang/String;

    #@230
    move-result-object v7

    #@231
    invoke-virtual {v2, v7}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@234
    move-result-object v2

    #@235
    const-string v7, "Unknown value for param. event, param"

    #@237
    .line 68
    invoke-virtual {v10, v7, v6, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@23a
    goto/16 :goto_6

    #@23c
    .line 69
    :cond_17
    invoke-virtual {v5}, Lax/xc/c3;->t()Ljava/util/List;

    #@23f
    move-result-object v7

    #@240
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    #@243
    move-result-object v7

    #@244
    :goto_b
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    #@247
    move-result v11

    #@248
    if-eqz v11, :cond_29

    #@24a
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    #@24d
    move-result-object v11

    #@24e
    check-cast v11, Lax/xc/e3;

    #@250
    .line 70
    invoke-virtual {v11}, Lax/xc/e3;->u()Z

    #@253
    move-result v14

    #@254
    if-eqz v14, :cond_18

    #@256
    invoke-virtual {v11}, Lax/xc/e3;->v()Z

    #@259
    move-result v14

    #@25a
    if-eqz v14, :cond_18

    #@25c
    const/4 v14, 0x1

    #@25d
    goto :goto_c

    #@25e
    :cond_18
    const/4 v14, 0x0

    #@25f
    .line 71
    :goto_c
    invoke-virtual {v11}, Lax/xc/e3;->x()Ljava/lang/String;

    #@262
    move-result-object v15

    #@263
    .line 72
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    #@266
    move-result v17

    #@267
    if-eqz v17, :cond_19

    #@269
    .line 73
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@26c
    .line 74
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@26f
    move-result-object v2

    #@270
    const-string v6, "Event has empty param name. event"

    #@272
    .line 75
    invoke-virtual {v10, v2, v6}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@275
    goto/16 :goto_6

    #@277
    .line 76
    :cond_19
    invoke-virtual {v8, v15}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    #@27a
    move-result-object v12

    #@27b
    .line 77
    instance-of v13, v12, Ljava/lang/Long;

    #@27d
    if-eqz v13, :cond_1d

    #@27f
    .line 78
    invoke-virtual {v11}, Lax/xc/e3;->s()Z

    #@282
    move-result v13

    #@283
    if-nez v13, :cond_1a

    #@285
    .line 79
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@288
    .line 80
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@28b
    move-result-object v6

    #@28c
    .line 81
    invoke-virtual {v2, v15}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@28f
    move-result-object v2

    #@290
    const-string v7, "No number filter for long param. event, param"

    #@292
    .line 82
    invoke-virtual {v10, v7, v6, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@295
    goto/16 :goto_6

    #@297
    .line 83
    :cond_1a
    check-cast v12, Ljava/lang/Long;

    #@299
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    #@29c
    move-result-wide v12

    #@29d
    invoke-virtual {v11}, Lax/xc/e3;->t()Lax/xc/h3;

    #@2a0
    move-result-object v11

    #@2a1
    .line 84
    :try_start_1
    new-instance v15, Ljava/math/BigDecimal;

    #@2a3
    invoke-direct {v15, v12, v13}, Ljava/math/BigDecimal;-><init>(J)V

    #@2a6
    const-wide/16 v12, 0x0

    #@2a8
    invoke-static {v15, v11, v12, v13}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    #@2ab
    move-result-object v11
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    #@2ac
    goto :goto_d

    #@2ad
    :catch_1
    nop

    #@2ae
    move-object/from16 v11, v16

    #@2b0
    :goto_d
    if-nez v11, :cond_1b

    #@2b2
    goto/16 :goto_6

    #@2b4
    .line 85
    :cond_1b
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    #@2b7
    move-result v11

    #@2b8
    if-ne v11, v14, :cond_1c

    #@2ba
    .line 86
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    #@2bc
    goto/16 :goto_6

    #@2be
    :cond_1c
    const-wide/16 v12, 0x0

    #@2c0
    goto :goto_b

    #@2c1
    .line 87
    :cond_1d
    instance-of v13, v12, Ljava/lang/Double;

    #@2c3
    if-eqz v13, :cond_20

    #@2c5
    .line 88
    invoke-virtual {v11}, Lax/xc/e3;->s()Z

    #@2c8
    move-result v13

    #@2c9
    if-nez v13, :cond_1e

    #@2cb
    .line 89
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@2ce
    .line 90
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@2d1
    move-result-object v6

    #@2d2
    .line 91
    invoke-virtual {v2, v15}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@2d5
    move-result-object v2

    #@2d6
    const-string v7, "No number filter for double param. event, param"

    #@2d8
    .line 92
    invoke-virtual {v10, v7, v6, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@2db
    goto/16 :goto_6

    #@2dd
    .line 93
    :cond_1e
    check-cast v12, Ljava/lang/Double;

    #@2df
    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    #@2e2
    move-result-wide v12

    #@2e3
    invoke-virtual {v11}, Lax/xc/e3;->t()Lax/xc/h3;

    #@2e6
    move-result-object v11

    #@2e7
    .line 94
    :try_start_2
    new-instance v15, Ljava/math/BigDecimal;

    #@2e9
    invoke-direct {v15, v12, v13}, Ljava/math/BigDecimal;-><init>(D)V

    #@2ec
    invoke-static {v12, v13}, Ljava/lang/Math;->ulp(D)D

    #@2ef
    move-result-wide v12

    #@2f0
    invoke-static {v15, v11, v12, v13}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    #@2f3
    move-result-object v11
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    #@2f4
    goto :goto_e

    #@2f5
    :catch_2
    nop

    #@2f6
    move-object/from16 v11, v16

    #@2f8
    :goto_e
    if-nez v11, :cond_1f

    #@2fa
    goto/16 :goto_6

    #@2fc
    .line 95
    :cond_1f
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    #@2ff
    move-result v11

    #@300
    if-ne v11, v14, :cond_1c

    #@302
    .line 96
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    #@304
    goto/16 :goto_6

    #@306
    .line 97
    :cond_20
    instance-of v13, v12, Ljava/lang/String;

    #@308
    if-eqz v13, :cond_27

    #@30a
    .line 98
    invoke-virtual {v11}, Lax/xc/e3;->q()Z

    #@30d
    move-result v13

    #@30e
    if-eqz v13, :cond_21

    #@310
    .line 99
    check-cast v12, Ljava/lang/String;

    #@312
    invoke-virtual {v11}, Lax/xc/e3;->r()Lax/xc/m3;

    #@315
    move-result-object v11

    #@316
    .line 100
    invoke-static {v4}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@319
    .line 101
    invoke-static {v12, v11, v4}, Lax/bd/c;->e(Ljava/lang/String;Lax/xc/m3;Lax/bd/w1;)Ljava/lang/Boolean;

    #@31c
    move-result-object v11

    #@31d
    move/from16 v20, v3

    #@31f
    move-object/from16 v19, v4

    #@321
    :goto_f
    const-wide/16 v3, 0x0

    #@323
    goto :goto_12

    #@324
    .line 102
    :cond_21
    invoke-virtual {v11}, Lax/xc/e3;->s()Z

    #@327
    move-result v13

    #@328
    if-eqz v13, :cond_26

    #@32a
    .line 103
    check-cast v12, Ljava/lang/String;

    #@32c
    invoke-static {v12}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    #@32f
    move-result v13

    #@330
    if-eqz v13, :cond_25

    #@332
    .line 104
    invoke-virtual {v11}, Lax/xc/e3;->t()Lax/xc/h3;

    #@335
    move-result-object v11

    #@336
    .line 105
    invoke-static {v12}, Lax/bd/e9;->J(Ljava/lang/String;)Z

    #@339
    move-result v13

    #@33a
    if-nez v13, :cond_22

    #@33c
    move/from16 v20, v3

    #@33e
    move-object/from16 v19, v4

    #@340
    move-object/from16 v11, v16

    #@342
    goto :goto_f

    #@343
    :cond_22
    :try_start_3
    new-instance v13, Ljava/math/BigDecimal;

    #@345
    .line 106
    invoke-direct {v13, v12}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_4

    #@348
    move/from16 v20, v3

    #@34a
    move-object/from16 v19, v4

    #@34c
    const-wide/16 v3, 0x0

    #@34e
    :try_start_4
    invoke-static {v13, v11, v3, v4}, Lax/bd/c;->f(Ljava/math/BigDecimal;Lax/xc/h3;D)Ljava/lang/Boolean;

    #@351
    move-result-object v11
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_3

    #@352
    goto :goto_12

    #@353
    :catch_3
    :goto_10
    nop

    #@354
    goto :goto_11

    #@355
    :catch_4
    move/from16 v20, v3

    #@357
    move-object/from16 v19, v4

    #@359
    const-wide/16 v3, 0x0

    #@35b
    goto :goto_10

    #@35c
    :goto_11
    move-object/from16 v11, v16

    #@35e
    :goto_12
    if-nez v11, :cond_23

    #@360
    goto/16 :goto_13

    #@362
    .line 107
    :cond_23
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    #@365
    move-result v11

    #@366
    if-ne v11, v14, :cond_24

    #@368
    .line 108
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    #@36a
    goto :goto_13

    #@36b
    :cond_24
    move-wide v12, v3

    #@36c
    move-object/from16 v4, v19

    #@36e
    move/from16 v3, v20

    #@370
    goto/16 :goto_b

    #@372
    :cond_25
    move/from16 v20, v3

    #@374
    move-object/from16 v19, v4

    #@376
    .line 109
    invoke-static/range {v19 .. v19}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@379
    .line 110
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@37c
    move-result-object v3

    #@37d
    .line 111
    invoke-virtual {v2, v15}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@380
    move-result-object v2

    #@381
    const-string v4, "Invalid param value for number filter. event, param"

    #@383
    .line 112
    invoke-virtual {v10, v4, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@386
    goto :goto_13

    #@387
    :cond_26
    move/from16 v20, v3

    #@389
    move-object/from16 v19, v4

    #@38b
    .line 113
    invoke-static/range {v19 .. v19}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@38e
    .line 114
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@391
    move-result-object v3

    #@392
    .line 115
    invoke-virtual {v2, v15}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@395
    move-result-object v2

    #@396
    const-string v4, "No filter for String param. event, param"

    #@398
    .line 116
    invoke-virtual {v10, v4, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@39b
    goto :goto_13

    #@39c
    :cond_27
    move/from16 v20, v3

    #@39e
    move-object/from16 v19, v4

    #@3a0
    if-nez v12, :cond_28

    #@3a2
    .line 117
    invoke-static/range {v19 .. v19}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@3a5
    .line 118
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@3a8
    move-result-object v3

    #@3a9
    .line 119
    invoke-virtual {v2, v15}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@3ac
    move-result-object v2

    #@3ad
    const-string v4, "Missing param for filter. event, param"

    #@3af
    .line 120
    invoke-virtual {v9, v4, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@3b2
    .line 121
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    #@3b4
    goto :goto_13

    #@3b5
    .line 122
    :cond_28
    invoke-static/range {v19 .. v19}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@3b8
    .line 123
    invoke-virtual {v2, v6}, Lax/bd/p1;->a(Ljava/lang/String;)Ljava/lang/String;

    #@3bb
    move-result-object v3

    #@3bc
    .line 124
    invoke-virtual {v2, v15}, Lax/bd/p1;->b(Ljava/lang/String;)Ljava/lang/String;

    #@3bf
    move-result-object v2

    #@3c0
    const-string v4, "Unknown param type. event, param"

    #@3c2
    .line 125
    invoke-virtual {v10, v4, v3, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@3c5
    goto :goto_13

    #@3c6
    :cond_29
    move/from16 v20, v3

    #@3c8
    move-object/from16 v19, v4

    #@3ca
    .line 126
    sget-object v16, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    #@3cc
    .line 127
    :goto_13
    invoke-static/range {v19 .. v19}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@3cf
    if-nez v16, :cond_2a

    #@3d1
    .line 128
    const-string v2, "null"

    #@3d3
    goto :goto_14

    #@3d4
    :cond_2a
    move-object/from16 v2, v16

    #@3d6
    :goto_14
    const-string v3, "Event filter result"

    #@3d8
    invoke-virtual {v9, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    #@3db
    if-nez v16, :cond_2b

    #@3dd
    const/4 v15, 0x0

    #@3de
    return v15

    #@3df
    .line 129
    :cond_2b
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    #@3e1
    iput-object v2, v0, Lax/bd/c;->c:Ljava/lang/Boolean;

    #@3e3
    .line 130
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    #@3e6
    move-result v3

    #@3e7
    if-nez v3, :cond_2d

    #@3e9
    :cond_2c
    :goto_15
    const/4 v15, 0x1

    #@3ea
    goto :goto_18

    #@3eb
    :cond_2d
    iput-object v2, v0, Lax/bd/c;->d:Ljava/lang/Boolean;

    #@3ed
    if-eqz v1, :cond_2c

    #@3ef
    invoke-virtual/range {p3 .. p3}, Lax/xc/k5;->u()Z

    #@3f2
    move-result v1

    #@3f3
    if-eqz v1, :cond_2c

    #@3f5
    invoke-virtual/range {p3 .. p3}, Lax/xc/k5;->v()J

    #@3f8
    move-result-wide v1

    #@3f9
    .line 131
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    #@3fc
    move-result-object v1

    #@3fd
    .line 132
    invoke-virtual {v5}, Lax/xc/c3;->z()Z

    #@400
    move-result v2

    #@401
    if-eqz v2, :cond_30

    #@403
    if-eqz v20, :cond_2f

    #@405
    .line 133
    invoke-virtual {v5}, Lax/xc/c3;->w()Z

    #@408
    move-result v2

    #@409
    if-nez v2, :cond_2e

    #@40b
    goto :goto_16

    #@40c
    :cond_2e
    move-object/from16 v1, p1

    #@40e
    :cond_2f
    :goto_16
    iput-object v1, v0, Lax/bd/c;->f:Ljava/lang/Long;

    #@410
    goto :goto_15

    #@411
    :cond_30
    if-eqz v20, :cond_32

    #@413
    .line 134
    invoke-virtual {v5}, Lax/xc/c3;->w()Z

    #@416
    move-result v2

    #@417
    if-nez v2, :cond_31

    #@419
    goto :goto_17

    #@41a
    :cond_31
    move-object/from16 v1, p2

    #@41c
    :cond_32
    :goto_17
    iput-object v1, v0, Lax/bd/c;->e:Ljava/lang/Long;

    #@41e
    goto :goto_15

    #@41f
    :goto_18
    return v15

    #@420
    .line 135
    :goto_19
    invoke-static/range {v19 .. v19}, Lax/bd/d3;->m(Lax/bd/g4;)V

    #@423
    .line 136
    invoke-static {v6}, Lax/bd/w1;->m(Ljava/lang/String;)Lax/bd/v1;

    #@426
    move-result-object v1

    #@427
    .line 137
    invoke-virtual {v5}, Lax/xc/c3;->q()Z

    #@42a
    move-result v2

    #@42b
    if-eqz v2, :cond_33

    #@42d
    invoke-virtual {v5}, Lax/xc/c3;->r()I

    #@430
    move-result v2

    #@431
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    #@434
    move-result-object v16

    #@435
    :cond_33
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    #@438
    move-result-object v2

    #@439
    const-string v3, "Invalid event filter ID. appId, id"

    #@43b
    .line 138
    invoke-virtual {v10, v3, v1, v2}, Lax/bd/u1;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    #@43e
    const/4 v15, 0x0

    #@43f
    return v15
.end method
