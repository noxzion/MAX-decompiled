package defpackage;

/* loaded from: classes.dex */
public final class fz6 extends dz6 {
    public static final fz6 o = new fz6(1, 0, 1);

    @Override // defpackage.dz6
    public final boolean equals(Object obj) {
        if (obj instanceof fz6) {
            if (!isEmpty() || !((fz6) obj).isEmpty()) {
                fz6 fz6Var = (fz6) obj;
                if (this.a == fz6Var.a) {
                    if (this.b == fz6Var.b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.dz6
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.b + (this.a * 31);
    }

    @Override // defpackage.dz6
    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // defpackage.dz6
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
