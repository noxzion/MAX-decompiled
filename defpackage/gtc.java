package defpackage;

/* loaded from: classes2.dex */
public final class gtc implements itc {
    public final mge a;
    public final int b;
    public final long c;
    public final int o = saa.C;

    public gtc(hge hgeVar, int i, long j) {
        this.a = hgeVar;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.itc
    public final int a() {
        return 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gtc)) {
            return false;
        }
        gtc gtcVar = (gtc) obj;
        return hhd.f(this.a, gtcVar.a) && this.b == gtcVar.b && this.c == gtcVar.c;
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

    @Override // defpackage.itc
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
