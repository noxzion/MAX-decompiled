package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zo8 extends er3 {
    public List X;
    public boolean Y;
    public /* synthetic */ Object Z;
    public ap8 o;
    public final /* synthetic */ ap8 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo8(ap8 ap8Var, Continuation continuation) {
        super(continuation);
        this.w0 = ap8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(false, null, this);
    }
}
