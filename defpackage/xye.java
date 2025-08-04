package defpackage;

/* loaded from: classes.dex */
public final class xye implements pg7 {
    public final long X;
    public final ep5 a;
    public final wye b;
    public final mge c;
    public final int o;

    public xye(ep5 ep5Var, wye wyeVar, mge mgeVar) {
        String str;
        this.a = ep5Var;
        this.b = wyeVar;
        this.c = mgeVar;
        this.o = wyeVar.ordinal();
        this.X = (wyeVar.hashCode() * 33) + ((ep5Var == null || (str = ep5Var.a) == null) ? 0 : str.hashCode());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xye)) {
            return false;
        }
        xye xyeVar = (xye) obj;
        return hhd.f(this.a, xyeVar.a) && this.b == xyeVar.b && hhd.f(this.c, xyeVar.c);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        if (!(pg7Var instanceof xye)) {
            return false;
        }
        ep5 ep5Var = this.a;
        String str = ep5Var != null ? ep5Var.a : null;
        ep5 ep5Var2 = ((xye) pg7Var).a;
        return hhd.f(str, ep5Var2 != null ? ep5Var2.a : null);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.X;
    }

    public final int hashCode() {
        ep5 ep5Var = this.a;
        int iHashCode = ep5Var == null ? 0 : ep5Var.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // defpackage.pg7
    public final int l() {
        return this.o;
    }

    public final String toString() {
        return "UserFolderListItem(folder=" + this.a + ", type=" + this.b + ", processedTitle=" + this.c + ")";
    }
}
