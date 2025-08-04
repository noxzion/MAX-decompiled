package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f3a extends er3 {
    public vo8 X;
    public wy Y;
    public boolean Z;
    public l3a o;
    public boolean w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ l3a y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3a(l3a l3aVar, Continuation continuation) {
        super(continuation);
        this.y0 = l3aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return this.y0.d(null, false, null, false, this);
    }
}
