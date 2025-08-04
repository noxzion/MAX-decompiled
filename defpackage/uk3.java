package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uk3 extends er3 {
    public List X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ wk3 Z;
    public wk3 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(wk3 wk3Var, Continuation continuation) {
        super(continuation);
        this.Z = wk3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return wk3.d(this.Z, this);
    }
}
