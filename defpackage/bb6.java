package defpackage;

import java.io.Serializable;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bb6 extends er3 {
    public String X;
    public Serializable Y;
    public /* synthetic */ Object Z;
    public eb6 o;
    public final /* synthetic */ eb6 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb6(eb6 eb6Var, Continuation continuation) {
        super(continuation);
        this.w0 = eb6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return eb6.a(this.w0, null, this);
    }
}
