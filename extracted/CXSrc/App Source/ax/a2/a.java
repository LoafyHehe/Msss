# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 1 annotations • max 1 registers

.class public abstract Lax/a2/a;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final a:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/os/PowerManager$WakeLock;",
            ">;"
        }
    .end annotation
.end field

.field public static b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/a2/a;->a:Landroid/util/SparseArray;

    .line 7
    #@7
    .line 8
    const/4 v0, 0x1

    #@8
    .line 9
    sput v0, Lax/a2/a;->b:I

    .line 10
    #@a
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    return-void
.end method
