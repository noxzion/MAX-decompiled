package defpackage;

/* loaded from: classes2.dex */
public final class th5 implements q8b {
    public final String a;
    public final r33 b;

    public th5(String str, r33 r33Var) {
        this.a = str;
        this.b = r33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof th5)) {
            return false;
        }
        th5 th5Var = (th5) obj;
        return hhd.f(this.a, th5Var.a) && hhd.f(this.b, th5Var.b);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 1) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 1;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        r33 r33Var = this.b;
        return iHashCode + (r33Var != null ? r33Var.a.hashCode() : 0);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (pg7Var instanceof th5) {
            return new g9b(((th5) pg7Var).b);
        }
        return null;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "FirstNameItem(text=" + this.a + ", errorText=" + this.b + ")";
    }
}
