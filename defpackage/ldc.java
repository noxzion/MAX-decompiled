package defpackage;

import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ldc extends er3 {
    public int A0;
    public Collection X;
    public Object Y;
    public s72 Z;
    public udc o;
    public Iterator w0;
    public int x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ udc z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldc(udc udcVar, Continuation continuation) {
        super(continuation);
        this.z0 = udcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return udc.f(this.z0, null, null, this);
    }
}
