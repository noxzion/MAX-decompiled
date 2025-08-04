package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qw2 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ rw2 Y;
    public int Z;
    public rw2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw2(rw2 rw2Var, Continuation continuation) {
        super(continuation);
        this.Y = rw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, 0, this);
    }
}
