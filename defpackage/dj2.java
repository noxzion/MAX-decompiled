package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dj2 extends er3 {
    public ui2 X;
    public Iterator Y;
    public /* synthetic */ Object Z;
    public fj2 o;
    public final /* synthetic */ fj2 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj2(fj2 fj2Var, Continuation continuation) {
        super(continuation);
        this.w0 = fj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.g(null, this);
    }
}
