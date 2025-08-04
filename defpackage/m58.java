package defpackage;

import android.net.Uri;
import java.io.Closeable;

/* loaded from: classes2.dex */
public final class m58 implements e75, Closeable {
    public final e75 a;
    public final l58 b;
    public final Uri c;

    public m58(e75 e75Var, l58 l58Var) {
        this.a = e75Var;
        this.b = l58Var;
        Uri uri = l58Var.a.getUri();
        if (uri == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.c = uri;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.a.S(i75Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        release();
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.a.d(j, j2);
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) {
        return this.a.g(g75Var, le4Var);
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        return this.a.n(g75Var);
    }

    @Override // defpackage.e75
    public final void release() {
        this.a.release();
        this.b.close();
    }
}
