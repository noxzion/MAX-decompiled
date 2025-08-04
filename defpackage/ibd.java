package defpackage;

/* loaded from: classes2.dex */
public final class ibd {
    public final mge a;
    public final String b;

    public ibd(mge mgeVar, String str) {
        this.a = mgeVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ibd)) {
            return false;
        }
        ibd ibdVar = (ibd) obj;
        return hhd.f(this.a, ibdVar.a) && hhd.f(this.b, ibdVar.b);
    }

    public final int hashCode() {
        mge mgeVar = this.a;
        int iHashCode = (mgeVar == null ? 0 : mgeVar.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "QuoteContent(body=" + this.a + ", imageUri=" + this.b + ")";
    }
}
