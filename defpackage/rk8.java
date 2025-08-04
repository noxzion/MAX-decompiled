package defpackage;

import java.io.Serializable;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rk8 extends er3 {
    public Object X;
    public Serializable Y;
    public int Z;
    public Object o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ cl8 x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk8(cl8 cl8Var, Continuation continuation) {
        super(continuation);
        this.x0 = cl8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.u(null, null, false, this);
    }
}
