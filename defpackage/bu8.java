package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bu8 extends er3 {
    public int A0;
    public Object X;
    public Object Y;
    public Long Z;
    public Object o;
    public boolean w0;
    public boolean x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ nu8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu8(nu8 nu8Var, Continuation continuation) {
        super(continuation);
        this.z0 = nu8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return nu8.q(this.z0, null, null, false, this);
    }
}
