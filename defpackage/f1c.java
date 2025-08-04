package defpackage;

import java.io.Closeable;
import java.io.InputStream;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f1c implements Closeable {
    public final /* synthetic */ int a = 0;
    public final at0 b;
    public final long c;
    public final Object o;

    public f1c(wr0 wr0Var, lg8 lg8Var, long j) {
        this.b = wr0Var;
        this.o = lg8Var;
        this.c = j;
    }

    public final at0 S() {
        switch (this.a) {
        }
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #1 {all -> 0x0054, blocks: (B:3:0x0004, B:5:0x000b, B:10:0x002a, B:12:0x0034, B:18:0x003f, B:22:0x0048, B:21:0x0046), top: B:33:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String U() {
        /*
            r9 = this;
            at0 r0 = r9.S()
            lg8 r9 = r9.o()     // Catch: java.lang.Throwable -> L54
            r1 = 0
            if (r9 == 0) goto L46
            java.nio.charset.Charset r2 = defpackage.e22.a     // Catch: java.lang.Throwable -> L54
            java.lang.String[] r9 = r9.c     // Catch: java.lang.Throwable -> L54
            fz6 r3 = new fz6     // Catch: java.lang.Throwable -> L54
            int r4 = r9.length     // Catch: java.lang.Throwable -> L54
            r5 = 1
            int r4 = r4 - r5
            r6 = 0
            r3.<init>(r6, r4, r5)     // Catch: java.lang.Throwable -> L54
            r4 = 2
            dz6 r3 = defpackage.gwf.Q(r3, r4)     // Catch: java.lang.Throwable -> L54
            int r4 = r3.a     // Catch: java.lang.Throwable -> L54
            int r6 = r3.b     // Catch: java.lang.Throwable -> L54
            int r3 = r3.c     // Catch: java.lang.Throwable -> L54
            if (r3 < 0) goto L28
            if (r4 > r6) goto L3c
            goto L2a
        L28:
            if (r4 < r6) goto L3c
        L2a:
            r7 = r9[r4]     // Catch: java.lang.Throwable -> L54
            java.lang.String r8 = "charset"
            boolean r7 = defpackage.p0e.M(r7, r8, r5)     // Catch: java.lang.Throwable -> L54
            if (r7 == 0) goto L38
            int r4 = r4 + r5
            r9 = r9[r4]     // Catch: java.lang.Throwable -> L54
            goto L3d
        L38:
            if (r4 == r6) goto L3c
            int r4 = r4 + r3
            goto L2a
        L3c:
            r9 = r1
        L3d:
            if (r9 == 0) goto L43
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r9)     // Catch: java.lang.IllegalArgumentException -> L43 java.lang.Throwable -> L54
        L43:
            if (r2 == 0) goto L46
            goto L48
        L46:
            java.nio.charset.Charset r2 = defpackage.e22.a     // Catch: java.lang.Throwable -> L54
        L48:
            java.nio.charset.Charset r9 = defpackage.nze.r(r0, r2)     // Catch: java.lang.Throwable -> L54
            java.lang.String r9 = r0.O(r9)     // Catch: java.lang.Throwable -> L54
            defpackage.urd.l(r0, r1)
            return r9
        L54:
            r9 = move-exception
            throw r9     // Catch: java.lang.Throwable -> L56
        L56:
            r1 = move-exception
            defpackage.urd.l(r0, r9)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1c.U():java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        nze.c(S());
    }

    public final InputStream m() {
        return S().l0();
    }

    public final long n() {
        switch (this.a) {
        }
        return this.c;
    }

    public final lg8 o() {
        Object obj = this.o;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = lg8.d;
                try {
                    return oyb.A(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (lg8) obj;
        }
    }

    public f1c(String str, long j, v0c v0cVar) {
        this.o = str;
        this.c = j;
        this.b = v0cVar;
    }
}
