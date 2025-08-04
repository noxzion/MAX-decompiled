package defpackage;

import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qxd extends er3 {
    public Collection X;
    public Iterator Y;
    public xtd Z;
    public sxd o;
    public Collection w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ sxd y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(sxd sxdVar, Continuation continuation) {
        super(continuation);
        this.y0 = sxdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return this.y0.t(null, this);
    }
}
