package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a47 extends zv1 {
    public final i47 Y;

    public a47(i47 i47Var, Continuation continuation) {
        super(1, continuation);
        this.Y = i47Var;
    }

    @Override // defpackage.zv1
    public final Throwable k(i47 i47Var) {
        Throwable thC;
        Object state$kotlinx_coroutines_core = this.Y.getState$kotlinx_coroutines_core();
        return (!(state$kotlinx_coroutines_core instanceof c47) || (thC = ((c47) state$kotlinx_coroutines_core).c()) == null) ? state$kotlinx_coroutines_core instanceof r73 ? ((r73) state$kotlinx_coroutines_core).a : i47Var.getCancellationException() : thC;
    }

    @Override // defpackage.zv1
    public final String t() {
        return "AwaitContinuation";
    }
}
