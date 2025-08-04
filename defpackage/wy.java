package defpackage;

/* loaded from: classes2.dex */
public final class wy {
    public static final wy f = new wy(false, false, false, null, null);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final rz d;
    public final vw6 e;

    public wy(boolean z, boolean z2, boolean z3, rz rzVar, vw6 vw6Var) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = rzVar;
        this.e = vw6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy)) {
            return false;
        }
        wy wyVar = (wy) obj;
        return this.a == wyVar.a && this.b == wyVar.b && this.c == wyVar.c && hhd.f(this.d, wyVar.d) && hhd.f(this.e, wyVar.e);
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        rz rzVar = this.d;
        int iHashCode = (iF + (rzVar == null ? 0 : rzVar.hashCode())) * 31;
        vw6 vw6Var = this.e;
        return iHashCode + (vw6Var != null ? vw6Var.hashCode() : 0);
    }

    public final String toString() {
        return "AttachInfo(hasPhoto=" + this.a + ", hasInlineKeyboard=" + this.b + ", hasReplyKeyboard=" + this.c + ", attachModel=" + this.d + ", inlineKeyboard=" + this.e + ")";
    }
}
