package defpackage;

/* loaded from: classes2.dex */
public final class jdf implements x84 {
    public final /* synthetic */ kdf a;

    public jdf(kdf kdfVar) {
        this.a = kdfVar;
    }

    @Override // defpackage.x84
    public final void onResume(nc7 nc7Var) {
        udd.q("kdf", "onResume, owner=" + nc7Var + ", isAppVisible=" + this.a.k + ", isScreenOn=" + this.a.l);
    }

    @Override // defpackage.x84
    public final void onStart(nc7 nc7Var) {
        udd.q("kdf", "onStart, owner=" + nc7Var + ", isAppVisible=" + this.a.k + ", isScreenOn=" + this.a.l);
        if (this.a.k) {
            return;
        }
        this.a.k = true;
        if (this.a.l) {
            this.a.b();
        }
    }

    @Override // defpackage.x84
    public final void onStop(nc7 nc7Var) {
        udd.q("kdf", "onStop, owner=" + nc7Var + ", isAppVisible=" + this.a.k + ", isScreenOn=" + this.a.l);
        if (this.a.k) {
            this.a.k = false;
            this.a.a();
        }
    }
}
