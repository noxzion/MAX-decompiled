package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ku8 extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ iu8 Z;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku8(iu8 iu8Var, Continuation continuation) {
        super(continuation);
        this.Z = iu8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
