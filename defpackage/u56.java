package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u56 extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ v56 Z;
    public /* synthetic */ Object o;
    public o46 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u56(v56 v56Var, Continuation continuation) {
        super(continuation);
        this.Z = v56Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
