# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 7 registers

.class public final Lax/bd/f;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/f;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final X:I

.field public final Y:J

.field public final q:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/g;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/f;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(JIJ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-wide p1, p0, Lax/bd/f;->q:J

    .line 5
    #@5
    .line 6
    iput p3, p0, Lax/bd/f;->X:I

    .line 7
    #@7
    .line 8
    iput-wide p4, p0, Lax/bd/f;->Y:J

    .line 9
    #@9
    .line 10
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
    iget-wide v2, p0, Lax/bd/f;->q:J

    .line 14
    #@e
    .line 15
    invoke-virtual {p1, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 16
    .line 17
    #@11
    .line 18
    const/4 v0, 0x4

    #@12
    .line 19
    const/4 v2, 0x2

    #@13
    .line 20
    invoke-static {p1, v2, v0}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 21
    .line 22
    #@16
    .line 23
    iget v0, p0, Lax/bd/f;->X:I

    .line 24
    #@18
    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 26
    .line 27
    #@1b
    .line 28
    const/4 v0, 0x3

    #@1c
    .line 29
    invoke-static {p1, v0, v1}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-wide v0, p0, Lax/bd/f;->Y:J

    .line 33
    #@21
    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 35
    .line 36
    #@24
    .line 37
    invoke-static {p1, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 38
    .line 39
    #@27
    .line 40
    return-void
.end method
