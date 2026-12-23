# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 5 registers

.class public final Lax/bd/o;
.super Lax/jc/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lax/bd/o;",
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
    new-instance v0, Lax/bd/p;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/o;->CREATOR:Landroid/os/Parcelable$Creator;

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
    iput-object p1, p0, Lax/bd/o;->q:Landroid/os/Bundle;

    .line 5
    #@5
    .line 6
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
    iget-object v1, p0, Lax/bd/o;->q:Landroid/os/Bundle;

    .line 9
    #@9
    .line 10
    invoke-static {p1, v0, v1}, Lax/bd/m0;->j(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 11
    .line 12
    #@c
    .line 13
    invoke-static {p1, p2}, Lax/bd/m0;->s(Landroid/os/Parcel;I)V

    .line 14
    .line 15
    #@f
    .line 16
    return-void
.end method
