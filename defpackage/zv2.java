package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zv2 extends er3 {
    public Set X;
    public long Y;
    public int Z;
    public aw2 o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ aw2 x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv2(aw2 aw2Var, Continuation continuation) {
        super(continuation);
        this.x0 = aw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.v(0L, null, 0, this);
    }
}
