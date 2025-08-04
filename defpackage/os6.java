package defpackage;

/* loaded from: classes2.dex */
public final class os6 extends n1 implements bs9 {
    public final double a;

    public os6(double d) {
        this.a = d;
    }

    @Override // defpackage.uze
    public final String a() {
        double d = this.a;
        return (Double.isNaN(d) || Double.isInfinite(d)) ? "null" : Double.toString(d);
    }

    @Override // defpackage.uze
    public final int e() {
        return 4;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uze)) {
            return false;
        }
        uze uzeVar = (uze) obj;
        int iE = ((n1) uzeVar).e();
        if (iE == 0) {
            throw null;
        }
        if (iE == 4) {
            return this.a == uzeVar.l().a;
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.a);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // defpackage.n1, defpackage.uze
    public final os6 l() {
        return this;
    }

    public final String toString() {
        return Double.toString(this.a);
    }

    @Override // defpackage.n1
    /* renamed from: v */
    public final os6 l() {
        return this;
    }
}
