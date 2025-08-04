package defpackage;

/* loaded from: classes.dex */
public final class vy0 implements yy0 {
    public final d7d X;
    public final mge Y;
    public final b7d Z;
    public final int a;
    public final mge b;
    public final int c;
    public final long o;
    public final Integer w0;
    public final boolean x0;
    public final int y0;

    public vy0(int i, hge hgeVar, int i2, long j, hge hgeVar2, z6d z6dVar, Integer num, int i3) {
        d7d d7dVar = d7d.b;
        hgeVar2 = (i3 & 32) != 0 ? null : hgeVar2;
        this.a = i;
        this.b = hgeVar;
        this.c = i2;
        this.o = j;
        this.X = d7dVar;
        this.Y = hgeVar2;
        this.Z = z6dVar;
        this.w0 = num;
        this.x0 = true;
        this.y0 = o1a.g;
    }

    @Override // defpackage.yy0
    public final int a() {
        return this.a;
    }

    @Override // defpackage.yy0, defpackage.e7d
    public final Integer b() {
        return this.w0;
    }

    @Override // defpackage.yy0, defpackage.e7d
    public final mge c() {
        return this.Y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy0)) {
            return false;
        }
        vy0 vy0Var = (vy0) obj;
        return this.a == vy0Var.a && hhd.f(this.b, vy0Var.b) && this.c == vy0Var.c && this.o == vy0Var.o && this.X == vy0Var.X && hhd.f(this.Y, vy0Var.Y) && hhd.f(this.Z, vy0Var.Z) && hhd.f(this.w0, vy0Var.w0) && this.x0 == vy0Var.x0;
    }

    @Override // defpackage.yy0, defpackage.e7d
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

    @Override // defpackage.yy0, defpackage.e7d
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
        return Boolean.hashCode(this.x0) + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.y0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallAdminSettingsItem(sectionItemType=");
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
        sb.append(", clickable=");
        return hr1.j(sb, this.x0, ")");
    }

    @Override // defpackage.e7d
    public final int u() {
        return this.c;
    }
}
