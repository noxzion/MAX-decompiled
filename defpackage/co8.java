package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class co8 extends er3 {
    public j63 X;
    public List Y;
    public /* synthetic */ Object Z;
    public do8 o;
    public final /* synthetic */ do8 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co8(do8 do8Var, Continuation continuation) {
        super(continuation);
        this.w0 = do8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(null, null, this);
    }
}
