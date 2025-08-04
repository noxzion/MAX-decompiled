package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qn1 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ rn1 Y;
    public int Z;
    public d5b o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn1(rn1 rn1Var, Continuation continuation) {
        super(continuation);
        this.Y = rn1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.h(null, this);
    }
}
