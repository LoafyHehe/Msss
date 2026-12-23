# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 1 registers

.class public interface abstract Lax/a3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lax/a3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/a3/a$a;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Lax/a3/a$a;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/a3/a;->a:Lax/a3/a;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract a(Lax/j2/s;)Z
.end method

.method public abstract b(Lax/j2/s;)Lax/t3/a;
.end method
