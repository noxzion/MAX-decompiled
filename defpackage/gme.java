package defpackage;

/* loaded from: classes.dex */
public final class gme {
    public final mge a;
    public final mge b;

    public gme(jge jgeVar, hge hgeVar) {
        this.a = jgeVar;
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gme)) {
            return false;
        }
        gme gmeVar = (gme) obj;
        return hhd.f(this.a, gmeVar.a) && hhd.f(this.b, gmeVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TooltipState(title=" + this.a + ", subtitle=" + this.b + ")";
    }
}
