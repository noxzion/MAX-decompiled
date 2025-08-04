package defpackage;

/* loaded from: classes2.dex */
public final class odd implements q8b {
    public final n06 a;

    public odd(n06 n06Var) {
        this.a = n06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof odd) {
            return hhd.f(this.a, ((odd) obj).a);
        }
        return false;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 16) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 16;
    }

    public final int hashCode() {
        n06 n06Var = this.a;
        return Integer.hashCode(-2147483632) + ((n06Var == null ? 0 : n06Var.hashCode()) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return -2147483632;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (pg7Var instanceof odd) {
            return new i9b(((odd) pg7Var).a);
        }
        return null;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "ShortLinkInputItem(state=" + this.a + ", viewType=-2147483632)";
    }
}
