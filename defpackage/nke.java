package defpackage;

import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nke extends er3 {
    public ByteBuffer X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cle Z;
    public cle o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nke(cle cleVar, Continuation continuation) {
        super(continuation);
        this.Z = cleVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
