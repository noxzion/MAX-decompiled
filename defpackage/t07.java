package defpackage;

/* loaded from: classes.dex */
public final class t07 implements pg7 {
    public final long X;
    public final s07 a;
    public final mge b;
    public final Integer c;
    public final int o = u5a.c;

    public t07(s07 s07Var, hge hgeVar, Integer num) {
        this.a = s07Var;
        this.b = hgeVar;
        this.c = num;
        this.X = s07Var.ordinal();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t07)) {
            return false;
        }
        t07 t07Var = (t07) obj;
        return this.a == t07Var.a && hhd.f(this.b, t07Var.b) && hhd.f(this.c, t07Var.c);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.X == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.X;
    }

    public final int hashCode() {
        int iE = c3d.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return iE + (num == null ? 0 : num.hashCode());
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.o;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "InviteActionListItem(type=" + this.a + ", text=" + this.b + ", icon=" + this.c + ")";
    }
}
