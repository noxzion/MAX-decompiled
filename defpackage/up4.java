package defpackage;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes.dex */
public final class up4 implements oz3 {
    public static final up4 a = new up4();

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) throws IOException {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
    }

    @Override // defpackage.oz3
    public final void close() {
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return null;
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
