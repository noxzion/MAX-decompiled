package defpackage;

/* loaded from: classes.dex */
public final class ck6 implements pg7 {
    public final String a;
    public final Boolean b;

    public ck6(String str, Boolean bool) {
        this.a = str;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck6)) {
            return false;
        }
        ck6 ck6Var = (ck6) obj;
        return hhd.f(this.a, ck6Var.a) && hhd.f(this.b, ck6Var.b);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return getItemId() == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a.hashCode();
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
        ck6 ck6Var = pg7Var instanceof ck6 ? (ck6) pg7Var : null;
        if (ck6Var == null) {
            return null;
        }
        Boolean bool = this.b;
        Boolean bool2 = ck6Var.b;
        if (hhd.f(bool, bool2)) {
            return null;
        }
        return new bk6(bool2);
    }

    public final String toString() {
        return "HostItem(host=" + this.a + ", isSelected=" + this.b + ")";
    }
}
