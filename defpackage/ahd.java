package defpackage;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public abstract class ahd implements i1e, j24 {
    public boolean A0;
    public final p1e[] Y;
    public final sda a;
    public int w0;
    public m24 x0;
    public SubtitleDecoderException y0;
    public boolean z0;
    public final Object b = new Object();
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque o = new ArrayDeque();
    public final m24[] X = new n1e[2];
    public int Z = 2;

    public ahd() {
        p1e[] p1eVarArr = new p1e[2];
        int i = 0;
        while (true) {
            if (i >= this.Z) {
                break;
            }
            this.X[i] = new n1e(1);
            i++;
        }
        this.Y = p1eVarArr;
        this.w0 = 2;
        for (int i2 = 0; i2 < this.w0; i2++) {
            this.Y[i2] = new cy1(this, 2);
        }
        sda sdaVar = new sda(1, this);
        this.a = sdaVar;
        sdaVar.start();
        int i3 = this.Z;
        m24[] m24VarArr = this.X;
        swb.h(i3 == m24VarArr.length);
        for (m24 m24Var : m24VarArr) {
            m24Var.x(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
        }
    }

    @Override // defpackage.i1e
    public final void a(long j) {
    }

    public abstract g1e b(int i, byte[] bArr, boolean z);

    @Override // defpackage.j24
    public final p1e c() {
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.y0;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                if (this.o.isEmpty()) {
                    return null;
                }
                return (p1e) this.o.removeFirst();
            } finally {
            }
        }
    }

    public final SubtitleDecoderException d(m24 m24Var, p1e p1eVar, boolean z) {
        n1e n1eVar = (n1e) m24Var;
        try {
            ByteBuffer byteBuffer = n1eVar.o;
            byteBuffer.getClass();
            p1eVar.w(n1eVar.Y, b(byteBuffer.limit(), byteBuffer.array(), z), n1eVar.y0);
            p1eVar.b &= Integer.MAX_VALUE;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    @Override // defpackage.j24
    public final Object e() {
        m24 m24Var;
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.y0;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                swb.h(this.x0 == null);
                int i = this.Z;
                if (i == 0) {
                    m24Var = null;
                } else {
                    m24[] m24VarArr = this.X;
                    int i2 = i - 1;
                    this.Z = i2;
                    m24Var = m24VarArr[i2];
                }
                this.x0 = m24Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m24Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.b
            monitor-enter(r0)
        L3:
            boolean r1 = r8.A0     // Catch: java.lang.Throwable -> L20
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L23
            java.util.ArrayDeque r1 = r8.c     // Catch: java.lang.Throwable -> L20
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto L17
            int r1 = r8.w0     // Catch: java.lang.Throwable -> L20
            if (r1 <= 0) goto L17
            r1 = r3
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 != 0) goto L23
            java.lang.Object r1 = r8.b     // Catch: java.lang.Throwable -> L20
            r1.wait()     // Catch: java.lang.Throwable -> L20
            goto L3
        L20:
            r8 = move-exception
            goto La6
        L23:
            boolean r1 = r8.A0     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L29
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            return r2
        L29:
            java.util.ArrayDeque r1 = r8.c     // Catch: java.lang.Throwable -> L20
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L20
            m24 r1 = (defpackage.m24) r1     // Catch: java.lang.Throwable -> L20
            p1e[] r4 = r8.Y     // Catch: java.lang.Throwable -> L20
            int r5 = r8.w0     // Catch: java.lang.Throwable -> L20
            int r5 = r5 - r3
            r8.w0 = r5     // Catch: java.lang.Throwable -> L20
            r4 = r4[r5]     // Catch: java.lang.Throwable -> L20
            boolean r5 = r8.z0     // Catch: java.lang.Throwable -> L20
            r8.z0 = r2     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            r0 = 4
            boolean r6 = r1.f(r0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == 0) goto L4c
            r4.a(r0)
            goto L79
        L4c:
            boolean r0 = r1.f(r7)
            if (r0 == 0) goto L55
            r4.a(r7)
        L55:
            com.google.android.exoplayer2.text.SubtitleDecoderException r0 = r8.d(r1, r4, r5)     // Catch: java.lang.OutOfMemoryError -> L5a java.lang.RuntimeException -> L64
            goto L6d
        L5a:
            r0 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r5 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r6 = "Unexpected decode error"
            r5.<init>(r6, r0)
        L62:
            r0 = r5
            goto L6d
        L64:
            r0 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r5 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r6 = "Unexpected decode error"
            r5.<init>(r6, r0)
            goto L62
        L6d:
            if (r0 == 0) goto L79
            java.lang.Object r5 = r8.b
            monitor-enter(r5)
            r8.y0 = r0     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            return r2
        L76:
            r8 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r8
        L79:
            java.lang.Object r2 = r8.b
            monitor-enter(r2)
            boolean r0 = r8.z0     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L86
            r4.v()     // Catch: java.lang.Throwable -> L84
            goto L95
        L84:
            r8 = move-exception
            goto La4
        L86:
            boolean r0 = r4.f(r7)     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L90
            r4.v()     // Catch: java.lang.Throwable -> L84
            goto L95
        L90:
            java.util.ArrayDeque r0 = r8.o     // Catch: java.lang.Throwable -> L84
            r0.addLast(r4)     // Catch: java.lang.Throwable -> L84
        L95:
            r1.v()     // Catch: java.lang.Throwable -> L84
            int r0 = r8.Z     // Catch: java.lang.Throwable -> L84
            int r4 = r0 + 1
            r8.Z = r4     // Catch: java.lang.Throwable -> L84
            m24[] r8 = r8.X     // Catch: java.lang.Throwable -> L84
            r8[r0] = r1     // Catch: java.lang.Throwable -> L84
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L84
            return r3
        La4:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L84
            throw r8
        La6:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ahd.f():boolean");
    }

    @Override // defpackage.j24
    public final void flush() {
        synchronized (this.b) {
            try {
                this.z0 = true;
                m24 m24Var = this.x0;
                if (m24Var != null) {
                    m24Var.v();
                    int i = this.Z;
                    this.Z = i + 1;
                    this.X[i] = m24Var;
                    this.x0 = null;
                }
                while (!this.c.isEmpty()) {
                    m24 m24Var2 = (m24) this.c.removeFirst();
                    m24Var2.v();
                    int i2 = this.Z;
                    this.Z = i2 + 1;
                    this.X[i2] = m24Var2;
                }
                while (!this.o.isEmpty()) {
                    ((p1e) this.o.removeFirst()).v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.j24
    public final void l(n1e n1eVar) {
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.y0;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                swb.e(n1eVar == this.x0);
                this.c.addLast(n1eVar);
                if (!this.c.isEmpty() && this.w0 > 0) {
                    this.b.notify();
                }
                this.x0 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.j24
    public final void release() throws InterruptedException {
        synchronized (this.b) {
            this.A0 = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
