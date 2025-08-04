package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l58 implements qz3 {
    public final qz3 a;
    public r74 b;

    public l58(Context context, Uri uri) {
        this.a = new h64(context);
        G(new yz3(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 0, null));
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) {
        long jG = this.a.G(yz3Var);
        this.b = new r74(this, yz3Var.f, jG != -1 ? yz3Var.f + jG : jG);
        return jG;
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        this.a.H(cqeVar);
    }

    @Override // defpackage.qz3
    public final void close() {
        this.b = null;
        try {
            this.a.close();
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
