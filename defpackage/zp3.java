package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface zp3 {
    static long a(zp3 zp3Var) {
        byte[] bArr = (byte[]) ((z54) zp3Var).b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
