package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tb2 extends er3 {
    public String X;
    public v00 Y;
    public /* synthetic */ Object Z;
    public zb2 o;
    public final /* synthetic */ zb2 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb2(zb2 zb2Var, Continuation continuation) {
        super(continuation);
        this.w0 = zb2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.s(null, null, this);
    }
}
