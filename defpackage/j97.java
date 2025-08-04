package defpackage;

/* loaded from: classes2.dex */
public final class j97 implements q8b {
    public final String a;
    public final r33 b;

    public j97(String str, r33 r33Var) {
        this.a = str;
        this.b = r33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j97)) {
            return false;
        }
        j97 j97Var = (j97) obj;
        return hhd.f(this.a, j97Var.a) && hhd.f(this.b, j97Var.b);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 2) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 2;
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
        return 2;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (pg7Var instanceof j97) {
            return new h9b(((j97) pg7Var).b);
        }
        return null;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "LastNameItem(text=" + this.a + ", errorText=" + this.b + ")";
    }
}
