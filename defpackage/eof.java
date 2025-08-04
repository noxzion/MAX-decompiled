package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class eof extends er3 {
    public wnf X;
    public aof Y;
    public xyd Z;
    public kof o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ kof x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eof(kof kofVar, Continuation continuation) {
        super(continuation);
        this.x0 = kofVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.i(null, false, this);
    }
}
