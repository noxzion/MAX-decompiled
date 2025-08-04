package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ThreadContextKt;

/* loaded from: classes.dex */
public abstract class mi4 extends sde {
    public int resumeMode;

    public mi4(int i) {
        super(0L, oee.g);
        this.resumeMode = i;
    }

    public abstract void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th);

    public abstract Continuation getDelegate$kotlinx_coroutines_core();

    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object obj) {
        r73 r73Var = obj instanceof r73 ? (r73) obj : null;
        if (r73Var != null) {
            return r73Var.a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(Object obj) {
        return obj;
    }

    public final void handleFatalException$kotlinx_coroutines_core(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            jjd.d(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        gwf.x(getDelegate$kotlinx_coroutines_core().getContext(), new uu3("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object kccVar = jue.a;
        xde xdeVar = this.taskContext;
        try {
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) getDelegate$kotlinx_coroutines_core();
            Continuation<T> continuation = dispatchedContinuation.continuation;
            Object obj = dispatchedContinuation.countOrElement;
            hu3 context = continuation.getContext();
            Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, obj);
            eue eueVarL = objUpdateThreadContext != ThreadContextKt.NO_THREAD_ELEMENTS ? xie.L(continuation, context, objUpdateThreadContext) : null;
            try {
                hu3 context2 = continuation.getContext();
                Object objTakeState$kotlinx_coroutines_core = takeState$kotlinx_coroutines_core();
                Throwable exceptionalResult$kotlinx_coroutines_core = getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
                g37 g37Var = (exceptionalResult$kotlinx_coroutines_core == null && ete.I(this.resumeMode)) ? (g37) context2.get(xhd.c) : null;
                if (g37Var != null && !g37Var.isActive()) {
                    CancellationException cancellationException = g37Var.getCancellationException();
                    cancelCompletedResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core, cancellationException);
                    continuation.resumeWith(new kcc(cancellationException));
                } else if (exceptionalResult$kotlinx_coroutines_core != null) {
                    continuation.resumeWith(new kcc(exceptionalResult$kotlinx_coroutines_core));
                } else {
                    continuation.resumeWith(getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core));
                }
                if (eueVarL == null || eueVarL.H()) {
                    ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
                }
                try {
                    xdeVar.getClass();
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                handleFatalException$kotlinx_coroutines_core(null, mcc.a(kccVar));
            } catch (Throwable th2) {
                if (eueVarL == null || eueVarL.H()) {
                    ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                xdeVar.getClass();
            } catch (Throwable th4) {
                kccVar = new kcc(th4);
            }
            handleFatalException$kotlinx_coroutines_core(th3, mcc.a(kccVar));
        }
    }

    public abstract Object takeState$kotlinx_coroutines_core();
}
