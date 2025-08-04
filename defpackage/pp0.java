package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pp0 extends er3 {
    public mr2 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ qp0 Z;
    public qp0 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp0(qp0 qp0Var, Continuation continuation) {
        super(continuation);
        this.Z = qp0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return qp0.a(this.Z, this);
    }
}
