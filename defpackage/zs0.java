package defpackage;

import java.nio.channels.WritableByteChannel;

/* loaded from: classes.dex */
public interface zs0 extends fjd, WritableByteChannel {
    zs0 A(int i);

    zs0 C(int i);

    zs0 E();

    zs0 L(String str);

    zs0 M(uu0 uu0Var);

    zs0 P(long j);

    zs0 b0(int i, byte[] bArr, int i2);

    @Override // defpackage.fjd, java.io.Flushable
    void flush();

    wr0 getBuffer();

    zs0 i0(long j);

    zs0 write(byte[] bArr);

    zs0 x();

    zs0 y(int i);
}
