package defpackage;

/* loaded from: classes.dex */
public final class aze implements pg7 {
    public final mge a;
    public final ub0 b;
    public final String c;
    public final le1 o;

    public aze(lge lgeVar, ub0 ub0Var, String str, le1 le1Var) {
        this.a = lgeVar;
        this.b = ub0Var;
        this.c = str;
        this.o = le1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aze)) {
            return false;
        }
        aze azeVar = (aze) obj;
        return hhd.f(this.a, azeVar.a) && hhd.f(this.b, azeVar.b) && hhd.f(this.c, azeVar.c) && hhd.f(this.o, azeVar.o);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.o.a;
    }

    public final int hashCode() {
        return this.o.hashCode() + me4.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return o1a.K0;
    }

    public final String toString() {
        return "UserInWaitingData(name=" + this.a + ", avatarAbbreviationModel=" + this.b + ", url=" + this.c + ", participantId=" + this.o + ")";
    }
}
