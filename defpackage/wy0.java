package defpackage;

/* loaded from: classes.dex */
public final class wy0 implements yy0 {
    public final mge a;
    public final int b;
    public final int c;

    public wy0(int i, hge hgeVar) {
        int i2 = p1a.c;
        this.a = hgeVar;
        this.b = i;
        this.c = o1a.f;
    }

    @Override // defpackage.yy0
    public final int a() {
        return 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy0)) {
            return false;
        }
        wy0 wy0Var = (wy0) obj;
        if (!hhd.f(this.a, wy0Var.a) || this.b != wy0Var.b) {
            return false;
        }
        long j = p1a.b;
        return j == j;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return p1a.b;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return hr1.t(4) + sxe.m(c3d.d(this.b, this.a.hashCode() * 31, 31), 31, p1a.b);
    }

    @Override // defpackage.yy0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.c;
    }

    public final String toString() {
        return "Header(title=" + this.a + ", sectionId=" + this.b + ", itemId=" + p1a.b + ", sectionItemType=SOLO)";
    }

    @Override // defpackage.e7d
    public final int u() {
        return this.b;
    }
}
