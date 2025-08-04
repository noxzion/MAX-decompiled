package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j7b extends er3 {
    public int X;
    public of9 Y;
    public final /* synthetic */ of9 Z;
    public /* synthetic */ Object o;
    public rj5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7b(of9 of9Var, Continuation continuation) {
        super(continuation);
        this.Z = of9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
