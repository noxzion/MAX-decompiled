package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zca extends er3 {
    public Object X;
    public Iterator Y;
    public /* synthetic */ Object Z;
    public dda o;
    public final /* synthetic */ dda w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zca(dda ddaVar, Continuation continuation) {
        super(continuation);
        this.w0 = ddaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.g(null, 0L, null, null, null, null, false, this);
    }
}
