package defpackage;

/* loaded from: classes.dex */
public final class jx0 implements e7d {
    public final d7d X;
    public final mge Y;
    public final b7d Z;
    public final int a;
    public final mge b;
    public final int c;
    public final long o;
    public final Integer w0;
    public final int x0;
    public final boolean y0;

    public jx0(hge hgeVar, long j, d7d d7dVar, hge hgeVar2, b7d b7dVar, Integer num, int i, boolean z, int i2) {
        d7dVar = (i2 & 16) != 0 ? d7d.b : d7dVar;
        hgeVar2 = (i2 & 32) != 0 ? null : hgeVar2;
        b7dVar = (i2 & 64) != 0 ? null : b7dVar;
        i = (i2 & 256) != 0 ? o1a.k0 : i;
        z = (i2 & 512) != 0 ? true : z;
        this.a = 4;
        this.b = hgeVar;
        this.c = 0;
        this.o = j;
        this.X = d7dVar;
        this.Y = hgeVar2;
        this.Z = b7dVar;
        this.w0 = num;
        this.x0 = i;
        this.y0 = z;
    }

    @Override // defpackage.e7d
    public final Integer b() {
        return this.w0;
    }

    @Override // defpackage.e7d
    public final mge c() {
        return this.Y;
    }

    @Override // defpackage.e7d
    public final v6d d() {
        return null;
    }

    @Override // defpackage.e7d
    public final mge e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx0)) {
            return false;
        }
        jx0 jx0Var = (jx0) obj;
        return this.a == jx0Var.a && hhd.f(this.b, jx0Var.b) && this.c == jx0Var.c && this.o == jx0Var.o && this.X == jx0Var.X && hhd.f(this.Y, jx0Var.Y) && hhd.f(this.Z, jx0Var.Z) && hhd.f(this.w0, jx0Var.w0) && this.x0 == jx0Var.x0 && this.y0 == jx0Var.y0;
    }

    @Override // defpackage.e7d
    public final b7d f() {
        return this.Z;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.o;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return this.b;
    }

    @Override // defpackage.e7d
    public final d7d getType() {
        return this.X;
    }

    public final int hashCode() {
        int iHashCode = (this.X.hashCode() + sxe.m(c3d.d(this.c, c3d.e(hr1.t(this.a) * 31, 31, this.b), 31), 31, this.o)) * 31;
        mge mgeVar = this.Y;
        int iHashCode2 = (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        b7d b7dVar = this.Z;
        int iHashCode3 = (iHashCode2 + (b7dVar == null ? 0 : b7dVar.hashCode())) * 31;
        Integer num = this.w0;
        return Boolean.hashCode(this.y0) + c3d.d(this.x0, (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.x0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionItem(sectionItemType=");
        sb.append(m4b.m(this.a));
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", sectionId=");
        sb.append(this.c);
        sb.append(", itemId=");
        sb.append(this.o);
        sb.append(", type=");
        sb.append(this.X);
        sb.append(", descriptionRes=");
        sb.append(this.Y);
        sb.append(", endView=");
        sb.append(this.Z);
        sb.append(", startIconRes=");
        sb.append(this.w0);
        sb.append(", viewType=");
        sb.append(this.x0);
        sb.append(", isAvailable=");
        return hr1.j(sb, this.y0, ")");
    }

    @Override // defpackage.e7d
    public final int u() {
        return this.c;
    }
}
