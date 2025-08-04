package defpackage;

/* loaded from: classes.dex */
public final class a13 implements AutoCloseable, ou3 {
    public final hu3 a;

    public a13(hu3 hu3Var) {
        this.a = hu3Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        lp.d(this.a);
    }

    @Override // defpackage.ou3
    public final hu3 getCoroutineContext() {
        return this.a;
    }
}
