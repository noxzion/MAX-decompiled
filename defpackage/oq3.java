package defpackage;

/* loaded from: classes2.dex */
public final class oq3 {
    public final mge a;
    public final Integer b;
    public final vce c;
    public final vce d;
    public final s16 e;

    public oq3(mge mgeVar, Integer num, vce vceVar, vce vceVar2, s16 s16Var) {
        this.a = mgeVar;
        this.b = num;
        this.c = vceVar;
        this.d = vceVar2;
        this.e = s16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq3)) {
            return false;
        }
        oq3 oq3Var = (oq3) obj;
        return hhd.f(this.a, oq3Var.a) && hhd.f(this.b, oq3Var.b) && this.c == oq3Var.c && this.d == oq3Var.d && hhd.f(this.e, oq3Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ContextMenuAction(title=" + this.a + ", icon=" + this.b + ", iconColor=" + this.c + ", titleColor=" + this.d + ", clickAction=" + this.e + ")";
    }

    public /* synthetic */ oq3(hge hgeVar, Integer num, s16 s16Var, int i) {
        this(hgeVar, (i & 2) != 0 ? null : num, vce.y0, vce.H0, s16Var);
    }
}
