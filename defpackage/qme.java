package defpackage;

/* loaded from: classes2.dex */
public final class qme {
    public final pme a;
    public final tme b;
    public final rme c;
    public final sme d;

    public qme(pme pmeVar, tme tmeVar, rme rmeVar, sme smeVar) {
        this.a = pmeVar;
        this.b = tmeVar;
        this.c = rmeVar;
        this.d = smeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qme)) {
            return false;
        }
        qme qmeVar = (qme) obj;
        return hhd.f(this.a, qmeVar.a) && hhd.f(this.b, qmeVar.b) && hhd.f(this.c, qmeVar.c) && hhd.f(this.d, qmeVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TopbarColors(background=" + this.a + ", text=" + this.b + ", icon=" + this.c + ", stroke=" + this.d + ")";
    }
}
