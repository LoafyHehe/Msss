# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 6 methods • 0 annotations • max 5 registers

.class public final Lax/bd/f8;
.super Lax/bd/n8;
.source "SourceFile"


# instance fields
.field public final Z:Landroid/app/AlarmManager;

.field public n0:Lax/bd/e8;

.field public o0:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0, p1}, Lax/bd/n8;-><init>(Lax/bd/b9;)V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast p1, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object p1, p1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 9
    #@9
    .line 10
    const-string v0, "alarm"

    .line 11
    #@b
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p1

    #@f
    .line 16
    check-cast p1, Landroid/app/AlarmManager;

    .line 17
    #@11
    .line 18
    iput-object p1, p0, Lax/bd/f8;->Z:Landroid/app/AlarmManager;

    .line 19
    #@13
    .line 20
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f8;->Z:Landroid/app/AlarmManager;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    invoke-virtual {p0}, Lax/bd/f8;->p()Landroid/app/PendingIntent;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v1

    #@8
    .line 9
    invoke-virtual {v0, v1}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    .line 10
    .line 11
    #@b
    .line 12
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    #@d
    .line 14
    const/16 v1, 0x18

    .line 15
    #@f
    .line 16
    if-lt v0, v1, :cond_1

    .line 17
    #@11
    .line 18
    invoke-virtual {p0}, Lax/bd/f8;->n()V

    .line 19
    .line 20
    #@14
    .line 21
    :cond_1
    return-void
.end method

.method public final m()V
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/n8;->j()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/bd/d3;

    .line 7
    #@7
    .line 8
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 9
    #@9
    .line 10
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 14
    #@e
    .line 15
    const-string v1, "Unscheduling upload"

    .line 16
    #@10
    .line 17
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 18
    .line 19
    #@13
    .line 20
    iget-object v0, p0, Lax/bd/f8;->Z:Landroid/app/AlarmManager;

    .line 21
    #@15
    .line 22
    if-eqz v0, :cond_0

    .line 23
    #@17
    .line 24
    invoke-virtual {p0}, Lax/bd/f8;->p()Landroid/app/PendingIntent;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v1

    #@1b
    .line 28
    invoke-virtual {v0, v1}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    .line 29
    .line 30
    #@1e
    .line 31
    :cond_0
    iget-object v0, p0, Lax/bd/f8;->n0:Lax/bd/e8;

    .line 32
    #@20
    .line 33
    if-nez v0, :cond_1

    .line 34
    #@22
    .line 35
    new-instance v0, Lax/bd/e8;

    .line 36
    #@24
    .line 37
    iget-object v1, p0, Lax/bd/g8;->X:Lax/bd/b9;

    .line 38
    #@26
    .line 39
    iget-object v1, v1, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 40
    #@28
    .line 41
    invoke-direct {v0, p0, v1}, Lax/bd/e8;-><init>(Lax/bd/f8;Lax/bd/h4;)V

    .line 42
    .line 43
    #@2b
    .line 44
    iput-object v0, p0, Lax/bd/f8;->n0:Lax/bd/e8;

    .line 45
    #@2d
    .line 46
    :cond_1
    invoke-virtual {v0}, Lax/bd/y;->c()V

    .line 47
    .line 48
    #@30
    .line 49
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 50
    #@32
    .line 51
    const/16 v1, 0x18

    .line 52
    #@34
    .line 53
    if-lt v0, v1, :cond_2

    .line 54
    #@36
    .line 55
    invoke-virtual {p0}, Lax/bd/f8;->n()V

    .line 56
    .line 57
    #@39
    .line 58
    :cond_2
    return-void
.end method

.method public final n()V
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 6
    #@6
    .line 7
    const-string v1, "jobscheduler"

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    check-cast v0, Landroid/app/job/JobScheduler;

    .line 14
    #@e
    .line 15
    if-eqz v0, :cond_0

    .line 16
    #@10
    .line 17
    invoke-virtual {p0}, Lax/bd/f8;->o()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/job/JobScheduler;->cancel(I)V

    .line 22
    .line 23
    #@17
    .line 24
    :cond_0
    return-void
.end method

.method public final o()I
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f8;->o0:Ljava/lang/Integer;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    check-cast v0, Lax/bd/d3;

    .line 8
    #@8
    .line 9
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v0

    #@e
    .line 15
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v0

    #@12
    .line 19
    const-string v1, "measurement"

    .line 20
    #@14
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v0

    #@18
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v0

    #@1c
    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v0

    #@20
    .line 33
    iput-object v0, p0, Lax/bd/f8;->o0:Ljava/lang/Integer;

    .line 34
    #@22
    .line 35
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    #@25
    .line 38
    move-result v0

    #@26
    .line 39
    return v0
.end method

.method public final p()Landroid/app/PendingIntent;
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 6
    #@6
    .line 7
    new-instance v1, Landroid/content/Intent;

    .line 8
    #@8
    .line 9
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 10
    .line 11
    #@b
    .line 12
    const-string v2, "com.google.android.gms.measurement.AppMeasurementReceiver"

    .line 13
    #@d
    .line 14
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    const-string v2, "com.google.android.gms.measurement.UPLOAD"

    .line 19
    #@13
    .line 20
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v1

    #@17
    .line 24
    sget v2, Lax/xc/z0;->a:I

    .line 25
    #@19
    .line 26
    const/4 v3, 0x0

    #@1a
    .line 27
    invoke-static {v0, v3, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v0

    #@1e
    .line 31
    return-object v0
.end method
