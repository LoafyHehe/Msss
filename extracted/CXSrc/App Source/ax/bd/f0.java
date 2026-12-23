# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 9 methods • 1 annotations • max 5 registers

.class public final Lax/bd/f0;
.super Lax/jc/a;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lax/jc/a;",
        "Ljava/lang/Iterable<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/f0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final q:Landroid/os/Bundle;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/g0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/f0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Lax/jc/a;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/e0;

    .line 2
    #@2
    .line 3
    invoke-direct {v0, p0}, Lax/bd/e0;-><init>(Lax/bd/f0;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-object v0
.end method

.method public final k(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    return-object p1
.end method

.method public final l()Ljava/lang/Double;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    const-string v1, "value"

    .line 4
    #@4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getDouble(Ljava/lang/String;)D

    .line 6
    .line 7
    #@7
    .line 8
    move-result-wide v0

    #@8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    const-string v0, "currency"

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 4
    #@4
    .line 5
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    return-object v0
.end method

.method public final u()Landroid/os/Bundle;
    .locals 2

    #@0
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/bd/f0;->q:Landroid/os/Bundle;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 6
    .line 7
    #@7
    .line 8
    return-object v0
.end method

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
    const/4 v0, 0x2

    #@7
    .line 8
    invoke-virtual {p0}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    invoke-static {p1, v0, v1}, Lax/bd/m0;->j(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 13
    .line 14
    #@e
    .line 15
    invoke-static {p1, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 16
    .line 17
    #@11
    .line 18
    return-void
.end method
