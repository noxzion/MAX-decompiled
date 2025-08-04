package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface yp3 {
    static long a(yp3 yp3Var) {
        byte[] bArr = (byte[]) ((y54) yp3Var).b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
