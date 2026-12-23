# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 10 methods • 0 annotations • max 16 registers

.class public final Lax/a6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/x5/q;


# static fields
.field public static final n0:Ljava/lang/String;


# instance fields
.field public final X:Landroid/app/job/JobScheduler;

.field public final Y:Lax/x5/y;

.field public final Z:Lax/a6/b;

.field public final q:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    const-string v0, "SystemJobScheduler"

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/w5/g;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    sput-object v0, Lax/a6/c;->n0:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lax/x5/y;)V
    .locals 2

    #@0
    .line 1
    const-string v0, "jobscheduler"

    .line 2
    #@2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    check-cast v0, Landroid/app/job/JobScheduler;

    .line 8
    #@8
    .line 9
    new-instance v1, Lax/a6/b;

    .line 10
    #@a
    .line 11
    invoke-direct {v1, p1}, Lax/a6/b;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    #@d
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/a6/c;->q:Landroid/content/Context;

    .line 18
    #@12
    .line 19
    iput-object p2, p0, Lax/a6/c;->Y:Lax/x5/y;

    .line 20
    #@14
    .line 21
    iput-object v0, p0, Lax/a6/c;->X:Landroid/app/job/JobScheduler;

    .line 22
    #@16
    .line 23
    iput-object v1, p0, Lax/a6/c;->Z:Lax/a6/b;

    .line 24
    #@18
    .line 25
    return-void
.end method

.method public static a(Landroid/app/job/JobScheduler;I)V
    .locals 4

    #@0
    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->cancel(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    #@3
    .line 4
    return-void

    #@4
    .line 5
    :catchall_0
    move-exception p0

    #@5
    .line 6
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v0

    #@9
    .line 10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object p1

    #@11
    .line 18
    const/4 v2, 0x1

    #@12
    .line 19
    new-array v2, v2, [Ljava/lang/Object;

    .line 20
    #@14
    .line 21
    const/4 v3, 0x0

    #@15
    .line 22
    aput-object p1, v2, v3

    .line 23
    #@17
    .line 24
    const-string p1, "Exception while trying to cancel job (%d)"

    .line 25
    #@19
    .line 26
    invoke-static {v1, p1, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object p1

    #@1d
    .line 30
    sget-object v1, Lax/a6/c;->n0:Ljava/lang/String;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v0, v1, p1, p0}, Lax/w5/g;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    #@22
    .line 35
    return-void
.end method

.method public static e(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 4

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/a6/c;->f(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p0

    #@4
    .line 5
    if-nez p0, :cond_0

    .line 6
    #@6
    .line 7
    const/4 p0, 0x0

    #@7
    .line 8
    return-object p0

    #@8
    .line 9
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    #@a
    .line 11
    const/4 v0, 0x2

    #@b
    .line 12
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    const/4 v1, 0x0

    #@13
    .line 20
    :cond_1
    :goto_0
    if-ge v1, v0, :cond_2

    .line 21
    #@15
    .line 22
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v2

    #@19
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    #@1b
    .line 28
    check-cast v2, Landroid/app/job/JobInfo;

    .line 29
    #@1d
    .line 30
    invoke-static {v2}, Lax/a6/c;->g(Landroid/app/job/JobInfo;)Lax/f6/p;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v3

    #@21
    .line 34
    if-eqz v3, :cond_1

    .line 35
    #@23
    .line 36
    iget-object v3, v3, Lax/f6/p;->a:Ljava/lang/String;

    .line 37
    #@25
    .line 38
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    #@28
    .line 41
    move-result v3

    #@29
    .line 42
    if-eqz v3, :cond_1

    .line 43
    #@2b
    .line 44
    invoke-virtual {v2}, Landroid/app/job/JobInfo;->getId()I

    .line 45
    .line 46
    #@2e
    .line 47
    move-result v2

    #@2f
    .line 48
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v2

    #@33
    .line 52
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    #@36
    .line 55
    goto :goto_0

    #@37
    .line 56
    :cond_2
    return-object p1
.end method

.method public static f(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;
    .locals 4

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    .line 3
    .line 4
    #@4
    .line 5
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@5
    .line 6
    goto :goto_0

    #@6
    .line 7
    :catchall_0
    move-exception p1

    #@7
    .line 8
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    sget-object v2, Lax/a6/c;->n0:Ljava/lang/String;

    .line 13
    #@d
    .line 14
    const-string v3, "getAllPendingJobs() is not reliable on this device."

    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v2, v3, p1}, Lax/w5/g;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    #@12
    .line 19
    move-object p1, v0

    #@13
    .line 20
    :goto_0
    if-nez p1, :cond_0

    .line 21
    #@15
    .line 22
    return-object v0

    #@16
    .line 23
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    #@18
    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v1

    #@1c
    .line 29
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 30
    .line 31
    #@1f
    .line 32
    new-instance v1, Landroid/content/ComponentName;

    .line 33
    #@21
    .line 34
    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 35
    #@23
    .line 36
    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 37
    .line 38
    #@26
    .line 39
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object p0

    #@2a
    .line 43
    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result p1

    #@2e
    .line 47
    if-eqz p1, :cond_2

    .line 48
    #@30
    .line 49
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object p1

    #@34
    .line 53
    check-cast p1, Landroid/app/job/JobInfo;

    .line 54
    #@36
    .line 55
    invoke-virtual {p1}, Landroid/app/job/JobInfo;->getService()Landroid/content/ComponentName;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v2

    #@3a
    .line 59
    invoke-virtual {v1, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v2

    #@3e
    .line 63
    if-eqz v2, :cond_1

    .line 64
    #@40
    .line 65
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    #@43
    .line 68
    goto :goto_1

    #@44
    .line 69
    :cond_2
    return-object v0
.end method

.method public static g(Landroid/app/job/JobInfo;)Lax/f6/p;
    .locals 3

    #@0
    .line 1
    const-string v0, "EXTRA_WORK_SPEC_ID"

    .line 2
    #@2
    .line 3
    invoke-virtual {p0}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p0

    #@6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    #@8
    .line 9
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 10
    .line 11
    #@b
    .line 12
    move-result v1

    #@c
    .line 13
    if-eqz v1, :cond_0

    .line 14
    #@e
    .line 15
    const-string v1, "EXTRA_WORK_SPEC_GENERATION"

    .line 16
    #@10
    .line 17
    const/4 v2, 0x0

    #@11
    .line 18
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    #@14
    .line 21
    move-result v1

    #@15
    .line 22
    new-instance v2, Lax/f6/p;

    .line 23
    #@17
    .line 24
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object p0

    #@1b
    .line 28
    invoke-direct {v2, p0, v1}, Lax/f6/p;-><init>(Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    #@1e
    .line 31
    return-object v2

    #@1f
    .line 32
    :catch_0
    :cond_0
    const/4 p0, 0x0

    #@20
    .line 33
    return-object p0
.end method


# virtual methods
.method public final b()Z
    .locals 1

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    return v0
.end method

.method public final varargs c([Lax/f6/z;)V
    .locals 14

    #@0
    .line 1
    iget-object v0, p0, Lax/a6/c;->Y:Lax/x5/y;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/x5/y;->c:Landroidx/work/impl/WorkDatabase;

    .line 4
    #@4
    .line 5
    new-instance v2, Lax/g6/h;

    .line 6
    #@6
    .line 7
    invoke-direct {v2, v1}, Lax/g6/h;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v3, v2, Lax/g6/h;->a:Ljava/lang/Object;

    .line 11
    #@b
    .line 12
    check-cast v3, Landroidx/work/impl/WorkDatabase;

    .line 13
    #@d
    .line 14
    array-length v4, p1

    #@e
    .line 15
    const/4 v5, 0x0

    #@f
    .line 16
    const/4 v6, 0x0

    #@10
    .line 17
    :goto_0
    if-ge v6, v4, :cond_7

    .line 18
    #@12
    .line 19
    aget-object v7, p1, v6

    .line 20
    #@14
    .line 21
    invoke-virtual {v1}, Lax/e5/i;->c()V

    .line 22
    .line 23
    #@17
    .line 24
    :try_start_0
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->t()Lax/f6/a0;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v8

    #@1b
    .line 28
    iget-object v9, v7, Lax/f6/z;->a:Ljava/lang/String;

    .line 29
    #@1d
    .line 30
    invoke-interface {v8, v9}, Lax/f6/a0;->p(Ljava/lang/String;)Lax/f6/z;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    #@21
    .line 34
    const-string v10, "Skipping scheduling "

    .line 35
    #@23
    .line 36
    sget-object v11, Lax/a6/c;->n0:Ljava/lang/String;

    .line 37
    #@25
    .line 38
    if-nez v8, :cond_0

    .line 39
    #@27
    .line 40
    :try_start_1
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 41
    .line 42
    #@2a
    .line 43
    move-result-object v7

    #@2b
    .line 44
    new-instance v8, Ljava/lang/StringBuilder;

    .line 45
    #@2d
    .line 46
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    #@30
    .line 49
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    #@33
    .line 52
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    #@36
    .line 55
    const-string v9, " because it\'s no longer in the DB"

    .line 56
    #@38
    .line 57
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    #@3b
    .line 60
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    #@3e
    .line 63
    move-result-object v8

    #@3f
    .line 64
    invoke-virtual {v7, v11, v8}, Lax/w5/g;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    invoke-virtual {v1}, Lax/e5/i;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    #@45
    .line 70
    :goto_1
    invoke-virtual {v1}, Lax/e5/i;->j()V

    .line 71
    .line 72
    #@48
    .line 73
    goto/16 :goto_4

    .line 74
    #@4a
    .line 75
    :catchall_0
    move-exception p1

    #@4b
    .line 76
    goto/16 :goto_5

    .line 77
    #@4d
    .line 78
    :cond_0
    :try_start_2
    iget-object v8, v8, Lax/f6/z;->b:Lax/w5/l;

    .line 79
    #@4f
    .line 80
    sget-object v12, Lax/w5/l;->q:Lax/w5/l;

    .line 81
    #@51
    .line 82
    if-eq v8, v12, :cond_1

    .line 83
    #@53
    .line 84
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 85
    .line 86
    #@56
    .line 87
    move-result-object v7

    #@57
    .line 88
    new-instance v8, Ljava/lang/StringBuilder;

    .line 89
    #@59
    .line 90
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    #@5c
    .line 93
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    #@5f
    .line 96
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    #@62
    .line 99
    const-string v9, " because it is no longer enqueued"

    .line 100
    #@64
    .line 101
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    #@67
    .line 104
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    #@6a
    .line 107
    move-result-object v8

    #@6b
    .line 108
    invoke-virtual {v7, v11, v8}, Lax/w5/g;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    #@6e
    .line 111
    invoke-virtual {v1}, Lax/e5/i;->m()V

    .line 112
    .line 113
    #@71
    .line 114
    goto :goto_1

    #@72
    .line 115
    :cond_1
    invoke-static {v7}, Lax/tf/b;->c(Lax/f6/z;)Lax/f6/p;

    .line 116
    .line 117
    #@75
    .line 118
    move-result-object v8

    #@76
    .line 119
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->q()Lax/f6/k;

    .line 120
    .line 121
    #@79
    .line 122
    move-result-object v10

    #@7a
    .line 123
    invoke-interface {v10, v8}, Lax/f6/k;->b(Lax/f6/p;)Lax/f6/j;

    .line 124
    .line 125
    #@7d
    .line 126
    move-result-object v10

    #@7e
    .line 127
    if-eqz v10, :cond_2

    .line 128
    #@80
    .line 129
    iget v11, v10, Lax/f6/j;->c:I

    .line 130
    #@82
    .line 131
    goto :goto_2

    #@83
    .line 132
    :cond_2
    iget-object v11, v0, Lax/x5/y;->b:Landroidx/work/a;

    .line 133
    #@85
    .line 134
    iget-short v12, v11, Landroidx/work/a;->i:S

    .line 135
    #@87
    .line 136
    iget v11, v11, Landroidx/work/a;->j:I

    .line 137
    #@89
    .line 138
    new-instance v13, Lax/g6/g;

    .line 139
    #@8b
    .line 140
    invoke-direct {v13, v2, v12, v11}, Lax/g6/g;-><init>(Lax/g6/h;II)V

    .line 141
    .line 142
    #@8e
    .line 143
    invoke-virtual {v3, v13}, Lax/e5/i;->l(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 144
    .line 145
    #@91
    .line 146
    move-result-object v11

    #@92
    .line 147
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    #@95
    .line 150
    check-cast v11, Ljava/lang/Number;

    .line 151
    #@97
    .line 152
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 153
    .line 154
    #@9a
    .line 155
    move-result v11

    #@9b
    .line 156
    :goto_2
    if-nez v10, :cond_3

    .line 157
    #@9d
    .line 158
    new-instance v10, Lax/f6/j;

    .line 159
    #@9f
    .line 160
    iget-object v12, v8, Lax/f6/p;->a:Ljava/lang/String;

    .line 161
    #@a1
    .line 162
    iget v8, v8, Lax/f6/p;->b:I

    .line 163
    #@a3
    .line 164
    invoke-direct {v10, v12, v8, v11}, Lax/f6/j;-><init>(Ljava/lang/String;II)V

    .line 165
    .line 166
    #@a6
    .line 167
    iget-object v8, v0, Lax/x5/y;->c:Landroidx/work/impl/WorkDatabase;

    .line 168
    #@a8
    .line 169
    invoke-virtual {v8}, Landroidx/work/impl/WorkDatabase;->q()Lax/f6/k;

    .line 170
    .line 171
    #@ab
    .line 172
    move-result-object v8

    #@ac
    .line 173
    invoke-interface {v8, v10}, Lax/f6/k;->d(Lax/f6/j;)V

    .line 174
    .line 175
    #@af
    .line 176
    :cond_3
    invoke-virtual {p0, v7, v11}, Lax/a6/c;->h(Lax/f6/z;I)V

    .line 177
    .line 178
    #@b2
    .line 179
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 180
    #@b4
    .line 181
    const/16 v10, 0x17

    .line 182
    #@b6
    .line 183
    if-ne v8, v10, :cond_6

    .line 184
    #@b8
    .line 185
    iget-object v8, p0, Lax/a6/c;->q:Landroid/content/Context;

    .line 186
    #@ba
    .line 187
    iget-object v10, p0, Lax/a6/c;->X:Landroid/app/job/JobScheduler;

    .line 188
    #@bc
    .line 189
    invoke-static {v8, v10, v9}, Lax/a6/c;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 190
    .line 191
    #@bf
    .line 192
    move-result-object v8

    #@c0
    .line 193
    if-eqz v8, :cond_6

    .line 194
    #@c2
    .line 195
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    #@c5
    .line 198
    move-result-object v9

    #@c6
    .line 199
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 200
    .line 201
    #@c9
    .line 202
    move-result v9

    #@ca
    .line 203
    if-ltz v9, :cond_4

    .line 204
    #@cc
    .line 205
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 206
    .line 207
    #@cf
    .line 208
    :cond_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 209
    .line 210
    #@d2
    .line 211
    move-result v9

    #@d3
    .line 212
    if-nez v9, :cond_5

    .line 213
    #@d5
    .line 214
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    #@d8
    .line 217
    move-result-object v8

    #@d9
    .line 218
    check-cast v8, Ljava/lang/Integer;

    .line 219
    #@db
    .line 220
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 221
    .line 222
    #@de
    .line 223
    move-result v8

    #@df
    .line 224
    goto :goto_3

    #@e0
    .line 225
    :cond_5
    iget-object v8, v0, Lax/x5/y;->b:Landroidx/work/a;

    .line 226
    #@e2
    .line 227
    iget-short v9, v8, Landroidx/work/a;->i:S

    .line 228
    #@e4
    .line 229
    iget v8, v8, Landroidx/work/a;->j:I

    .line 230
    #@e6
    .line 231
    new-instance v10, Lax/g6/g;

    .line 232
    #@e8
    .line 233
    invoke-direct {v10, v2, v9, v8}, Lax/g6/g;-><init>(Lax/g6/h;II)V

    .line 234
    .line 235
    #@eb
    .line 236
    invoke-virtual {v3, v10}, Lax/e5/i;->l(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 237
    .line 238
    #@ee
    .line 239
    move-result-object v8

    #@ef
    .line 240
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    #@f2
    .line 243
    check-cast v8, Ljava/lang/Number;

    .line 244
    #@f4
    .line 245
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 246
    .line 247
    #@f7
    .line 248
    move-result v8

    #@f8
    .line 249
    :goto_3
    invoke-virtual {p0, v7, v8}, Lax/a6/c;->h(Lax/f6/z;I)V

    .line 250
    .line 251
    #@fb
    .line 252
    :cond_6
    invoke-virtual {v1}, Lax/e5/i;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 253
    .line 254
    #@fe
    .line 255
    goto/16 :goto_1

    .line 256
    #@100
    .line 257
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 258
    #@102
    .line 259
    goto/16 :goto_0

    .line 260
    #@104
    .line 261
    :goto_5
    invoke-virtual {v1}, Lax/e5/i;->j()V

    .line 262
    .line 263
    #@107
    .line 264
    throw p1

    #@108
    .line 265
    :cond_7
    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/a6/c;->q:Landroid/content/Context;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a6/c;->X:Landroid/app/job/JobScheduler;

    .line 4
    #@4
    .line 5
    invoke-static {v0, v1, p1}, Lax/a6/c;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result v2

    #@e
    .line 15
    if-nez v2, :cond_1

    .line 16
    #@10
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    const/4 v3, 0x0

    #@15
    .line 22
    :goto_0
    if-ge v3, v2, :cond_0

    .line 23
    #@17
    .line 24
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v4

    #@1b
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    #@1d
    .line 30
    check-cast v4, Ljava/lang/Integer;

    .line 31
    #@1f
    .line 32
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v4

    #@23
    .line 36
    invoke-static {v1, v4}, Lax/a6/c;->a(Landroid/app/job/JobScheduler;I)V

    .line 37
    .line 38
    #@26
    .line 39
    goto :goto_0

    #@27
    .line 40
    :cond_0
    iget-object v0, p0, Lax/a6/c;->Y:Lax/x5/y;

    .line 41
    #@29
    .line 42
    iget-object v0, v0, Lax/x5/y;->c:Landroidx/work/impl/WorkDatabase;

    .line 43
    #@2b
    .line 44
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lax/f6/k;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v0

    #@2f
    .line 48
    invoke-interface {v0, p1}, Lax/f6/k;->e(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    :cond_1
    return-void
.end method

.method public final h(Lax/f6/z;I)V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/a6/c;->X:Landroid/app/job/JobScheduler;

    .line 2
    #@2
    .line 3
    const-string v1, "Scheduling a non-expedited job (work ID "

    .line 4
    #@4
    .line 5
    const-string v2, "Unable to schedule work ID "

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/a6/c;->Z:Lax/a6/b;

    .line 8
    #@8
    .line 9
    invoke-virtual {v3, p1, p2}, Lax/a6/b;->a(Lax/f6/z;I)Landroid/app/job/JobInfo;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v3

    #@c
    .line 13
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v4

    #@10
    .line 17
    new-instance v5, Ljava/lang/StringBuilder;

    .line 18
    #@12
    .line 19
    const-string v6, "Scheduling work ID "

    .line 20
    #@14
    .line 21
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-object v6, p1, Lax/f6/z;->a:Ljava/lang/String;

    .line 25
    #@19
    .line 26
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    #@1c
    .line 29
    const-string v7, "Job ID "

    .line 30
    #@1e
    .line 31
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    #@21
    .line 34
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    #@24
    .line 37
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v5

    #@28
    .line 41
    sget-object v7, Lax/a6/c;->n0:Ljava/lang/String;

    .line 42
    #@2a
    .line 43
    invoke-virtual {v4, v7, v5}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    #@2d
    .line 46
    const/4 v4, 0x0

    #@2e
    .line 47
    :try_start_0
    invoke-virtual {v0, v3}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 48
    .line 49
    #@31
    .line 50
    move-result v3

    #@32
    .line 51
    if-nez v3, :cond_2

    .line 52
    #@34
    .line 53
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 54
    .line 55
    #@37
    .line 56
    move-result-object v3

    #@38
    .line 57
    new-instance v5, Ljava/lang/StringBuilder;

    .line 58
    #@3a
    .line 59
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    #@3d
    .line 62
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    #@40
    .line 65
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    #@43
    .line 68
    move-result-object v2

    #@44
    .line 69
    invoke-virtual {v3, v7, v2}, Lax/w5/g;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    #@47
    .line 72
    iget-boolean v2, p1, Lax/f6/z;->q:Z

    .line 73
    #@49
    .line 74
    if-eqz v2, :cond_2

    .line 75
    #@4b
    .line 76
    iget-object v2, p1, Lax/f6/z;->r:Lax/w5/k;

    .line 77
    #@4d
    .line 78
    sget-object v3, Lax/w5/k;->q:Lax/w5/k;

    .line 79
    #@4f
    .line 80
    if-ne v2, v3, :cond_2

    .line 81
    #@51
    .line 82
    iput-boolean v4, p1, Lax/f6/z;->q:Z

    .line 83
    #@53
    .line 84
    new-instance v2, Ljava/lang/StringBuilder;

    .line 85
    #@55
    .line 86
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    #@58
    .line 89
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    #@5b
    .line 92
    const-string v1, ")"

    .line 93
    #@5d
    .line 94
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    #@60
    .line 97
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    #@63
    .line 100
    move-result-object v1

    #@64
    .line 101
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 102
    .line 103
    #@67
    .line 104
    move-result-object v2

    #@68
    .line 105
    invoke-virtual {v2, v7, v1}, Lax/w5/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    #@6b
    .line 108
    invoke-virtual {p0, p1, p2}, Lax/a6/c;->h(Lax/f6/z;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 109
    .line 110
    #@6e
    .line 111
    return-void

    #@6f
    .line 112
    :catchall_0
    move-exception p2

    #@70
    .line 113
    goto :goto_0

    #@71
    .line 114
    :catch_0
    move-exception p1

    #@72
    .line 115
    goto :goto_1

    #@73
    .line 116
    :goto_0
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 117
    .line 118
    #@76
    .line 119
    move-result-object v0

    #@77
    .line 120
    new-instance v1, Ljava/lang/StringBuilder;

    .line 121
    #@79
    .line 122
    const-string v2, "Unable to schedule "

    .line 123
    #@7b
    .line 124
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    #@7e
    .line 127
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    #@81
    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    #@84
    .line 133
    move-result-object p1

    #@85
    .line 134
    invoke-virtual {v0, v7, p1, p2}, Lax/w5/g;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 135
    .line 136
    #@88
    .line 137
    goto :goto_3

    #@89
    .line 138
    :goto_1
    iget-object p2, p0, Lax/a6/c;->q:Landroid/content/Context;

    .line 139
    #@8b
    .line 140
    invoke-static {p2, v0}, Lax/a6/c;->f(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 141
    .line 142
    #@8e
    .line 143
    move-result-object p2

    #@8f
    .line 144
    if-eqz p2, :cond_0

    .line 145
    #@91
    .line 146
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 147
    .line 148
    #@94
    .line 149
    move-result p2

    #@95
    .line 150
    goto :goto_2

    #@96
    .line 151
    :cond_0
    const/4 p2, 0x0

    #@97
    .line 152
    :goto_2
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 153
    .line 154
    #@9a
    .line 155
    move-result-object v0

    #@9b
    .line 156
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    #@9e
    .line 159
    move-result-object p2

    #@9f
    .line 160
    iget-object v1, p0, Lax/a6/c;->Y:Lax/x5/y;

    .line 161
    #@a1
    .line 162
    iget-object v2, v1, Lax/x5/y;->c:Landroidx/work/impl/WorkDatabase;

    .line 163
    #@a3
    .line 164
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->t()Lax/f6/a0;

    .line 165
    .line 166
    #@a6
    .line 167
    move-result-object v2

    #@a7
    .line 168
    invoke-interface {v2}, Lax/f6/a0;->i()Ljava/util/ArrayList;

    .line 169
    .line 170
    #@aa
    .line 171
    move-result-object v2

    #@ab
    .line 172
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 173
    .line 174
    #@ae
    .line 175
    move-result v2

    #@af
    .line 176
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    #@b2
    .line 179
    move-result-object v2

    #@b3
    .line 180
    iget-object v3, v1, Lax/x5/y;->b:Landroidx/work/a;

    .line 181
    #@b5
    .line 182
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 183
    #@b7
    .line 184
    iget-byte v3, v3, Landroidx/work/a;->k:B

    .line 185
    #@b9
    .line 186
    const/16 v6, 0x17

    .line 187
    #@bb
    .line 188
    if-ne v5, v6, :cond_1

    .line 189
    #@bd
    .line 190
    div-int/lit8 v3, v3, 0x2

    .line 191
    #@bf
    .line 192
    :cond_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    #@c2
    .line 195
    move-result-object v3

    #@c3
    .line 196
    const/4 v5, 0x3

    #@c4
    .line 197
    new-array v5, v5, [Ljava/lang/Object;

    .line 198
    #@c6
    .line 199
    aput-object p2, v5, v4

    .line 200
    #@c8
    .line 201
    const/4 p2, 0x1

    #@c9
    .line 202
    aput-object v2, v5, p2

    .line 203
    #@cb
    .line 204
    const/4 p2, 0x2

    #@cc
    .line 205
    aput-object v3, v5, p2

    .line 206
    #@ce
    .line 207
    const-string p2, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d."

    .line 208
    #@d0
    .line 209
    invoke-static {v0, p2, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    .line 211
    #@d3
    .line 212
    move-result-object p2

    #@d4
    .line 213
    invoke-static {}, Lax/w5/g;->e()Lax/w5/g;

    .line 214
    .line 215
    #@d7
    .line 216
    move-result-object v0

    #@d8
    .line 217
    invoke-virtual {v0, v7, p2}, Lax/w5/g;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    .line 219
    #@db
    .line 220
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 221
    #@dd
    .line 222
    invoke-direct {v0, p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 223
    .line 224
    #@e0
    .line 225
    iget-object p1, v1, Lax/x5/y;->b:Landroidx/work/a;

    .line 226
    #@e2
    .line 227
    iget-object p1, p1, Landroidx/work/a;->g:Lax/x0/b;

    .line 228
    #@e4
    .line 229
    if-eqz p1, :cond_3

    .line 230
    #@e6
    .line 231
    invoke-interface {p1, v0}, Lax/x0/b;->accept(Ljava/lang/Object;)V

    .line 232
    .line 233
    #@e9
    .line 234
    :cond_2
    :goto_3
    return-void

    #@ea
    .line 235
    :cond_3
    throw v0
.end method
