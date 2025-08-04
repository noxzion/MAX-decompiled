package defpackage;

import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class oq5 extends er3 {
    public int A0;
    public ep5 X;
    public Set Y;
    public zb9 Z;
    public rq5 o;
    public bs w0;
    public Iterator x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ rq5 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq5(rq5 rq5Var, Continuation continuation) {
        super(continuation);
        this.z0 = rq5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return rq5.q(this.z0, null, this);
    }
}
