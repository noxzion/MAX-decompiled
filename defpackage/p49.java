package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p49 extends er3 {
    public List X;
    public Collection Y;
    public Iterator Z;
    public q49 o;
    public pi2 w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ q49 y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p49(q49 q49Var, Continuation continuation) {
        super(continuation);
        this.y0 = q49Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return q49.a(this.y0, null, this);
    }
}
