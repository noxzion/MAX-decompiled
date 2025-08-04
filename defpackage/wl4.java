package defpackage;

/* loaded from: classes.dex */
public final class wl4 implements hu3 {
    public final /* synthetic */ hu3 a;
    public final Throwable b;

    public wl4(hu3 hu3Var, Throwable th) {
        this.a = hu3Var;
        this.b = th;
    }

    @Override // defpackage.hu3
    public final Object fold(Object obj, i26 i26Var) {
        return this.a.fold(obj, i26Var);
    }

    @Override // defpackage.hu3
    public final fu3 get(gu3 gu3Var) {
        return this.a.get(gu3Var);
    }

    @Override // defpackage.hu3
    public final hu3 minusKey(gu3 gu3Var) {
        return this.a.minusKey(gu3Var);
    }

    @Override // defpackage.hu3
    public final hu3 plus(hu3 hu3Var) {
        return this.a.plus(hu3Var);
    }
}
