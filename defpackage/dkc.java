package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dkc extends er3 {
    public tr6 X;
    public boolean Y;
    public boolean Z;
    public ikc o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ ikc x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkc(ikc ikcVar, Continuation continuation) {
        super(continuation);
        this.x0 = ikcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return ikc.a(this.x0, null, false, false, this);
    }
}
