package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class fsd implements qz3 {
    public final qz3 a;
    public long b;
    public Uri c;

    public fsd(qz3 qz3Var) {
        qz3Var.getClass();
        this.a = qz3Var;
        this.c = Uri.EMPTY;
        Collections.emptyMap();
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) {
        this.c = yz3Var.a;
        Collections.emptyMap();
        qz3 qz3Var = this.a;
        long jG = qz3Var.G(yz3Var);
        Uri uri = qz3Var.getUri();
        uri.getClass();
        this.c = uri;
        qz3Var.a();
        return jG;
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        this.a.H(cqeVar);
    }

    @Override // defpackage.qz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.qz3
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += i3;
        }
        return i3;
    }
}
