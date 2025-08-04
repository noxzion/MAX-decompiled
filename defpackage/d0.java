package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ThreadContextKt;

/* loaded from: classes.dex */
public abstract class d0 extends i47 implements Continuation, ou3 {
    private final hu3 context;

    public d0(hu3 hu3Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            initParentJob((g37) hu3Var.get(xhd.c));
        }
        this.context = hu3Var.plus(this);
    }

    public static /* synthetic */ void getContext$annotations() {
    }

    @Override // defpackage.i47
    public String cancellationExceptionMessage() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final hu3 getContext() {
        return this.context;
    }

    @Override // defpackage.ou3
    public hu3 getCoroutineContext() {
        return this.context;
    }

    @Override // defpackage.i47
    public final void handleOnCompletionException$kotlinx_coroutines_core(Throwable th) {
        gwf.x(this.context, th);
    }

    @Override // defpackage.i47, defpackage.g37
    public boolean isActive() {
        return super.isActive();
    }

    @Override // defpackage.i47
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core();
    }

    public void onCancelled(Throwable th, boolean z) {
    }

    public void onCompleted(Object obj) {
    }

    @Override // defpackage.i47
    public final void onCompletionInternal(Object obj) {
        if (!(obj instanceof r73)) {
            onCompleted(obj);
        } else {
            r73 r73Var = (r73) obj;
            onCancelled(r73Var.a, r73.b.get(r73Var) != 0);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object objMakeCompletingOnce$kotlinx_coroutines_core = makeCompletingOnce$kotlinx_coroutines_core(ct0.L(obj, null));
        if (objMakeCompletingOnce$kotlinx_coroutines_core == j47.b) {
            return;
        }
        afterResume(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    public final <R> void start(ru3 ru3Var, R r, i26 i26Var) {
        Object objInvoke;
        int iOrdinal = ru3Var.ordinal();
        if (iOrdinal == 0) {
            vx3.K(i26Var, r, this);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                urd.y(urd.p(i26Var, r, this)).resumeWith(jue.a);
                return;
            }
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                hu3 context = getContext();
                Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context, null);
                try {
                    a06.C(this);
                    if (i26Var instanceof bh0) {
                        ete.g(2, i26Var);
                        objInvoke = i26Var.invoke(r, this);
                    } else {
                        objInvoke = urd.T(i26Var, r, this);
                    }
                    ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
                    if (objInvoke != pu3.a) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    ThreadContextKt.restoreThreadContext(context, objUpdateThreadContext);
                    throw th;
                }
            } catch (Throwable th2) {
                resumeWith(new kcc(th2));
            }
        }
    }
}
