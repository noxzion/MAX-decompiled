package defpackage;

import java.io.IOException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes.dex */
public final class n15 {
    public cc4 a;
    public ga0 b;
    public int c;
    public int d;
    public int e;
    public qgc f;
    public final d1c g;
    public final ca h;
    public final y0c i;
    public final j06 j;

    public n15(d1c d1cVar, ca caVar, y0c y0cVar) {
        j06 j06Var = j06.o;
        this.g = d1cVar;
        this.h = caVar;
        this.i = y0cVar;
        this.j = j06Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x02ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.c1c a(int r16, int r17, int r18, int r19, boolean r20, boolean r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 919
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n15.a(int, int, int, int, boolean, boolean):c1c");
    }

    public final void b(IOException iOException) {
        this.f = null;
        if ((iOException instanceof StreamResetException) && ((StreamResetException) iOException).a == 8) {
            this.c++;
        } else if (iOException instanceof ConnectionShutdownException) {
            this.d++;
        } else {
            this.e++;
        }
    }
}
