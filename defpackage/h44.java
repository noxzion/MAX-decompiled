package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class h44 {
    public long a;
    public final h50 b;
    public final j12 c;
    public final /* synthetic */ i44 d;

    public h44(i44 i44Var, h50 h50Var, j12 j12Var, long j) {
        this.d = i44Var;
        this.b = h50Var;
        this.a = j;
        this.c = j12Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        oyb.d(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
