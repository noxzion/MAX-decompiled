package defpackage;

/* loaded from: classes2.dex */
public final class ord {
    public final nrd a;
    public final prd b;
    public final qrd c;

    public ord(nrd nrdVar, prd prdVar, qrd qrdVar) {
        this.a = nrdVar;
        this.b = prdVar;
        this.c = qrdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ord)) {
            return false;
        }
        ord ordVar = (ord) obj;
        return hhd.f(this.a, ordVar.a) && hhd.f(this.b, ordVar.b) && hhd.f(this.c, ordVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StatesColors(background=" + this.a + ", icon=" + this.b + ", text=" + this.c + ")";
    }
}
