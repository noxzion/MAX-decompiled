package defpackage;

import java.nio.channels.AsynchronousFileChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tf5 extends l5e implements i26 {
    public final /* synthetic */ AtomicReference A0;
    public final /* synthetic */ d5b B0;
    public Object X;
    public long Y;
    public int Z;
    public final /* synthetic */ ag5 w0;
    public final /* synthetic */ fle x0;
    public final /* synthetic */ AsynchronousFileChannel y0;
    public final /* synthetic */ AtomicBoolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf5(ag5 ag5Var, fle fleVar, AsynchronousFileChannel asynchronousFileChannel, AtomicBoolean atomicBoolean, AtomicReference atomicReference, d5b d5bVar, Continuation continuation) {
        super(2, continuation);
        this.w0 = ag5Var;
        this.x0 = fleVar;
        this.y0 = asynchronousFileChannel;
        this.z0 = atomicBoolean;
        this.A0 = atomicReference;
        this.B0 = d5bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tf5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tf5(this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0123 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.o(java.lang.Object):java.lang.Object");
    }
}
