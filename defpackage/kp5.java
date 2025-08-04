package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kp5 extends er3 {
    public or2 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ lp5 Z;
    public lp5 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp5(lp5 lp5Var, Continuation continuation) {
        super(continuation);
        this.Z = lp5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return lp5.a(this.Z, this);
    }
}
