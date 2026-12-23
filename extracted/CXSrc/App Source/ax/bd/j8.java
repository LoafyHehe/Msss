# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 4 methods • 0 annotations • max 8 registers

.class public final Lax/bd/j8;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/j8;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final q:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/k8;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/j8;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/j8;->q:Ljava/util/List;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static varargs k([Lax/bd/i6;)Lax/bd/j8;
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x1

    #@3
    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    #@6
    .line 7
    const/4 v1, 0x0

    #@7
    .line 8
    aget-object p0, p0, v1

    .line 9
    #@9
    .line 10
    iget-byte p0, p0, Lax/bd/i6;->q:B

    .line 11
    #@b
    .line 12
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object p0

    #@f
    .line 16
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    #@12
    .line 19
    new-instance p0, Lax/bd/j8;

    .line 20
    #@14
    .line 21
    invoke-direct {p0, v0}, Lax/bd/j8;-><init>(Ljava/util/ArrayList;)V

    .line 22
    .line 23
    #@17
    .line 24
    return-object p0
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 5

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
    iget-object v0, p0, Lax/bd/j8;->q:Ljava/util/List;

    .line 8
    #@8
    .line 9
    if-nez v0, :cond_0

    .line 10
    #@a
    .line 11
    goto :goto_1

    #@b
    .line 12
    :cond_0
    const/4 v1, 0x1

    #@c
    .line 13
    invoke-static {p1, v1}, Lax/bd/m0;->q(Landroid/os/Parcel;I)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v1

    #@10
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    #@13
    .line 20
    move-result v2

    #@14
    .line 21
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 22
    .line 23
    #@17
    .line 24
    const/4 v3, 0x0

    #@18
    .line 25
    :goto_0
    if-ge v3, v2, :cond_1

    .line 26
    #@1a
    .line 27
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-object v4

    #@1e
    .line 31
    check-cast v4, Ljava/lang/Integer;

    .line 32
    #@20
    .line 33
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    #@23
    .line 36
    move-result v4

    #@24
    .line 37
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 38
    .line 39
    #@27
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    #@29
    .line 42
    goto :goto_0

    #@2a
    .line 43
    :cond_1
    invoke-static {p1, v1}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 44
    .line 45
    #@2d
    .line 46
    :goto_1
    invoke-static {p1, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 47
    .line 48
    #@30
    .line 49
    return-void
.end method
