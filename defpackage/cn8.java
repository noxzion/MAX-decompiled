package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cn8 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ gn8 Y;
    public int Z;
    public gn8 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn8(gn8 gn8Var, Continuation continuation) {
        super(continuation);
        this.Y = gn8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
