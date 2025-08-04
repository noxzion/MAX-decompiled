package defpackage;

/* loaded from: classes.dex */
public final class ro1 implements ou3 {
    public final r7e a;

    public ro1(t97 t97Var, t97 t97Var2) {
        this.a = new r7e(new qo1(t97Var, t97Var2, 0));
    }

    @Override // defpackage.ou3
    public final hu3 getCoroutineContext() {
        return (hu3) this.a.getValue();
    }
}
