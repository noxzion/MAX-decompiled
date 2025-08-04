package defpackage;

/* loaded from: classes.dex */
public final class vh1 extends wh1 {
    public final mge C;
    public final s16 D;

    public vh1(jge jgeVar, k61 k61Var) {
        this.C = jgeVar;
        this.D = k61Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh1)) {
            return false;
        }
        vh1 vh1Var = (vh1) obj;
        vh1Var.getClass();
        return hhd.f(this.C, vh1Var.C) && hhd.f(this.D, vh1Var.D);
    }

    public final int hashCode() {
        return this.D.hashCode() + c3d.e(fh1.b.hashCode() * 31, 31, this.C);
    }

    public final String toString() {
        return "ShowTimerSnackbar(priority=" + fh1.b + ", textSource=" + this.C + ", action=" + this.D + ")";
    }
}
