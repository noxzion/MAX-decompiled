package defpackage;

/* loaded from: classes.dex */
public final class dq implements pg7 {
    public final bq a;
    public final Boolean b;

    public dq(bq bqVar, Boolean bool) {
        this.a = bqVar;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq)) {
            return false;
        }
        dq dqVar = (dq) obj;
        return this.a == dqVar.a && hhd.f(this.b, dqVar.b);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return getItemId() == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a.ordinal();
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        dq dqVar = pg7Var instanceof dq ? (dq) pg7Var : null;
        if (dqVar == null) {
            return null;
        }
        Boolean bool = this.b;
        Boolean bool2 = dqVar.b;
        if (hhd.f(bool, bool2)) {
            return null;
        }
        return new cq(bool2);
    }

    public final String toString() {
        return "AppearanceModeItem(mode=" + this.a + ", isSelected=" + this.b + ")";
    }
}
