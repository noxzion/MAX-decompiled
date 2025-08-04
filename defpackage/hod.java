package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hod implements Continuation, qu3 {
    public final Continuation a;
    public final hu3 b;

    public hod(hu3 hu3Var, Continuation continuation) {
        this.a = continuation;
        this.b = hu3Var;
    }

    @Override // defpackage.qu3
    public final qu3 getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof qu3) {
            return (qu3) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final hu3 getContext() {
        return this.b;
    }

    @Override // defpackage.qu3
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
