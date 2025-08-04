package defpackage;

import java.nio.channels.AsynchronousFileChannel;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xf5 extends er3 {
    public fle X;
    public xve Y;
    public AsynchronousFileChannel Z;
    public ag5 o;
    public i26 w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ ag5 y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf5(ag5 ag5Var, Continuation continuation) {
        super(continuation);
        this.y0 = ag5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return ag5.a(this.y0, null, null, null, null, this);
    }
}
