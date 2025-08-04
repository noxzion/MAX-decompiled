package defpackage;

/* loaded from: classes2.dex */
public final class ve4 implements q8b {
    public final String a;
    public final mge b;
    public final int c;

    public ve4(String str, hge hgeVar, int i) {
        this.a = str;
        this.b = hgeVar;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve4)) {
            return false;
        }
        ve4 ve4Var = (ve4) obj;
        return hhd.f(this.a, ve4Var.a) && hhd.f(this.b, ve4Var.b) && this.c == ve4Var.c;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 4) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 4;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.c) + c3d.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 4;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DescriptionItem(text=");
        sb.append(this.a);
        sb.append(", hint=");
        sb.append(this.b);
        sb.append(", limitCharacters=");
        return wn6.j(sb, this.c, ")");
    }
}
