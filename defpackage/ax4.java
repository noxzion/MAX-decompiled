package defpackage;

import android.graphics.ColorSpace;
import java.io.Closeable;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class ax4 implements Closeable {
    public int X;
    public int Y;
    public int Z;
    public final e13 a;
    public final o3e b;
    public lq6 c;
    public int o;
    public int w0;
    public int x0;
    public ColorSpace y0;
    public String z0;

    public ax4(e13 e13Var) {
        this.c = lq6.c;
        this.o = -1;
        this.X = 0;
        this.Y = -1;
        this.Z = -1;
        this.w0 = 1;
        this.x0 = -1;
        if (!e13.n0(e13Var)) {
            throw new IllegalArgumentException();
        }
        this.a = e13Var.clone();
        this.b = null;
    }

    public static boolean U(ax4 ax4Var) {
        return ax4Var.o >= 0 && ax4Var.Y >= 0 && ax4Var.Z >= 0;
    }

    public static ax4 a(ax4 ax4Var) {
        ax4 ax4Var2 = null;
        if (ax4Var != null) {
            o3e o3eVar = ax4Var.b;
            if (o3eVar != null) {
                ax4Var2 = new ax4(o3eVar, ax4Var.x0);
            } else {
                e13 e13VarO = e13.o(ax4Var.a);
                if (e13VarO != null) {
                    try {
                        ax4Var2 = new ax4(e13VarO);
                    } finally {
                        e13.S(e13VarO);
                    }
                }
            }
            if (ax4Var2 != null) {
                ax4Var2.g(ax4Var);
            }
        }
        return ax4Var2;
    }

    public static void d(ax4 ax4Var) {
        if (ax4Var != null) {
            ax4Var.close();
        }
    }

    public static boolean m0(ax4 ax4Var) {
        return ax4Var != null && ax4Var.e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fc A[EDGE_INSN: B:219:0x01fc->B:137:0x01fc BREAK  A[LOOP:2: B:139:0x0204->B:146:0x0217], EDGE_INSN: B:220:0x01fc->B:137:0x01fc BREAK  A[LOOP:2: B:139:0x0204->B:146:0x0217]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fe A[Catch: IOException -> 0x0237, TryCatch #0 {IOException -> 0x0237, blocks: (B:92:0x0171, B:96:0x017a, B:99:0x0183, B:101:0x018c, B:131:0x01ed, B:135:0x01f3, B:150:0x0225, B:153:0x022c, B:156:0x0233, B:138:0x01fe, B:139:0x0204, B:143:0x020c, B:146:0x0217, B:118:0x01c0, B:122:0x01d0, B:126:0x01db, B:128:0x01e3, B:130:0x01e7, B:112:0x01ab), top: B:189:0x0171 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax4.S():void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        e13.S(this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean e0() {
        /*
            r1 = this;
            monitor-enter(r1)
            e13 r0 = r1.a     // Catch: java.lang.Throwable -> L10
            boolean r0 = defpackage.e13.n0(r0)     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            o3e r0 = r1.b     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax4.e0():boolean");
    }

    public final void g(ax4 ax4Var) {
        ax4Var.n0();
        this.c = ax4Var.c;
        ax4Var.n0();
        this.Y = ax4Var.Y;
        ax4Var.n0();
        this.Z = ax4Var.Z;
        ax4Var.n0();
        this.o = ax4Var.o;
        ax4Var.n0();
        this.X = ax4Var.X;
        this.w0 = ax4Var.w0;
        this.x0 = ax4Var.o();
        ax4Var.getClass();
        ax4Var.n0();
        this.y0 = ax4Var.y0;
    }

    public final String m() {
        e13 e13VarO = e13.o(this.a);
        if (e13VarO == null) {
            return "";
        }
        int iMin = Math.min(o(), 10);
        byte[] bArr = new byte[iMin];
        try {
            ((jl8) e13VarO.e0()).S(0, 0, iMin, bArr);
            e13VarO.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i = 0; i < iMin; i++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i])));
            }
            return sb.toString();
        } catch (Throwable th) {
            e13VarO.close();
            throw th;
        }
    }

    public final InputStream n() {
        o3e o3eVar = this.b;
        if (o3eVar != null) {
            return (InputStream) o3eVar.get();
        }
        e13 e13VarO = e13.o(this.a);
        if (e13VarO == null) {
            return null;
        }
        try {
            return new k0b((jl8) e13VarO.e0());
        } finally {
            e13.S(e13VarO);
        }
    }

    public final void n0() {
        if (this.Y < 0 || this.Z < 0) {
            S();
        }
    }

    public final int o() {
        e13 e13Var = this.a;
        if (e13Var == null) {
            return this.x0;
        }
        e13Var.e0();
        return ((jl8) e13Var.e0()).U();
    }

    public ax4(o3e o3eVar, int i) {
        this.c = lq6.c;
        this.o = -1;
        this.X = 0;
        this.Y = -1;
        this.Z = -1;
        this.w0 = 1;
        this.x0 = -1;
        o3eVar.getClass();
        this.a = null;
        this.b = o3eVar;
        this.x0 = i;
    }
}
