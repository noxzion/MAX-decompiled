package defpackage;

/* loaded from: classes.dex */
public final class lm1 {
    public static final lm1 h = new lm1(true, raf.a, 96);
    public final le1 a;
    public final le1 b;
    public final le1 c;
    public final boolean d;
    public final raf e;
    public final boolean f;
    public final vye g;

    public lm1(le1 le1Var, le1 le1Var2, le1 le1Var3, boolean z, raf rafVar, boolean z2, vye vyeVar) {
        this.a = le1Var;
        this.b = le1Var2;
        this.c = le1Var3;
        this.d = z;
        this.e = rafVar;
        this.f = z2;
        this.g = vyeVar;
    }

    public static lm1 a(lm1 lm1Var, le1 le1Var, le1 le1Var2, le1 le1Var3, raf rafVar, boolean z, vye vyeVar, int i) {
        if ((i & 1) != 0) {
            le1Var = lm1Var.a;
        }
        le1 le1Var4 = le1Var;
        if ((i & 2) != 0) {
            le1Var2 = lm1Var.b;
        }
        le1 le1Var5 = le1Var2;
        if ((i & 4) != 0) {
            le1Var3 = lm1Var.c;
        }
        le1 le1Var6 = le1Var3;
        boolean z2 = (i & 8) != 0 ? lm1Var.d : false;
        if ((i & 16) != 0) {
            rafVar = lm1Var.e;
        }
        raf rafVar2 = rafVar;
        if ((i & 32) != 0) {
            z = lm1Var.f;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            vyeVar = lm1Var.g;
        }
        lm1Var.getClass();
        return new lm1(le1Var4, le1Var5, le1Var6, z2, rafVar2, z3, vyeVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm1)) {
            return false;
        }
        lm1 lm1Var = (lm1) obj;
        return hhd.f(this.a, lm1Var.a) && hhd.f(this.b, lm1Var.b) && hhd.f(this.c, lm1Var.c) && this.d == lm1Var.d && this.e == lm1Var.e && this.f == lm1Var.f && this.g == lm1Var.g;
    }

    public final int hashCode() {
        le1 le1Var = this.a;
        int iHashCode = (le1Var == null ? 0 : le1Var.hashCode()) * 31;
        le1 le1Var2 = this.b;
        int iHashCode2 = (iHashCode + (le1Var2 == null ? 0 : le1Var2.hashCode())) * 31;
        le1 le1Var3 = this.c;
        return this.g.hashCode() + th2.f((this.e.hashCode() + th2.f((iHashCode2 + (le1Var3 != null ? le1Var3.hashCode() : 0)) * 31, 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        return "CallUserState(pinnedOpponentId=" + this.a + ", pipOpponentIdState=" + this.b + ", selectedOpponentId=" + this.c + ", canShowInviteBanner=" + this.d + ", modeView=" + this.e + ", raiseHandOnce=" + this.f + ", vpnNotification=" + this.g + ")";
    }

    public /* synthetic */ lm1(boolean z, raf rafVar, int i) {
        this(null, null, null, (i & 8) != 0 ? true : z, (i & 16) != 0 ? raf.a : rafVar, false, vye.o);
    }
}
