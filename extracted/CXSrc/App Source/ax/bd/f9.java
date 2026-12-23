# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 6 methods • 0 annotations • max 10 registers

.class public final Lax/bd/f9;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/f9;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final X:Ljava/lang/String;

.field public final Y:J

.field public final Z:Ljava/lang/Long;

.field public final n0:Ljava/lang/String;

.field public final o0:Ljava/lang/String;

.field public final p0:Ljava/lang/Double;

.field public final q:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/g9;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/f9;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;JLjava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V
    .locals 0

    #@0
    .line 72
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    #@3
    iput p1, p0, Lax/bd/f9;->q:I

    #@5
    iput-object p2, p0, Lax/bd/f9;->X:Ljava/lang/String;

    #@7
    iput-wide p3, p0, Lax/bd/f9;->Y:J

    #@9
    iput-object p5, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    #@b
    const/4 p2, 0x1

    #@c
    if-ne p1, p2, :cond_1

    #@e
    if-eqz p6, :cond_0

    #@10
    .line 73
    invoke-virtual {p6}, Ljava/lang/Float;->doubleValue()D

    #@13
    move-result-wide p1

    #@14
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    #@17
    move-result-object p9

    #@18
    goto :goto_0

    #@19
    :cond_0
    const/4 p9, 0x0

    #@1a
    :cond_1
    :goto_0
    iput-object p9, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    #@1c
    iput-object p7, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    #@1e
    iput-object p8, p0, Lax/bd/f9;->o0:Ljava/lang/String;

    #@20
    return-void
.end method

.method public constructor <init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p4}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 5
    .line 6
    #@6
    .line 7
    const/4 v0, 0x2

    #@7
    .line 8
    iput v0, p0, Lax/bd/f9;->q:I

    .line 9
    #@9
    .line 10
    iput-object p4, p0, Lax/bd/f9;->X:Ljava/lang/String;

    .line 11
    #@b
    .line 12
    iput-wide p1, p0, Lax/bd/f9;->Y:J

    .line 13
    #@d
    .line 14
    iput-object p5, p0, Lax/bd/f9;->o0:Ljava/lang/String;

    .line 15
    #@f
    .line 16
    const/4 p1, 0x0

    #@10
    .line 17
    if-nez p3, :cond_0

    .line 18
    #@12
    .line 19
    iput-object p1, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 20
    #@14
    .line 21
    iput-object p1, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 22
    #@16
    .line 23
    iput-object p1, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    .line 24
    #@18
    .line 25
    return-void

    #@19
    .line 26
    :cond_0
    instance-of p2, p3, Ljava/lang/Long;

    .line 27
    #@1b
    .line 28
    if-eqz p2, :cond_1

    .line 29
    #@1d
    .line 30
    check-cast p3, Ljava/lang/Long;

    .line 31
    #@1f
    .line 32
    iput-object p3, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 33
    #@21
    .line 34
    iput-object p1, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 35
    #@23
    .line 36
    iput-object p1, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    .line 37
    #@25
    .line 38
    return-void

    #@26
    .line 39
    :cond_1
    instance-of p2, p3, Ljava/lang/String;

    .line 40
    #@28
    .line 41
    if-eqz p2, :cond_2

    .line 42
    #@2a
    .line 43
    iput-object p1, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 44
    #@2c
    .line 45
    iput-object p1, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 46
    #@2e
    .line 47
    check-cast p3, Ljava/lang/String;

    .line 48
    #@30
    .line 49
    iput-object p3, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    .line 50
    #@32
    .line 51
    return-void

    #@33
    .line 52
    :cond_2
    instance-of p2, p3, Ljava/lang/Double;

    .line 53
    #@35
    .line 54
    if-eqz p2, :cond_3

    .line 55
    #@37
    .line 56
    iput-object p1, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 57
    #@39
    .line 58
    check-cast p3, Ljava/lang/Double;

    .line 59
    #@3b
    .line 60
    iput-object p3, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 61
    #@3d
    .line 62
    iput-object p1, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    .line 63
    #@3f
    .line 64
    return-void

    #@40
    .line 65
    :cond_3
    const-string p2, "User attribute given of un-supported type"

    .line 66
    #@42
    .line 67
    invoke-static {p2}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    throw p1
.end method

.method public constructor <init>(Lax/bd/h9;)V
    .locals 6

    #@0
    .line 71
    iget-object v4, p1, Lax/bd/h9;->c:Ljava/lang/String;

    #@2
    iget-wide v1, p1, Lax/bd/h9;->d:J

    #@4
    iget-object v3, p1, Lax/bd/h9;->e:Ljava/lang/Object;

    #@6
    iget-object v5, p1, Lax/bd/h9;->b:Ljava/lang/String;

    #@8
    move-object v0, p0

    #@9
    invoke-direct/range {v0 .. v5}, Lax/bd/f9;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    #@c
    return-void
.end method


# virtual methods
.method public final k()Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f9;->Z:Ljava/lang/Long;

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    return-object v0

    #@5
    .line 6
    :cond_0
    iget-object v0, p0, Lax/bd/f9;->p0:Ljava/lang/Double;

    .line 7
    #@7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    #@9
    .line 10
    return-object v0

    #@a
    .line 11
    :cond_1
    iget-object v0, p0, Lax/bd/f9;->n0:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    if-eqz v0, :cond_2

    .line 14
    #@e
    .line 15
    return-object v0

    #@f
    .line 16
    :cond_2
    const/4 v0, 0x0

    #@10
    .line 17
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1}, Lax/bd/g9;->a(Lax/bd/f9;Landroid/os/Parcel;)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method
