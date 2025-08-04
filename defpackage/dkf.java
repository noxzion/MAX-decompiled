package defpackage;

/* loaded from: classes2.dex */
public final class dkf extends lbe {
    public final String c;
    public final String o;

    public dkf(String str, String str2) {
        this.c = str;
        this.o = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkf)) {
            return false;
        }
        dkf dkfVar = (dkf) obj;
        return hhd.f(this.c, dkfVar.c) && hhd.f(this.o, dkfVar.o);
    }

    public final int hashCode() {
        String str = this.c;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.o;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.eae
    public final String toString() {
        StringBuilder sb = new StringBuilder("Response(url=");
        sb.append(this.c);
        sb.append(", queryId=");
        return wn6.l(sb, this.o, ")");
    }
}
