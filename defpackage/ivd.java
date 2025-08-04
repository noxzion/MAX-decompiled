package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ivd extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ kvd Y;
    public int Z;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ivd(kvd kvdVar, Continuation continuation) {
        super(continuation);
        this.Y = kvdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.b(null, 0L, 0, this);
    }
}
