package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uk8 extends er3 {
    public i22 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cl8 Z;
    public Object o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk8(cl8 cl8Var, Continuation continuation) {
        super(continuation);
        this.Z = cl8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return cl8.r(this.Z, null, this);
    }
}
