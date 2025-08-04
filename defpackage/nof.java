package defpackage;

/* loaded from: classes2.dex */
public final class nof {
    public static final mof Companion = new mof();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ nof(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            bm3.I(i, 15, lof.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nof)) {
            return false;
        }
        nof nofVar = (nof) obj;
        return hhd.f(this.a, nofVar.a) && hhd.f(this.b, nofVar.b) && hhd.f(this.c, nofVar.c) && hhd.f(this.d, nofVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = me4.d(me4.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c);
        String str2 = this.d;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebAppStorageSaveKeyRequest(queryId=");
        sb.append(this.a);
        sb.append(", requestId=");
        sb.append(this.b);
        sb.append(", key=");
        sb.append(this.c);
        sb.append(", value=");
        return wn6.l(sb, this.d, ")");
    }
}
