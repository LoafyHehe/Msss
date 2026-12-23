# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 10 fields • 8 methods • 2 annotations • max 18 registers

.class public final Lax/c3/g1;
.super Lax/c3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lax/c3/g1$b;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final h:Lax/o2/j;

.field private final i:Lax/o2/f$a;

.field private final j:Lax/j2/s;

.field private final k:J

.field private final l:Lax/g3/k;

.field private final m:Z

.field private final n:Lax/j2/i0;

.field private final o:Lax/j2/v;

.field private final p:Lax/mf/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/mf/u<",
            "Lax/h3/d;",
            ">;"
        }
    .end annotation
.end field

.field private q:Lax/o2/y;


# direct methods
.method private constructor <init>(Ljava/lang/String;Lax/j2/v$k;Lax/o2/f$a;JLax/g3/k;ZLjava/lang/Object;Lax/mf/u;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lax/j2/v$k;",
            "Lax/o2/f$a;",
            "J",
            "Lax/g3/k;",
            "Z",
            "Ljava/lang/Object;",
            "Lax/mf/u<",
            "Lax/h3/d;",
            ">;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Lax/c3/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p3, p0, Lax/c3/g1;->i:Lax/o2/f$a;

    .line 5
    #@5
    .line 6
    iput-wide p4, p0, Lax/c3/g1;->k:J

    .line 7
    #@7
    .line 8
    iput-object p6, p0, Lax/c3/g1;->l:Lax/g3/k;

    .line 9
    #@9
    .line 10
    iput-boolean p7, p0, Lax/c3/g1;->m:Z

    .line 11
    #@b
    .line 12
    new-instance p3, Lax/j2/v$c;

    .line 13
    #@d
    .line 14
    invoke-direct {p3}, Lax/j2/v$c;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    sget-object p6, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 18
    #@12
    .line 19
    invoke-virtual {p3, p6}, Lax/j2/v$c;->f(Landroid/net/Uri;)Lax/j2/v$c;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object p3

    #@16
    .line 23
    iget-object p6, p2, Lax/j2/v$k;->a:Landroid/net/Uri;

    .line 24
    #@18
    .line 25
    invoke-virtual {p6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p6

    #@1c
    .line 29
    invoke-virtual {p3, p6}, Lax/j2/v$c;->c(Ljava/lang/String;)Lax/j2/v$c;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object p3

    #@20
    .line 33
    invoke-static {p2}, Lax/nf/x;->A(Ljava/lang/Object;)Lax/nf/x;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object p6

    #@24
    .line 37
    invoke-virtual {p3, p6}, Lax/j2/v$c;->d(Ljava/util/List;)Lax/j2/v$c;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p3

    #@28
    .line 41
    move-object/from16 p6, p8

    .line 42
    #@2a
    .line 43
    invoke-virtual {p3, p6}, Lax/j2/v$c;->e(Ljava/lang/Object;)Lax/j2/v$c;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object p3

    #@2e
    .line 47
    invoke-virtual {p3}, Lax/j2/v$c;->a()Lax/j2/v;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v7

    #@32
    .line 51
    iput-object v7, p0, Lax/c3/g1;->o:Lax/j2/v;

    .line 52
    #@34
    .line 53
    new-instance p3, Lax/j2/s$b;

    .line 54
    #@36
    .line 55
    invoke-direct {p3}, Lax/j2/s$b;-><init>()V

    .line 56
    .line 57
    #@39
    .line 58
    iget-object p6, p2, Lax/j2/v$k;->b:Ljava/lang/String;

    .line 59
    #@3b
    .line 60
    const-string p7, "text/x-unknown"

    .line 61
    #@3d
    .line 62
    invoke-static {p6, p7}, Lax/mf/h;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    #@40
    .line 65
    move-result-object p6

    #@41
    .line 66
    check-cast p6, Ljava/lang/String;

    .line 67
    #@43
    .line 68
    invoke-virtual {p3, p6}, Lax/j2/s$b;->y0(Ljava/lang/String;)Lax/j2/s$b;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object p3

    #@47
    .line 72
    iget-object p6, p2, Lax/j2/v$k;->c:Ljava/lang/String;

    .line 73
    #@49
    .line 74
    invoke-virtual {p3, p6}, Lax/j2/s$b;->n0(Ljava/lang/String;)Lax/j2/s$b;

    .line 75
    .line 76
    #@4c
    .line 77
    move-result-object p3

    #@4d
    .line 78
    iget p6, p2, Lax/j2/v$k;->d:I

    .line 79
    #@4f
    .line 80
    invoke-virtual {p3, p6}, Lax/j2/s$b;->A0(I)Lax/j2/s$b;

    .line 81
    .line 82
    #@52
    .line 83
    move-result-object p3

    #@53
    .line 84
    iget p6, p2, Lax/j2/v$k;->e:I

    .line 85
    #@55
    .line 86
    invoke-virtual {p3, p6}, Lax/j2/s$b;->w0(I)Lax/j2/s$b;

    .line 87
    .line 88
    #@58
    .line 89
    move-result-object p3

    #@59
    .line 90
    iget-object p6, p2, Lax/j2/v$k;->f:Ljava/lang/String;

    .line 91
    #@5b
    .line 92
    invoke-virtual {p3, p6}, Lax/j2/s$b;->l0(Ljava/lang/String;)Lax/j2/s$b;

    .line 93
    .line 94
    #@5e
    .line 95
    move-result-object p3

    #@5f
    .line 96
    iget-object p6, p2, Lax/j2/v$k;->g:Ljava/lang/String;

    .line 97
    #@61
    .line 98
    if-eqz p6, :cond_0

    .line 99
    #@63
    .line 100
    move-object p1, p6

    #@64
    .line 101
    :cond_0
    invoke-virtual {p3, p1}, Lax/j2/s$b;->j0(Ljava/lang/String;)Lax/j2/s$b;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object p1

    #@68
    .line 105
    invoke-virtual {p1}, Lax/j2/s$b;->P()Lax/j2/s;

    .line 106
    .line 107
    #@6b
    .line 108
    move-result-object p1

    #@6c
    .line 109
    iput-object p1, p0, Lax/c3/g1;->j:Lax/j2/s;

    .line 110
    #@6e
    .line 111
    new-instance p1, Lax/o2/j$b;

    .line 112
    #@70
    .line 113
    invoke-direct {p1}, Lax/o2/j$b;-><init>()V

    .line 114
    .line 115
    #@73
    .line 116
    iget-object p2, p2, Lax/j2/v$k;->a:Landroid/net/Uri;

    .line 117
    #@75
    .line 118
    invoke-virtual {p1, p2}, Lax/o2/j$b;->i(Landroid/net/Uri;)Lax/o2/j$b;

    .line 119
    .line 120
    #@78
    .line 121
    move-result-object p1

    #@79
    .line 122
    const/4 p2, 0x1

    #@7a
    .line 123
    invoke-virtual {p1, p2}, Lax/o2/j$b;->b(I)Lax/o2/j$b;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object p1

    #@7e
    .line 127
    invoke-virtual {p1}, Lax/o2/j$b;->a()Lax/o2/j;

    .line 128
    .line 129
    #@81
    .line 130
    move-result-object p1

    #@82
    .line 131
    iput-object p1, p0, Lax/c3/g1;->h:Lax/o2/j;

    .line 132
    #@84
    .line 133
    new-instance v0, Lax/c3/e1;

    .line 134
    #@86
    .line 135
    const/4 v5, 0x0

    #@87
    .line 136
    const/4 v6, 0x0

    #@88
    .line 137
    const/4 v3, 0x1

    #@89
    .line 138
    const/4 v4, 0x0

    #@8a
    .line 139
    move-wide v1, p4

    #@8b
    .line 140
    invoke-direct/range {v0 .. v7}, Lax/c3/e1;-><init>(JZZZLjava/lang/Object;Lax/j2/v;)V

    .line 141
    .line 142
    #@8e
    .line 143
    iput-object v0, p0, Lax/c3/g1;->n:Lax/j2/i0;

    .line 144
    #@90
    .line 145
    move-object/from16 p1, p9

    .line 146
    #@92
    .line 147
    iput-object p1, p0, Lax/c3/g1;->p:Lax/mf/u;

    .line 148
    #@94
    .line 149
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lax/j2/v$k;Lax/o2/f$a;JLax/g3/k;ZLjava/lang/Object;Lax/mf/u;Lax/c3/g1$a;)V
    .locals 0

    #@0
    .line 150
    invoke-direct/range {p0 .. p9}, Lax/c3/g1;-><init>(Ljava/lang/String;Lax/j2/v$k;Lax/o2/f$a;JLax/g3/k;ZLjava/lang/Object;Lax/mf/u;)V

    #@3
    return-void
.end method


# virtual methods
.method public A(Lax/o2/y;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/c3/g1;->q:Lax/o2/y;

    .line 2
    #@2
    .line 3
    iget-object p1, p0, Lax/c3/g1;->n:Lax/j2/i0;

    .line 4
    #@4
    .line 5
    invoke-virtual {p0, p1}, Lax/c3/a;->B(Lax/j2/i0;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-void
.end method

.method public C()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public b(Lax/c3/d0$b;Lax/g3/b;J)Lax/c3/c0;
    .locals 11

    #@0
    .line 1
    new-instance v0, Lax/c3/f1;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/g1;->h:Lax/o2/j;

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/c3/g1;->i:Lax/o2/f$a;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/c3/g1;->q:Lax/o2/y;

    .line 8
    #@8
    .line 9
    iget-object v4, p0, Lax/c3/g1;->j:Lax/j2/s;

    .line 10
    #@a
    .line 11
    iget-wide v5, p0, Lax/c3/g1;->k:J

    .line 12
    #@c
    .line 13
    iget-object v7, p0, Lax/c3/g1;->l:Lax/g3/k;

    .line 14
    #@e
    .line 15
    invoke-virtual {p0, p1}, Lax/c3/a;->u(Lax/c3/d0$b;)Lax/c3/l0$a;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v8

    #@12
    .line 19
    iget-boolean v9, p0, Lax/c3/g1;->m:Z

    .line 20
    #@14
    .line 21
    iget-object p1, p0, Lax/c3/g1;->p:Lax/mf/u;

    .line 22
    #@16
    .line 23
    if-eqz p1, :cond_0

    .line 24
    #@18
    .line 25
    invoke-interface {p1}, Lax/mf/u;->get()Ljava/lang/Object;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object p1

    #@1c
    .line 29
    check-cast p1, Lax/h3/d;

    .line 30
    #@1e
    .line 31
    :goto_0
    move-object v10, p1

    #@1f
    .line 32
    goto :goto_1

    #@20
    .line 33
    :cond_0
    const/4 p1, 0x0

    #@21
    .line 34
    goto :goto_0

    #@22
    .line 35
    :goto_1
    invoke-direct/range {v0 .. v10}, Lax/c3/f1;-><init>(Lax/o2/j;Lax/o2/f$a;Lax/o2/y;Lax/j2/s;JLax/g3/k;Lax/c3/l0$a;ZLax/h3/d;)V

    .line 36
    .line 37
    #@25
    .line 38
    return-object v0
.end method

.method public f()Lax/j2/v;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/g1;->o:Lax/j2/v;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public h()V
    .locals 0

    #@0
    .line 1
    return-void
.end method

.method public p(Lax/c3/c0;)V
    .locals 0

    #@0
    .line 1
    check-cast p1, Lax/c3/f1;

    .line 2
    #@2
    .line 3
    invoke-virtual {p1}, Lax/c3/f1;->w()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method
