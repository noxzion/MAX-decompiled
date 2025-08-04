package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;

/* loaded from: classes.dex */
public final class eue extends ScopeCoroutine {
    public final ThreadLocal a;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public eue(hu3 hu3Var, Continuation continuation) {
        fue fueVar = fue.a;
        super(hu3Var.get(fueVar) == null ? hu3Var.plus(fueVar) : hu3Var, continuation);
        this.a = new ThreadLocal();
        if (continuation.getContext().get(cqc.c) instanceof ju3) {
            return;
        }
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(hu3Var, null);
        ThreadContextKt.restoreThreadContext(hu3Var, objUpdateThreadContext);
        I(hu3Var, objUpdateThreadContext);
    }

    public final boolean H() {
        boolean z = this.threadLocalIsSet && this.a.get() == null;
        this.a.remove();
        return !z;
    }

    public final void I(hu3 hu3Var, Object obj) {
        this.threadLocalIsSet = true;
        this.a.set(new wia(hu3Var, obj));
    }

    @Override // kotlinx.coroutines.internal.ScopeCoroutine, defpackage.i47
    public final void afterResume(Object obj) {
        if (this.threadLocalIsSet) {
            wia wiaVar = (wia) this.a.get();
            if (wiaVar != null) {
                ThreadContextKt.restoreThreadContext((hu3) wiaVar.a, wiaVar.b);
            }
            this.a.remove();
        }
        Object objG = ct0.G(obj);
        Continuation<T> continuation = this.uCont;
        hu3 context = continuation.getContext();
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, null);
        eue eueVarL = objUpdateThreadContext != ThreadContextKt.NO_THREAD_ELEMENTS ? xie.L(continuation, context, objUpdateThreadContext) : null;
        try {
            this.uCont.resumeWith(objG);
        } finally {
            if (eueVarL == null || eueVarL.H()) {
                ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }
}
