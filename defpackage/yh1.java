package defpackage;

/* loaded from: classes.dex */
public final class yh1 {
    public static final yh1 g = new yh1(false, false, false, null, false, null);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final le1 d;
    public final boolean e;
    public final qja f;

    public yh1(boolean z, boolean z2, boolean z3, le1 le1Var, boolean z4, qja qjaVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = le1Var;
        this.e = z4;
        this.f = qjaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh1)) {
            return false;
        }
        yh1 yh1Var = (yh1) obj;
        return this.a == yh1Var.a && this.b == yh1Var.b && this.c == yh1Var.c && hhd.f(this.d, yh1Var.d) && this.e == yh1Var.e && hhd.f(this.f, yh1Var.f);
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        le1 le1Var = this.d;
        int iF2 = th2.f((iF + (le1Var == null ? 0 : le1Var.hashCode())) * 31, 31, this.e);
        qja qjaVar = this.f;
        return iF2 + (qjaVar != null ? qjaVar.hashCode() : 0);
    }

    public final String toString() {
        return "CallScreenRecordState(isMe=" + this.a + ", meIsAdmin=" + this.b + ", isRecordStateEnabled=" + this.c + ", recordScreenOpponentId=" + this.d + ", isAdminDisableScreenRecord=" + this.e + ", opponentInfo=" + this.f + ")";
    }
}
