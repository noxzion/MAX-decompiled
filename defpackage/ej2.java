package defpackage;

import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ej2 extends er3 {
    public /* synthetic */ Object A0;
    public final /* synthetic */ fj2 B0;
    public int C0;
    public pj5 X;
    public Collection Y;
    public Iterator Z;
    public fj2 o;
    public Object w0;
    public si2 x0;
    public fj2 y0;
    public long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej2(fj2 fj2Var, Continuation continuation) {
        super(continuation);
        this.B0 = fj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.A0 = obj;
        this.C0 |= Integer.MIN_VALUE;
        return this.B0.h(null, null, this);
    }
}
