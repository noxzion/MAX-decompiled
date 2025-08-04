package defpackage;

/* loaded from: classes.dex */
public final class xy0 implements yy0 {
    public final mge a;
    public final mge b;
    public final int c;

    public xy0(hge hgeVar) {
        int i = p1a.c;
        this.a = hgeVar;
        this.b = null;
        this.c = o1a.e;
    }

    @Override // defpackage.yy0
    public final int a() {
        return 4;
    }

    @Override // defpackage.yy0, defpackage.e7d
    public final mge c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xy0)) {
            return false;
        }
        xy0 xy0Var = (xy0) obj;
        if (!hhd.f(this.a, xy0Var.a)) {
            return false;
        }
        long j = p1a.a;
        return j == j && hhd.f(this.b, xy0Var.b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return p1a.a;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return this.a;
    }

    public final int hashCode() {
        int iH = us8.h(4, sxe.m(c3d.d(0, this.a.hashCode() * 31, 31), 31, p1a.a), 31);
        mge mgeVar = this.b;
        return iH + (mgeVar != null ? mgeVar.hashCode() : 0);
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
        StringBuilder sb = new StringBuilder("HeaderBottom(title=");
        sb.append(this.a);
        sb.append(", sectionId=0, itemId=");
        sb.append(p1a.a);
        sb.append(", sectionItemType=");
        sb.append("SOLO");
        sb.append(", descriptionRes=");
        return me4.k(sb, this.b, ")");
    }

    @Override // defpackage.e7d
    public final int u() {
        return 0;
    }
}
