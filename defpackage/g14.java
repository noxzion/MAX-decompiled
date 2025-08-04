package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g14 extends er3 {
    public d14 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ m14 Z;
    public m14 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(m14 m14Var, Continuation continuation) {
        super(continuation);
        this.Z = m14Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
