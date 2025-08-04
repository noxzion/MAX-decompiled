package defpackage;

import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vy9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AtomicBoolean Y;
    public final /* synthetic */ Handler Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy9(AtomicBoolean atomicBoolean, Handler handler, Continuation continuation) {
        super(2, continuation);
        this.Y = atomicBoolean;
        this.Z = handler;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vy9) n((gk) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vy9 vy9Var = new vy9(this.Y, this.Z, continuation);
        vy9Var.X = obj;
        return vy9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        gk gkVar = (gk) this.X;
        boolean z = this.Y.get();
        jue jueVar = jue.a;
        if (!z) {
            return jueVar;
        }
        d4b d4bVarA = gp0.A();
        gkVar.initCause((Throwable) d4bVarA.c);
        udd.S("ANR", "detect " + gkVar, gkVar);
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Y, "ANR-ThreadDump", d4bVarA.toString(), null);
        }
        y0f.a.c().a(null, gkVar);
        if (this.Y.compareAndSet(true, false)) {
            this.Z.postAtFrontOfQueue(new eq6(20, this.Y));
        }
        return jueVar;
    }
}
