package defpackage;

import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class z57 extends nle {
    public static final int w0;
    public static final int x0;
    public static final int y0;
    public static final bzc z0;
    public final int X;
    public final bzc Y;
    public final char Z;
    public final transient d22 a;
    public final transient qu0 b;
    public final int c;
    public final int o;

    static {
        int iB = 0;
        for (int i : hr1.w(4)) {
            if (i == 0) {
                throw null;
            }
            iB |= wn6.b(i);
        }
        w0 = iB;
        int i2 = 0;
        for (g67 g67Var : g67.values()) {
            if (g67Var.a) {
                i2 |= g67Var.b;
            }
        }
        x0 = i2;
        int i3 = 0;
        for (a67 a67Var : a67.values()) {
            if (a67Var.a) {
                i3 |= a67Var.b;
            }
        }
        y0 = i3;
        z0 = z94.a;
    }

    public z57() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = new d22((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.b = new qu0((((int) jCurrentTimeMillis2) + ((int) (jCurrentTimeMillis2 >>> 32))) | 1);
        this.c = w0;
        this.o = x0;
        this.X = y0;
        this.Y = z0;
        this.Z = '\"';
    }

    public tn6 a(Object obj, boolean z) {
        return new tn6(i(), obj, z);
    }

    public b67 b(Writer writer, tn6 tn6Var) {
        evf evfVar = new evf(tn6Var, this.X, writer, this.Z);
        bzc bzcVar = this.Y;
        if (bzcVar != z0) {
            evfVar.Z = bzcVar;
        }
        return evfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.i67 c(java.io.InputStream r26, defpackage.tn6 r27) throws java.io.CharConversionException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z57.c(java.io.InputStream, tn6):i67");
    }

    public i67 d(Reader reader, tn6 tn6Var) {
        int i = this.c;
        d22 d22Var = this.a;
        return new r0c(tn6Var, this.o, reader, new d22(d22Var, i, d22Var.c, (c22) d22Var.b.get()));
    }

    public i67 e(char[] cArr, int i, int i2, tn6 tn6Var, boolean z) {
        int i3 = this.c;
        d22 d22Var = this.a;
        c22 c22Var = (c22) d22Var.b.get();
        return new r0c(tn6Var, this.o, new d22(d22Var, i3, d22Var.c, c22Var), cArr, i, i + i2, z);
    }

    public final InputStream f(InputStream inputStream, tn6 tn6Var) {
        return inputStream;
    }

    public final Reader g(Reader reader, tn6 tn6Var) {
        return reader;
    }

    public final Writer h(Writer writer, tn6 tn6Var) {
        return writer;
    }

    public hs0 i() {
        SoftReference softReference;
        if (!wn6.a(4, this.c)) {
            return new hs0();
        }
        ThreadLocal threadLocal = is0.b;
        SoftReference softReference2 = (SoftReference) threadLocal.get();
        hs0 hs0Var = softReference2 == null ? null : (hs0) softReference2.get();
        if (hs0Var == null) {
            hs0Var = new hs0();
            s5c s5cVar = is0.a;
            if (s5cVar != null) {
                ReferenceQueue referenceQueue = (ReferenceQueue) s5cVar.c;
                softReference = new SoftReference(hs0Var, referenceQueue);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) s5cVar.b;
                concurrentHashMap.put(softReference, Boolean.TRUE);
                while (true) {
                    SoftReference softReference3 = (SoftReference) referenceQueue.poll();
                    if (softReference3 == null) {
                        break;
                    }
                    concurrentHashMap.remove(softReference3);
                }
            } else {
                softReference = new SoftReference(hs0Var);
            }
            threadLocal.set(softReference);
        }
        return hs0Var;
    }

    public boolean j() {
        return true;
    }

    public b67 k(Writer writer) {
        tn6 tn6VarA = a(writer, false);
        return b(h(writer, tn6VarA), tn6VarA);
    }

    public i67 l(InputStream inputStream) {
        tn6 tn6VarA = a(inputStream, false);
        return c(f(inputStream, tn6VarA), tn6VarA);
    }

    public i67 m(Reader reader) {
        tn6 tn6VarA = a(reader, false);
        return d(g(reader, tn6VarA), tn6VarA);
    }

    public i67 n(String str) {
        int length = str.length();
        if (length > 32768 || !j()) {
            return m(new StringReader(str));
        }
        tn6 tn6VarA = a(str, true);
        if (tn6VarA.f != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        char[] cArrA = tn6VarA.d.a(0, length);
        tn6VarA.f = cArrA;
        str.getChars(0, length, cArrA, 0);
        return e(cArrA, 0, length, tn6VarA, true);
    }
}
