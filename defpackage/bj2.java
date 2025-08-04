package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bj2 extends er3 {
    public Set X;
    public ui2 Y;
    public ui2 Z;
    public fj2 o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ fj2 x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(fj2 fj2Var, Continuation continuation) {
        super(continuation);
        this.x0 = fj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.e(null, null, null, null, this);
    }
}
