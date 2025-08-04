package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ve2 extends er3 {
    public int A0;
    public List X;
    public mc9 Y;
    public Object Z;
    public gf2 o;
    public long w0;
    public boolean x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ gf2 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve2(gf2 gf2Var, Continuation continuation) {
        super(continuation);
        this.z0 = gf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.B(0L, false, this);
    }
}
