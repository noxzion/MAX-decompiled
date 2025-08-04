package defpackage;

/* loaded from: classes.dex */
public final class uh1 extends wh1 {
    public final mge C;
    public final Integer D;

    public uh1(mge mgeVar, Integer num) {
        this.C = mgeVar;
        this.D = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh1)) {
            return false;
        }
        uh1 uh1Var = (uh1) obj;
        uh1Var.getClass();
        return hhd.f(this.C, uh1Var.C) && hhd.f(this.D, uh1Var.D);
    }

    public final int hashCode() {
        int iE = c3d.e(fh1.a.hashCode() * 31, 31, this.C);
        Integer num = this.D;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ShowSnackbar(priority=" + fh1.a + ", textSource=" + this.C + ", icon=" + this.D + ")";
    }
}
