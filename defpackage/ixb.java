package defpackage;

/* loaded from: classes.dex */
public final class ixb {
    public static final ixb c = new ixb(mge.a, null);
    public final mge a;
    public final mge b;

    public ixb(mge mgeVar, jge jgeVar) {
        this.a = mgeVar;
        this.b = jgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ixb)) {
            return false;
        }
        ixb ixbVar = (ixb) obj;
        return hhd.f(this.a, ixbVar.a) && hhd.f(this.b, ixbVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        return iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode());
    }

    public final String toString() {
        return "RaiseHandState(title=" + this.a + ", subtitle=" + this.b + ")";
    }
}
