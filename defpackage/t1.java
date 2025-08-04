package defpackage;

/* loaded from: classes2.dex */
public abstract class t1 implements t67 {
    public abstract void a(String str);

    @Override // defpackage.t67
    public void c0() {
        a("null");
    }

    public final void d(double d) {
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            a(Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric value to be finite but was " + d);
        }
    }
}
