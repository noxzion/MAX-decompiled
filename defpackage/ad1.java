package defpackage;

/* loaded from: classes.dex */
public final class ad1 implements pg7 {
    public final boolean X;
    public final boolean Y;
    public final long Z;
    public final le1 a;
    public final String b;
    public final String c;
    public final boolean o;
    public final Integer w0;
    public final long x0;

    public ad1(le1 le1Var, String str, String str2, boolean z, boolean z2, boolean z3, long j, Integer num) {
        this.a = le1Var;
        this.b = str;
        this.c = str2;
        this.o = z;
        this.X = z2;
        this.Y = z3;
        this.Z = j;
        this.w0 = num;
        this.x0 = le1Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad1)) {
            return false;
        }
        ad1 ad1Var = (ad1) obj;
        return hhd.f(this.a, ad1Var.a) && hhd.f(this.b, ad1Var.b) && hhd.f(this.c, ad1Var.c) && this.o == ad1Var.o && this.X == ad1Var.X && this.Y == ad1Var.Y && this.Z == ad1Var.Z && hhd.f(this.w0, ad1Var.w0);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.x0 == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.x0;
    }

    public final int hashCode() {
        int iM = sxe.m(th2.f(th2.f(th2.f(me4.d(me4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.o), 31, this.X), 31, this.Y), 31, this.Z);
        Integer num = this.w0;
        return iM + (num == null ? 0 : num.hashCode());
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        ad1 ad1Var = (ad1) ((pg7) obj);
        lg7 lg7VarC = hwf.c();
        String str = this.b;
        String str2 = ad1Var.b;
        if (!hhd.f(str, str2)) {
            lg7VarC.add(new xc1(str2));
        }
        Integer num = this.w0;
        Integer num2 = ad1Var.w0;
        if (!hhd.f(num, num2)) {
            lg7VarC.add(new vc1(num2));
        }
        String str3 = this.c;
        String str4 = ad1Var.c;
        boolean zF = hhd.f(str3, str4);
        le1 le1Var = this.a;
        le1 le1Var2 = ad1Var.a;
        if (!zF || !hhd.f(le1Var, le1Var2) || !hhd.f(str, str2)) {
            lg7VarC.add(new uc1(le1Var2, str2, str4));
        }
        boolean z = this.o;
        boolean z2 = ad1Var.o;
        if (z != z2 || !hhd.f(le1Var, le1Var2)) {
            lg7VarC.add(new wc1(le1Var2, z2));
        }
        boolean z3 = this.Y;
        boolean z4 = ad1Var.Y;
        if (z3 != z4) {
            lg7VarC.add(new yc1(z4));
        }
        return hwf.a(lg7VarC);
    }

    public final String toString() {
        return "CallOpponentInfoState(opponentId=" + this.a + ", userName=" + this.b + ", avatar=" + this.c + ", hasMoreAction=" + this.o + ", isAdmin=" + this.X + ", isRaiseHand=" + this.Y + ", isRaiseHandTime=" + this.Z + ", description=" + this.w0 + ")";
    }
}
