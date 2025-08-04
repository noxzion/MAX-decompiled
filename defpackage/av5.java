package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class av5 extends er3 {
    public boolean X;
    public cv5 Y;
    public /* synthetic */ Object Z;
    public boolean o;
    public final /* synthetic */ cv5 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av5(cv5 cv5Var, Continuation continuation) {
        super(continuation);
        this.w0 = cv5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(null, null, false, false, this);
    }
}
