package defpackage;

/* loaded from: classes2.dex */
public final class iea implements jea {
    public final oaa a;

    public iea(oaa oaaVar) {
        this.a = oaaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iea) && hhd.f(this.a, ((iea) obj).a);
    }

    public final int hashCode() {
        oaa oaaVar = this.a;
        if (oaaVar == null) {
            return 0;
        }
        return oaaVar.hashCode();
    }

    public final String toString() {
        return "Search(listener=" + this.a + ")";
    }
}
