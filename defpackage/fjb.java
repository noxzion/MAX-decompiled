package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fjb extends er3 {
    public final /* synthetic */ hjb X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjb(hjb hjbVar, Continuation continuation) {
        super(continuation);
        this.X = hjbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return hjb.b(this.X, null, null, this);
    }
}
