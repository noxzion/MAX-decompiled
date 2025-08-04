package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class er3 extends bh0 {
    public final hu3 b;
    public transient Continuation c;

    public er3(hu3 hu3Var, Continuation continuation) {
        super(continuation);
        this.b = hu3Var;
    }

    @Override // kotlin.coroutines.Continuation
    public hu3 getContext() {
        return this.b;
    }

    @Override // defpackage.bh0
    public void p() {
        Continuation continuation = this.c;
        if (continuation != null && continuation != this) {
            ((fr3) getContext().get(cqc.c)).releaseInterceptedContinuation(continuation);
        }
        this.c = q73.b;
    }

    public er3(Continuation continuation) {
        this(continuation != null ? continuation.getContext() : null, continuation);
    }
}
