package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yx8 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zz8 Y;
    public int Z;
    public String o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx8(zz8 zz8Var, Continuation continuation) {
        super(continuation);
        this.Y = zz8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.w(0L, null, 0L, false, this);
    }
}
