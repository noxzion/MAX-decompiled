package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ss0 extends er3 {
    public final /* synthetic */ us0 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss0(us0 us0Var, Continuation continuation) {
        super(continuation);
        this.X = us0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        Object objC = us0.C(this.X, this);
        return objC == pu3.a ? objC : new m12(objC);
    }
}
