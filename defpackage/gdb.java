package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gdb extends er3 {
    public int X;
    public h42 Y;
    public Object Z;
    public /* synthetic */ Object o;
    public final /* synthetic */ h42 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdb(h42 h42Var, Continuation continuation) {
        super(continuation);
        this.w0 = h42Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.w0.a(null, this);
    }
}
