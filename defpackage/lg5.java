package defpackage;

import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lg5 extends er3 {
    public int A0;
    public InputStream X;
    public Closeable Y;
    public OutputStream Z;
    public Closeable o;
    public byte[] w0;
    public long x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ zl3 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg5(zl3 zl3Var, Continuation continuation) {
        super(continuation);
        this.z0 = zl3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.h(null, null, this);
    }
}
