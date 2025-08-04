package defpackage;

/* loaded from: classes2.dex */
public final class htc implements itc {
    public final d7d X;
    public final mge Y;
    public final b7d Z;
    public final int a;
    public final mge b;
    public final int c;
    public final long o;
    public final int w0;

    public htc(int i, hge hgeVar, int i2, long j, b7d b7dVar) {
        d7d d7dVar = d7d.b;
        this.a = i;
        this.b = hgeVar;
        this.c = i2;
        this.o = j;
        this.X = d7dVar;
        this.Y = null;
        this.Z = b7dVar;
        this.w0 = saa.D;
    }

    @Override // defpackage.itc
    public final int a() {
        return this.a;
    }

    @Override // defpackage.itc, defpackage.e7d
    public final mge c() {
        return this.Y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof htc)) {
            return false;
        }
        htc htcVar = (htc) obj;
        return this.a == htcVar.a && hhd.f(this.b, htcVar.b) && this.c == htcVar.c && this.o == htcVar.o && this.X == htcVar.X && hhd.f(this.Y, htcVar.Y) && hhd.f(this.Z, htcVar.Z);
    }

    @Override // defpackage.itc, defpackage.e7d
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

    @Override // defpackage.itc, defpackage.e7d
    public final d7d getType() {
        return this.X;
    }

    public final int hashCode() {
        int iHashCode = (this.X.hashCode() + sxe.m(c3d.d(this.c, c3d.e(hr1.t(this.a) * 31, 31, this.b), 31), 31, this.o)) * 31;
        mge mgeVar = this.Y;
        int iHashCode2 = (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        b7d b7dVar = this.Z;
        return iHashCode2 + (b7dVar != null ? b7dVar.hashCode() : 0);
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.w0;
    }

    public final String toString() {
        return "SettingPrivacyItem(sectionItemType=" + m4b.m(this.a) + ", title=" + this.b + ", sectionId=" + this.c + ", itemId=" + this.o + ", type=" + this.X + ", descriptionRes=" + this.Y + ", endView=" + this.Z + ")";
    }

    @Override // defpackage.e7d
    public final int u() {
        return this.c;
    }
}
