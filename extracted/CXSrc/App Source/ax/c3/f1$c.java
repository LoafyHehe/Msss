# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 5 methods • 2 annotations • max 5 registers

.class final Lax/c3/f1$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/g3/m$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/f1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:J

.field public final b:Lax/o2/j;

.field private final c:Lax/o2/x;

.field private d:[B


# direct methods
.method public constructor <init>(Lax/o2/j;Lax/o2/f;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {}, Lax/c3/y;->a()J

    .line 5
    .line 6
    #@6
    .line 7
    move-result-wide v0

    #@7
    .line 8
    iput-wide v0, p0, Lax/c3/f1$c;->a:J

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 11
    #@b
    .line 12
    new-instance p1, Lax/o2/x;

    .line 13
    #@d
    .line 14
    invoke-direct {p1, p2}, Lax/o2/x;-><init>(Lax/o2/f;)V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 18
    #@12
    .line 19
    return-void
.end method

.method public static synthetic a(Lax/c3/f1$c;)Lax/o2/x;
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 2
    #@2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lax/c3/f1$c;)[B
    .locals 0

    #@0
    .line 1
    iget-object p0, p0, Lax/c3/f1$c;->d:[B

    .line 2
    #@2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/o2/x;->r()V

    .line 4
    .line 5
    #@5
    .line 6
    :try_start_0
    iget-object v0, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 7
    #@7
    .line 8
    iget-object v1, p0, Lax/c3/f1$c;->b:Lax/o2/j;

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, v1}, Lax/o2/x;->b(Lax/o2/j;)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    #@c
    .line 13
    const/4 v0, 0x0

    #@d
    .line 14
    :goto_0
    iget-object v1, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 15
    #@f
    .line 16
    const/4 v2, -0x1

    #@10
    .line 17
    if-eq v0, v2, :cond_2

    .line 18
    #@12
    .line 19
    :try_start_1
    invoke-virtual {v1}, Lax/o2/x;->o()J

    .line 20
    .line 21
    #@15
    .line 22
    move-result-wide v0

    #@16
    .line 23
    long-to-int v1, v0

    #@17
    .line 24
    iget-object v0, p0, Lax/c3/f1$c;->d:[B

    .line 25
    #@19
    .line 26
    if-nez v0, :cond_0

    .line 27
    #@1b
    .line 28
    const/16 v0, 0x400

    .line 29
    #@1d
    .line 30
    new-array v0, v0, [B

    .line 31
    #@1f
    .line 32
    iput-object v0, p0, Lax/c3/f1$c;->d:[B

    .line 33
    #@21
    .line 34
    goto :goto_1

    #@22
    .line 35
    :catchall_0
    move-exception v0

    #@23
    .line 36
    goto :goto_2

    #@24
    .line 37
    :cond_0
    array-length v2, v0

    #@25
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    #@27
    .line 40
    array-length v2, v0

    #@28
    .line 41
    mul-int/lit8 v2, v2, 0x2

    .line 42
    #@2a
    .line 43
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    iput-object v0, p0, Lax/c3/f1$c;->d:[B

    .line 48
    #@30
    .line 49
    :cond_1
    :goto_1
    iget-object v2, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 50
    #@32
    .line 51
    array-length v3, v0

    #@33
    .line 52
    sub-int/2addr v3, v1

    #@34
    .line 53
    invoke-virtual {v2, v0, v1, v3}, Lax/o2/x;->read([BII)I

    .line 54
    .line 55
    #@37
    .line 56
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    #@38
    .line 57
    goto :goto_0

    #@39
    .line 58
    :cond_2
    invoke-static {v1}, Lax/o2/i;->a(Lax/o2/f;)V

    .line 59
    .line 60
    #@3c
    .line 61
    return-void

    #@3d
    .line 62
    :goto_2
    iget-object v1, p0, Lax/c3/f1$c;->c:Lax/o2/x;

    .line 63
    #@3f
    .line 64
    invoke-static {v1}, Lax/o2/i;->a(Lax/o2/f;)V

    .line 65
    .line 66
    #@42
    .line 67
    throw v0
.end method

.method public c()V
    .locals 0

    #@0
    .line 1
    return-void
.end method
