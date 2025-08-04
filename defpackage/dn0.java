package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dn0 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ en0 Y;
    public int Z;
    public en0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn0(en0 en0Var, Continuation continuation) {
        super(continuation);
        this.Y = en0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.b(null, this);
    }
}
