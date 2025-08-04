package defpackage;

/* loaded from: classes2.dex */
public final class kab implements nab {
    public final Long a;
    public final mge b;

    public kab(Long l, mge mgeVar) {
        this.a = l;
        this.b = mgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kab)) {
            return false;
        }
        kab kabVar = (kab) obj;
        return hhd.f(this.a, kabVar.a) && hhd.f(this.b, kabVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        return this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        return "UpdateError(requestId=" + this.a + ", errorText=" + this.b + ")";
    }
}
