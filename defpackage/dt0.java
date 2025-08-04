package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dt0 extends er3 {
    public CharSequence X;
    public Set Y;
    public /* synthetic */ Object Z;
    public Long o;
    public final /* synthetic */ et0 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt0(et0 et0Var, Continuation continuation) {
        super(continuation);
        this.w0 = et0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(null, null, null, null, this);
    }
}
