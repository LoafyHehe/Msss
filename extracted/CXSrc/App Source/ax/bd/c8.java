# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 3 methods • 0 annotations • max 5 registers

.class public final Lax/bd/c8;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/c8;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final X:J

.field public final Y:I

.field public final q:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/d8;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/c8;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/c8;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-wide p3, p0, Lax/bd/c8;->X:J

    .line 7
    #@7
    .line 8
    iput p1, p0, Lax/bd/c8;->Y:I

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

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
    iget-object v1, p0, Lax/bd/c8;->q:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    invoke-static {p1, v0, v1}, Lax/bd/m0;->m(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 11
    .line 12
    #@c
    .line 13
    const/16 v0, 0x8

    .line 14
    #@e
    .line 15
    const/4 v1, 0x2

    #@f
    .line 16
    invoke-static {p1, v1, v0}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 17
    .line 18
    #@12
    .line 19
    iget-wide v0, p0, Lax/bd/c8;->X:J

    .line 20
    #@14
    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 22
    .line 23
    #@17
    .line 24
    const/4 v0, 0x4

    #@18
    .line 25
    const/4 v1, 0x3

    #@19
    .line 26
    invoke-static {p1, v1, v0}, Lax/bd/m0;->t(Landroid/os/Parcel;II)V

    .line 27
    .line 28
    #@1c
    .line 29
    iget v0, p0, Lax/bd/c8;->Y:I

    .line 30
    #@1e
    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 32
    .line 33
    #@21
    .line 34
    invoke-static {p1, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 35
    .line 36
    #@24
    .line 37
    return-void
.end method
