package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wa9 extends er3 {
    public vo8 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xa9 Z;
    public xa9 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa9(xa9 xa9Var, Continuation continuation) {
        super(continuation);
        this.Z = xa9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(this);
    }
}
