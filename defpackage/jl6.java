package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class jl6 implements Closeable {
    public static final Logger X = Logger.getLogger(vk6.class.getName());
    public final il6 a;
    public final mk6 b;
    public final at0 c;
    public final boolean o;

    public jl6(at0 at0Var, boolean z) {
        this.c = at0Var;
        this.o = z;
        il6 il6Var = new il6(at0Var);
        this.a = il6Var;
        this.b = new mk6(il6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x027a, code lost:
    
        throw new java.io.IOException(defpackage.wn6.h(r6, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(boolean r17, defpackage.na1 r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl6.a(boolean, na1):boolean");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.c.close();
    }

    public final void d(na1 na1Var) throws IOException {
        if (this.o) {
            if (!a(true, na1Var)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        uu0 uu0Var = vk6.a;
        uu0 uu0VarE = this.c.e(uu0Var.c.length);
        Level level = Level.FINE;
        Logger logger = X;
        if (logger.isLoggable(level)) {
            logger.fine(nze.h("<< CONNECTION " + uu0VarE.d(), new Object[0]));
        }
        if (!uu0Var.equals(uu0VarE)) {
            throw new IOException("Expected a connection header but was ".concat(uu0VarE.j()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0131, code lost:
    
        if (r16 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0133, code lost:
    
        r5.j(defpackage.nze.b, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.na1 r18, int r19, int r20, int r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl6.g(na1, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        throw new java.io.IOException(defpackage.wn6.h(r7, "Header index too large "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m(int r6, int r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl6.m(int, int, int, int):java.util.List");
    }

    public final void n(na1 na1Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.c.readByte();
            byte[] bArr = nze.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            at0 at0Var = this.c;
            at0Var.readInt();
            at0Var.readByte();
            byte[] bArr2 = nze.a;
            na1Var.getClass();
            i -= 5;
        }
        List listM = m(wx3.v(i, i2, i4), i4, i2, i3);
        ((gl6) na1Var.c).getClass();
        if (i3 != 0 && (i3 & 1) == 0) {
            gl6 gl6Var = (gl6) na1Var.c;
            gl6Var.y0.c(new dl6(gl6Var.o + '[' + i3 + "] onHeaders", gl6Var, i3, listM, z), 0L);
            return;
        }
        synchronized (((gl6) na1Var.c)) {
            nl6 nl6VarG = ((gl6) na1Var.c).g(i3);
            if (nl6VarG != null) {
                nl6VarG.j(nze.u(listM), z);
                return;
            }
            gl6 gl6Var2 = (gl6) na1Var.c;
            if (gl6Var2.Z) {
                return;
            }
            if (i3 <= gl6Var2.X) {
                return;
            }
            if (i3 % 2 == gl6Var2.Y % 2) {
                return;
            }
            nl6 nl6Var = new nl6(i3, (gl6) na1Var.c, false, z, nze.u(listM));
            gl6 gl6Var3 = (gl6) na1Var.c;
            gl6Var3.X = i3;
            gl6Var3.c.put(Integer.valueOf(i3), nl6Var);
            ((gl6) na1Var.c).w0.f().c(new zk6(((gl6) na1Var.c).o + '[' + i3 + "] onStream", nl6Var, na1Var), 0L);
        }
    }

    public final void o(na1 na1Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            byte b = this.c.readByte();
            byte[] bArr = nze.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.c.readInt() & Integer.MAX_VALUE;
        List listM = m(wx3.v(i - 4, i2, i4), i4, i2, i3);
        gl6 gl6Var = (gl6) na1Var.c;
        synchronized (gl6Var) {
            if (gl6Var.P0.contains(Integer.valueOf(i5))) {
                gl6Var.U(i5, 2);
                return;
            }
            gl6Var.P0.add(Integer.valueOf(i5));
            gl6Var.y0.c(new dl6(gl6Var.o + '[' + i5 + "] onRequest", gl6Var, i5, listM), 0L);
        }
    }
}
