package defpackage;

/* loaded from: classes2.dex */
public final class i8b implements j8b {
    public final Long a;
    public final mge b;

    public i8b(Long l, mge mgeVar) {
        this.a = l;
        this.b = mgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8b)) {
            return false;
        }
        i8b i8bVar = (i8b) obj;
        return hhd.f(this.a, i8bVar.a) && hhd.f(this.b, i8bVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        return this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        return "UpdateError(requestId=" + this.a + ", errorText=" + this.b + ")";
    }
}
