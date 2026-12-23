# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 5 methods • 0 annotations • max 7 registers

.class public final Lax/bd/h0;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/h0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final X:Lax/bd/f0;

.field public final Y:Ljava/lang/String;

.field public final Z:J

.field public final q:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/i0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/h0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(Lax/bd/h0;J)V
    .locals 1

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
    iget-object v0, p1, Lax/bd/h0;->q:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    iput-object v0, p0, Lax/bd/h0;->q:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    iget-object v0, p1, Lax/bd/h0;->X:Lax/bd/f0;

    .line 12
    #@c
    .line 13
    iput-object v0, p0, Lax/bd/h0;->X:Lax/bd/f0;

    .line 14
    #@e
    .line 15
    iget-object p1, p1, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    iput-wide p2, p0, Lax/bd/h0;->Z:J

    .line 20
    #@14
    .line 21
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V
    .locals 0

    #@0
    .line 22
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    #@3
    iput-object p1, p0, Lax/bd/h0;->q:Ljava/lang/String;

    #@5
    iput-object p2, p0, Lax/bd/h0;->X:Lax/bd/f0;

    #@7
    iput-object p3, p0, Lax/bd/h0;->Y:Ljava/lang/String;

    #@9
    iput-wide p4, p0, Lax/bd/h0;->Z:J

    #@b
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/h0;->X:Lax/bd/f0;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    iget-object v1, p0, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v2

    #@c
    .line 13
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    iget-object v3, p0, Lax/bd/h0;->q:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v4

    #@16
    .line 23
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v4

    #@1a
    .line 27
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v5

    #@1e
    .line 31
    add-int/lit8 v2, v2, 0xd

    .line 32
    #@20
    .line 33
    add-int/2addr v2, v4

    #@21
    .line 34
    new-instance v4, Ljava/lang/StringBuilder;

    .line 35
    #@23
    .line 36
    add-int/lit8 v2, v2, 0x8

    .line 37
    #@25
    .line 38
    add-int/2addr v2, v5

    #@26
    .line 39
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 40
    .line 41
    #@29
    .line 42
    const-string v2, "origin="

    .line 43
    #@2b
    .line 44
    const-string v5, ",name="

    .line 45
    #@2d
    .line 46
    invoke-static {v4, v2, v1, v5, v3}, Lax/ag/a0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    #@30
    .line 49
    const-string v1, ",params="

    .line 50
    #@32
    .line 51
    invoke-static {v4, v1, v0}, Lax/a9/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    #@0
    .line 1
    invoke-static {p0, p1, p2}, Lax/bd/i0;->a(Lax/bd/h0;Landroid/os/Parcel;I)V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method
