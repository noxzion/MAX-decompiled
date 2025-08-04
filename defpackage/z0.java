package defpackage;

/* loaded from: classes.dex */
public final class z0 implements Runnable {
    public final k1 a;
    public final ch7 b;

    public z0(k1 k1Var, ch7 ch7Var) {
        this.a = k1Var;
        this.b = ch7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        if (k1.Y.l(this.a, this, k1.h(this.b))) {
            k1.e(this.a, false);
        }
    }
}
