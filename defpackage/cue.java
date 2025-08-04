package defpackage;

/* loaded from: classes.dex */
public final class cue extends ju3 {
    public static final cue a = new cue();

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        mvf mvfVar = (mvf) hu3Var.get(mvf.b);
        if (mvfVar == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        mvfVar.a = true;
    }

    @Override // defpackage.ju3
    public final boolean isDispatchNeeded(hu3 hu3Var) {
        return false;
    }

    @Override // defpackage.ju3
    public final ju3 limitedParallelism(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.ju3
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
