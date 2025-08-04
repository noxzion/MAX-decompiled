package defpackage;

/* loaded from: classes2.dex */
public final class zsc implements etc {
    public final mge a;
    public final int b;
    public final long c;
    public final int o = vaa.s;

    public zsc(hge hgeVar, int i, long j) {
        this.a = hgeVar;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.etc
    public final int a() {
        return 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zsc)) {
            return false;
        }
        zsc zscVar = (zsc) obj;
        return hhd.f(this.a, zscVar.a) && this.b == zscVar.b && this.c == zscVar.c;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.c;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return hr1.t(4) + sxe.m(c3d.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    @Override // defpackage.etc
    public final boolean i() {
        return false;
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.o;
    }

    public final String toString() {
        return "Header(title=" + this.a + ", sectionId=" + this.b + ", itemId=" + this.c + ", sectionItemType=SOLO)";
    }

    @Override // defpackage.e7d
    public final int u() {
        return this.b;
    }
}
