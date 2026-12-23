# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 8 fields • 3 methods • 0 annotations • max 10 registers

.class public final Lax/bd/h8;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/h8;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public X:[B

.field public final Y:Ljava/lang/String;

.field public final Z:Landroid/os/Bundle;

.field public final n0:I

.field public final o0:J

.field public p0:Ljava/lang/String;

.field public final q:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/i8;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/h8;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(J[BLjava/lang/String;Landroid/os/Bundle;IJLjava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p1, p0, Lax/bd/h8;->q:J

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/h8;->X:[B

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/h8;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-object p5, p0, Lax/bd/h8;->Z:Landroid/os/Bundle;

    .line 11
    #@b
    .line 12
    iput p6, p0, Lax/bd/h8;->n0:I

    .line 13
    #@d
    .line 14
    iput-wide p7, p0, Lax/bd/h8;->o0:J

    .line 15
    #@f
    .line 16
    iput-object p9, p0, Lax/bd/h8;->p0:Ljava/lang/String;

    .line 17
    #@11
    .line 18
    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    #@0
    .line 1
    const/16 p2, 0x4f45

    .line 2
    #@2
    .line 3
    invoke-static {p1, p2}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p2

    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    const/16 v1, 0x8

    .line 9
    #@9
    .line 10
    invoke-static {p1, v0, v1}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 11
    .line 12
    #@c
    .line 13
    iget-wide v2, p0, Lax/bd/h8;->q:J

    .line 14
    #@e
    .line 15
    invoke-virtual {p1, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v0, p0, Lax/bd/h8;->X:[B

    .line 19
    #@13
    .line 20
    if-nez v0, :cond_0

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_0
    const/4 v2, 0x2

    #@17
    .line 24
    invoke-static {p1, v2}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v2

    #@1b
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-static {p1, v2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 32
    .line 33
    #@21
    .line 34
    :goto_0
    const/4 v0, 0x3

    #@22
    .line 35
    iget-object v2, p0, Lax/bd/h8;->Y:Ljava/lang/String;

    .line 36
    #@24
    .line 37
    invoke-static {p1, v0, v2}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object v0, p0, Lax/bd/h8;->Z:Landroid/os/Bundle;

    .line 41
    #@29
    .line 42
    const/4 v2, 0x4

    #@2a
    .line 43
    invoke-static {p1, v2, v0}, Lax/bd/m0;->j(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 44
    .line 45
    #@2d
    .line 46
    const/4 v0, 0x5

    #@2e
    .line 47
    invoke-static {p1, v0, v2}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 48
    .line 49
    #@31
    .line 50
    iget v0, p0, Lax/bd/h8;->n0:I

    .line 51
    #@33
    .line 52
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 53
    .line 54
    #@36
    .line 55
    const/4 v0, 0x6

    #@37
    .line 56
    invoke-static {p1, v0, v1}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 57
    .line 58
    #@3a
    .line 59
    iget-wide v0, p0, Lax/bd/h8;->o0:J

    .line 60
    #@3c
    .line 61
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 62
    .line 63
    #@3f
    .line 64
    const/4 v0, 0x7

    #@40
    .line 65
    iget-object v1, p0, Lax/bd/h8;->p0:Ljava/lang/String;

    .line 66
    #@42
    .line 67
    invoke-static {p1, v0, v1}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 68
    .line 69
    #@45
    .line 70
    invoke-static {p1, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 71
    .line 72
    #@48
    .line 73
    return-void
.end method
