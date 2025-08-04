package defpackage;

import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lke extends er3 {
    public ByteBuffer X;
    public cle Y;
    public /* synthetic */ Object Z;
    public cle o;
    public final /* synthetic */ cle w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lke(cle cleVar, Continuation continuation) {
        super(continuation);
        this.w0 = cleVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(null, this);
    }
}
