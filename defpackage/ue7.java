package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ue7 extends er3 {
    public int X;
    public final /* synthetic */ ve7 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue7(ve7 ve7Var, Continuation continuation) {
        super(continuation);
        this.Y = ve7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
