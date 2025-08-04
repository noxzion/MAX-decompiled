package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z49 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ m18 Y;
    public int Z;
    public m18 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z49(m18 m18Var, Continuation continuation) {
        super(continuation);
        this.Y = m18Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.d(this);
    }
}
