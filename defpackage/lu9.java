package defpackage;

/* loaded from: classes.dex */
public final class lu9 extends ms9 implements dlc {
    public final Object a;

    public lu9(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.q3e
    public final Object get() {
        return this.a;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        lv9 lv9Var = new lv9(bw9Var, this.a);
        bw9Var.d(lv9Var);
        lv9Var.run();
    }
}
