package defpackage;

/* loaded from: classes2.dex */
public final class d0c {
    public final ryb a;
    public final long b;
    public final long c;
    public final yr8 d;

    public d0c(ryb rybVar, long j, long j2, yr8 yr8Var) {
        this.a = rybVar;
        this.b = j;
        this.c = j2;
        this.d = yr8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0c)) {
            return false;
        }
        d0c d0cVar = (d0c) obj;
        return hhd.f(this.a, d0cVar.a) && this.b == d0cVar.b && this.c == d0cVar.c && hhd.f(this.d, d0cVar.d);
    }

    public final int hashCode() {
        int iM = sxe.m(sxe.m(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        yr8 yr8Var = this.d;
        return iM + (yr8Var == null ? 0 : yr8Var.hashCode());
    }

    public final String toString() {
        return "SelfReactionData(selfReaction=" + ((Object) this.a) + ", msgLocalId=" + this.b + ", msgServerId=" + this.c + ", reactions=" + this.d + ")";
    }
}
