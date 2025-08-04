package defpackage;

import java.nio.channels.AsynchronousFileChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uf5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AtomicBoolean Y;
    public final /* synthetic */ ag5 Z;
    public final /* synthetic */ AsynchronousFileChannel w0;
    public final /* synthetic */ AtomicReference x0;
    public final /* synthetic */ d5b y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf5(AtomicBoolean atomicBoolean, ag5 ag5Var, AsynchronousFileChannel asynchronousFileChannel, AtomicReference atomicReference, d5b d5bVar, Continuation continuation) {
        super(2, continuation);
        this.Y = atomicBoolean;
        this.Z = ag5Var;
        this.w0 = asynchronousFileChannel;
        this.x0 = atomicReference;
        this.y0 = d5bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uf5) n((fle) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uf5 uf5Var = new uf5(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
        uf5Var.X = obj;
        return uf5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        fle fleVar = (fle) this.X;
        boolean z = this.Y.get();
        jue jueVar = jue.a;
        if (!z) {
            return jueVar;
        }
        ag5 ag5Var = this.Z;
        xs7.E(ag5Var.q, ag5Var.p, null, new tf5(ag5Var, fleVar, this.w0, this.Y, this.x0, this.y0, null), 2);
        return jueVar;
    }
}
