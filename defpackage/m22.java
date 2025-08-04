package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m22 extends er3 {
    public int A0;
    public Comparable X;
    public Object Y;
    public List Z;
    public n22 o;
    public lg7 w0;
    public boolean x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ n22 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m22(n22 n22Var, Continuation continuation) {
        super(continuation);
        this.z0 = n22Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.a(0L, null, this);
    }
}
