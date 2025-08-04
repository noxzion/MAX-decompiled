package defpackage;

/* loaded from: classes2.dex */
public final class atc implements etc {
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

    public atc(int i, mge mgeVar, int i2, long j, d7d d7dVar, mge mgeVar2, b7d b7dVar, Integer num, boolean z, int i3) {
        d7dVar = (i3 & 16) != 0 ? d7d.b : d7dVar;
        mgeVar2 = (i3 & 32) != 0 ? null : mgeVar2;
        b7dVar = (i3 & 64) != 0 ? null : b7dVar;
        num = (i3 & 128) != 0 ? null : num;
        z = (i3 & 256) != 0 ? true : z;
        this.a = i;
        this.b = mgeVar;
        this.c = i2;
        this.o = j;
        this.X = d7dVar;
        this.Y = mgeVar2;
        this.Z = b7dVar;
        this.w0 = num;
        this.x0 = z;
        this.y0 = vaa.t;
    }

    @Override // defpackage.etc
    public final int a() {
        return this.a;
    }

    @Override // defpackage.etc, defpackage.e7d
    public final Integer b() {
        return this.w0;
    }

    @Override // defpackage.etc, defpackage.e7d
    public final mge c() {
        return this.Y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof atc)) {
            return false;
        }
        atc atcVar = (atc) obj;
        return this.a == atcVar.a && hhd.f(this.b, atcVar.b) && this.c == atcVar.c && this.o == atcVar.o && this.X == atcVar.X && hhd.f(this.Y, atcVar.Y) && hhd.f(this.Z, atcVar.Z) && hhd.f(this.w0, atcVar.w0) && this.x0 == atcVar.x0;
    }

    @Override // defpackage.etc, defpackage.e7d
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

    @Override // defpackage.etc, defpackage.e7d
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
        StringBuilder sb = new StringBuilder("SettingPrivacyItem(sectionItemType=");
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
