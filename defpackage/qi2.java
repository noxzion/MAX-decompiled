package defpackage;

/* loaded from: classes2.dex */
public final class qi2 implements q8b {
    public final String a;
    public final mge b;
    public final r33 c;
    public final int o;

    public qi2(String str, hge hgeVar, r33 r33Var, int i) {
        this.a = str;
        this.b = hgeVar;
        this.c = r33Var;
        this.o = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi2)) {
            return false;
        }
        qi2 qi2Var = (qi2) obj;
        return hhd.f(this.a, qi2Var.a) && hhd.f(this.b, qi2Var.b) && hhd.f(this.c, qi2Var.c) && this.o == qi2Var.o;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 131072) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 131072;
    }

    public final int hashCode() {
        String str = this.a;
        int iE = c3d.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        r33 r33Var = this.c;
        return Integer.hashCode(this.o) + ((iE + (r33Var != null ? r33Var.a.hashCode() : 0)) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 131072;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if (pg7Var instanceof qi2) {
            return new f9b(((qi2) pg7Var).c);
        }
        return null;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "ChatNameItem(text=" + this.a + ", hintText=" + this.b + ", errorText=" + this.c + ", limitCharacters=" + this.o + ")";
    }
}
