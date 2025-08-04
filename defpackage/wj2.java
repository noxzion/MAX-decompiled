package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wj2 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ dk2 Y;
    public int Z;
    public AtomicLong o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj2(dk2 dk2Var, Continuation continuation) {
        super(continuation);
        this.Y = dk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.c(null, null, this);
    }
}
