package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u86 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ v86 Y;
    public int Z;
    public v86 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u86(v86 v86Var, Continuation continuation) {
        super(continuation);
        this.Y = v86Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(0L, null, 0L, null, this);
    }
}
