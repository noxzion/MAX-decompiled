package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v76 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ w76 Y;
    public int Z;
    public w76 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v76(w76 w76Var, Continuation continuation) {
        super(continuation);
        this.Y = w76Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(this);
    }
}
