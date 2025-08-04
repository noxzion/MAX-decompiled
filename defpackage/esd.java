package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class esd implements oz3 {
    public final oz3 a;
    public long b;
    public Uri c;
    public Map o;

    public esd(oz3 oz3Var) {
        oz3Var.getClass();
        this.a = oz3Var;
        this.c = Uri.EMPTY;
        this.o = Collections.emptyMap();
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) {
        this.c = xz3Var.a;
        this.o = Collections.emptyMap();
        oz3 oz3Var = this.a;
        long jN = oz3Var.N(xz3Var);
        Uri uri = oz3Var.getUri();
        uri.getClass();
        this.c = uri;
        this.o = oz3Var.a();
        return jN;
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
        bqeVar.getClass();
        this.a.O(bqeVar);
    }

    @Override // defpackage.oz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.oz3
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += i3;
        }
        return i3;
    }
}
