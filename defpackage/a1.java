package defpackage;

/* loaded from: classes.dex */
public final class a1 implements Runnable {
    public final l1 a;
    public final ch7 b;

    public a1(l1 l1Var, ch7 ch7Var) {
        this.a = l1Var;
        this.b = ch7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a != this) {
            return;
        }
        if (l1.Y.h(this.a, this, l1.f(this.b))) {
            l1.b(this.a);
        }
    }
}
