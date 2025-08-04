package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f72 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ n72 Y;
    public int Z;
    public AtomicLong o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f72(n72 n72Var, Continuation continuation) {
        super(continuation);
        this.Y = n72Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.h(null, null, this);
    }
}
