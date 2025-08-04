package defpackage;

/* loaded from: classes.dex */
public final class ix1 implements jx1 {
    public final int X;
    public final long Y;
    public final long a;
    public final hud b;
    public final mge c;
    public final Integer o;

    public ix1(long j, hud hudVar) {
        this.a = j;
        this.b = hudVar;
        this.c = hudVar.b;
        this.o = hudVar.o;
        this.X = hudVar.x0;
        this.Y = hudVar.y0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix1)) {
            return false;
        }
        ix1 ix1Var = (ix1) obj;
        return this.a == ix1Var.a && hhd.f(this.b, ix1Var.b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.Y;
    }

    @Override // defpackage.jx1
    public final mge getName() {
        return this.c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.X;
    }

    @Override // defpackage.jx1
    public final boolean r() {
        return this.b.Y == 1;
    }

    public final String toString() {
        return "StickerSet(setId=" + this.a + ", model=" + this.b + ")";
    }
}
