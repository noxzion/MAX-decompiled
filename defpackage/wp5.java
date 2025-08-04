package defpackage;

/* loaded from: classes.dex */
public final class wp5 implements pg7 {
    public final mge a;
    public final boolean b;
    public final int c;

    public /* synthetic */ wp5(lge lgeVar, boolean z) {
        this(lgeVar, z, 20);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp5)) {
            return false;
        }
        wp5 wp5Var = (wp5) obj;
        return hhd.f(this.a, wp5Var.a) && this.b == wp5Var.b && this.c == wp5Var.c;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return Long.MAX_VALUE;
    }

    public final int hashCode() {
        mge mgeVar = this.a;
        return Integer.hashCode(this.c) + th2.f((mgeVar == null ? 0 : mgeVar.hashCode()) * 31, 31, this.b);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FolderEditNameInputItem(defaultValue=");
        sb.append(this.a);
        sb.append(", isEnabled=");
        sb.append(this.b);
        sb.append(", nameLengthLimit=");
        return wn6.j(sb, this.c, ")");
    }

    public wp5(mge mgeVar, boolean z, int i) {
        this.a = mgeVar;
        this.b = z;
        this.c = i;
    }
}
