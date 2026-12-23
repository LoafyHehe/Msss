# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 12 fields • 4 methods • 0 annotations • max 15 registers

.class public final Lax/bd/h;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/h;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public X:Ljava/lang/String;

.field public Y:Lax/bd/f9;

.field public Z:J

.field public n0:Z

.field public o0:Ljava/lang/String;

.field public final p0:Lax/bd/h0;

.field public q:Ljava/lang/String;

.field public q0:J

.field public r0:Lax/bd/h0;

.field public final s0:J

.field public final t0:Lax/bd/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/i;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/h;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(Lax/bd/h;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p1, Lax/bd/h;->q:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/bd/h;->q:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    iget-object v0, p1, Lax/bd/h;->X:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    iput-object v0, p0, Lax/bd/h;->X:Ljava/lang/String;

    .line 14
    #@e
    .line 15
    iget-object v0, p1, Lax/bd/h;->Y:Lax/bd/f9;

    .line 16
    #@10
    .line 17
    iput-object v0, p0, Lax/bd/h;->Y:Lax/bd/f9;

    .line 18
    #@12
    .line 19
    iget-wide v0, p1, Lax/bd/h;->Z:J

    .line 20
    #@14
    .line 21
    iput-wide v0, p0, Lax/bd/h;->Z:J

    .line 22
    #@16
    .line 23
    iget-boolean v0, p1, Lax/bd/h;->n0:Z

    .line 24
    #@18
    .line 25
    iput-boolean v0, p0, Lax/bd/h;->n0:Z

    .line 26
    #@1a
    .line 27
    iget-object v0, p1, Lax/bd/h;->o0:Ljava/lang/String;

    .line 28
    #@1c
    .line 29
    iput-object v0, p0, Lax/bd/h;->o0:Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    iget-object v0, p1, Lax/bd/h;->p0:Lax/bd/h0;

    .line 32
    #@20
    .line 33
    iput-object v0, p0, Lax/bd/h;->p0:Lax/bd/h0;

    .line 34
    #@22
    .line 35
    iget-wide v0, p1, Lax/bd/h;->q0:J

    .line 36
    #@24
    .line 37
    iput-wide v0, p0, Lax/bd/h;->q0:J

    .line 38
    #@26
    .line 39
    iget-object v0, p1, Lax/bd/h;->r0:Lax/bd/h0;

    .line 40
    #@28
    .line 41
    iput-object v0, p0, Lax/bd/h;->r0:Lax/bd/h0;

    .line 42
    #@2a
    .line 43
    iget-wide v0, p1, Lax/bd/h;->s0:J

    .line 44
    #@2c
    .line 45
    iput-wide v0, p0, Lax/bd/h;->s0:J

    .line 46
    #@2e
    .line 47
    iget-object p1, p1, Lax/bd/h;->t0:Lax/bd/h0;

    .line 48
    #@30
    .line 49
    iput-object p1, p0, Lax/bd/h;->t0:Lax/bd/h0;

    .line 50
    #@32
    .line 51
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lax/bd/f9;JZLjava/lang/String;Lax/bd/h0;JLax/bd/h0;JLax/bd/h0;)V
    .locals 0

    #@0
    .line 52
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/h;->q:Ljava/lang/String;

    #@5
    iput-object p2, p0, Lax/bd/h;->X:Ljava/lang/String;

    #@7
    iput-object p3, p0, Lax/bd/h;->Y:Lax/bd/f9;

    #@9
    iput-wide p4, p0, Lax/bd/h;->Z:J

    #@b
    iput-boolean p6, p0, Lax/bd/h;->n0:Z

    #@d
    iput-object p7, p0, Lax/bd/h;->o0:Ljava/lang/String;

    #@f
    iput-object p8, p0, Lax/bd/h;->p0:Lax/bd/h0;

    #@11
    iput-wide p9, p0, Lax/bd/h;->q0:J

    #@13
    iput-object p11, p0, Lax/bd/h;->r0:Lax/bd/h0;

    #@15
    iput-wide p12, p0, Lax/bd/h;->s0:J

    #@17
    iput-object p14, p0, Lax/bd/h;->t0:Lax/bd/h0;

    #@19
    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 6

    #@0
    .line 1
    const/16 v0, 0x4f45

    .line 2
    #@2
    .line 3
    invoke-static {p1, v0}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    const/4 v1, 0x2

    #@7
    .line 8
    iget-object v2, p0, Lax/bd/h;->q:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    invoke-static {p1, v1, v2}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    const/4 v1, 0x3

    #@d
    .line 14
    iget-object v2, p0, Lax/bd/h;->X:Ljava/lang/String;

    .line 15
    #@f
    .line 16
    invoke-static {p1, v1, v2}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    iget-object v1, p0, Lax/bd/h;->Y:Lax/bd/f9;

    .line 20
    #@14
    .line 21
    const/4 v2, 0x4

    #@15
    .line 22
    invoke-static {p1, v2, v1, p2}, Lax/bd/m0;->l(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 23
    .line 24
    #@18
    .line 25
    iget-wide v3, p0, Lax/bd/h;->Z:J

    .line 26
    #@1a
    .line 27
    const/4 v1, 0x5

    #@1b
    .line 28
    const/16 v5, 0x8

    .line 29
    #@1d
    .line 30
    invoke-static {p1, v1, v5}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 31
    .line 32
    #@20
    .line 33
    invoke-virtual {p1, v3, v4}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    #@23
    .line 36
    iget-boolean v1, p0, Lax/bd/h;->n0:Z

    .line 37
    #@25
    .line 38
    const/4 v3, 0x6

    #@26
    .line 39
    invoke-static {p1, v3, v2}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 40
    .line 41
    #@29
    .line 42
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 43
    .line 44
    #@2c
    .line 45
    const/4 v1, 0x7

    #@2d
    .line 46
    iget-object v2, p0, Lax/bd/h;->o0:Ljava/lang/String;

    .line 47
    #@2f
    .line 48
    invoke-static {p1, v1, v2}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    iget-object v1, p0, Lax/bd/h;->p0:Lax/bd/h0;

    .line 52
    #@34
    .line 53
    invoke-static {p1, v5, v1, p2}, Lax/bd/m0;->l(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 54
    .line 55
    #@37
    .line 56
    iget-wide v1, p0, Lax/bd/h;->q0:J

    .line 57
    #@39
    .line 58
    const/16 v3, 0x9

    .line 59
    #@3b
    .line 60
    invoke-static {p1, v3, v5}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 61
    .line 62
    #@3e
    .line 63
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 64
    .line 65
    #@41
    .line 66
    const/16 v1, 0xa

    .line 67
    #@43
    .line 68
    iget-object v2, p0, Lax/bd/h;->r0:Lax/bd/h0;

    .line 69
    #@45
    .line 70
    invoke-static {p1, v1, v2, p2}, Lax/bd/m0;->l(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 71
    .line 72
    #@48
    .line 73
    const/16 v1, 0xb

    .line 74
    #@4a
    .line 75
    invoke-static {p1, v1, v5}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 76
    .line 77
    #@4d
    .line 78
    iget-wide v1, p0, Lax/bd/h;->s0:J

    .line 79
    #@4f
    .line 80
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 81
    .line 82
    #@52
    .line 83
    const/16 v1, 0xc

    .line 84
    #@54
    .line 85
    iget-object v2, p0, Lax/bd/h;->t0:Lax/bd/h0;

    .line 86
    #@56
    .line 87
    invoke-static {p1, v1, v2, p2}, Lax/bd/m0;->l(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 88
    .line 89
    #@59
    .line 90
    invoke-static {p1, v0}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 91
    .line 92
    #@5c
    .line 93
    return-void
.end method
