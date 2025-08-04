package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jg2 extends er3 {
    public k68 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ah2 Z;
    public ah2 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg2(ah2 ah2Var, Continuation continuation) {
        super(continuation);
        this.Z = ah2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return ah2.s(this.Z, 0, null, this);
    }
}
