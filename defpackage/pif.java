package defpackage;

/* loaded from: classes2.dex */
public final class pif {
    public static final oif Companion = new oif();
    public final String a;
    public final boolean b;

    public /* synthetic */ pif(String str, int i, boolean z) {
        if (3 != (i & 3)) {
            bm3.I(i, 3, nif.a.d());
            throw null;
        }
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pif)) {
            return false;
        }
        pif pifVar = (pif) obj;
        return hhd.f(this.a, pifVar.a) && this.b == pifVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WebAppBiometryUnavailableResponse(requestId=" + this.a + ", available=" + this.b + ")";
    }

    public pif(String str) {
        this.a = str;
        this.b = false;
    }
}
