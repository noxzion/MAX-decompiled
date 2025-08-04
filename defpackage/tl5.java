package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tl5 extends er3 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ bk5 Z;
    public bk5 o;
    public Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl5(bk5 bk5Var, Continuation continuation) {
        super(continuation);
        this.Z = bk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
