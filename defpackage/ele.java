package defpackage;

import javax.net.ssl.SSLEngine;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ele extends er3 {
    public Object X;
    public Object Y;
    public SSLEngine Z;
    public Object o;
    public fle w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ fle y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ele(fle fleVar, Continuation continuation) {
        super(continuation);
        this.y0 = fleVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return this.y0.b(null, this);
    }
}
