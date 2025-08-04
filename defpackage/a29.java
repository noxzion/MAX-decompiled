package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a29 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ b29 Y;
    public int Z;
    public boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a29(b29 b29Var, Continuation continuation) {
        super(continuation);
        this.Y = b29Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.c(0L, 0L, 0L, false, 0, null, this);
    }
}
