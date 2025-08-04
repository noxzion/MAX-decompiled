package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class te7 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ef7 Y;
    public int Z;
    public rj5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te7(ef7 ef7Var, Continuation continuation) {
        super(continuation);
        this.Y = ef7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.g(null, null, this);
    }
}
