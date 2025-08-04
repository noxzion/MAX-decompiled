package defpackage;

import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class qm0 implements j1e, k24 {
    public final sda a;
    public final Object b;
    public final ArrayDeque c;
    public final ArrayDeque d;
    public final n24[] e;
    public final o24[] f;
    public int g;
    public int h;
    public n24 i;
    public DecoderException j;
    public boolean k;
    public boolean l;
    public long m;
    public final /* synthetic */ int n;
    public final Object o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qm0(u1e u1eVar) {
        this(new o1e[2], new q1e[2]);
        this.n = 1;
        int i = this.g;
        n24[] n24VarArr = this.e;
        oyb.k(i == n24VarArr.length);
        for (n24 n24Var : n24VarArr) {
            n24Var.x(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
        }
        this.o = u1eVar;
    }

    @Override // defpackage.j1e
    public void a(long j) {
    }

    @Override // defpackage.k24
    public final void b(long j) {
        synchronized (this.b) {
            try {
                oyb.k(this.g == this.e.length || this.k);
                this.m = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.k24
    public final Object e() {
        n24 n24Var;
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                oyb.k(this.i == null);
                int i = this.g;
                if (i == 0) {
                    n24Var = null;
                } else {
                    n24[] n24VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    n24Var = n24VarArr[i2];
                }
                this.i = n24Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n24Var;
    }

    public final n24 f() {
        switch (this.n) {
            case 0:
                return new n24(1);
            default:
                return new o1e(1);
        }
    }

    @Override // defpackage.k24
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                n24 n24Var = this.i;
                if (n24Var != null) {
                    n24Var.v();
                    int i = this.g;
                    this.g = i + 1;
                    this.e[i] = n24Var;
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    n24 n24Var2 = (n24) this.c.removeFirst();
                    n24Var2.v();
                    int i2 = this.g;
                    this.g = i2 + 1;
                    this.e[i2] = n24Var2;
                }
                while (!this.d.isEmpty()) {
                    ((o24) this.d.removeFirst()).w();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final o24 g() {
        switch (this.n) {
            case 0:
                return new pm0(this);
            default:
                return new dy1(this);
        }
    }

    public final DecoderException h(Throwable th) {
        switch (this.n) {
            case 0:
                return new ImageDecoderException("Unexpected decode error", th);
            default:
                return new SubtitleDecoderException("Unexpected decode error", th);
        }
    }

    public final DecoderException i(n24 n24Var, o24 o24Var, boolean z) {
        switch (this.n) {
            case 0:
                pm0 pm0Var = (pm0) o24Var;
                try {
                    ByteBuffer byteBuffer = n24Var.X;
                    byteBuffer.getClass();
                    oyb.k(byteBuffer.hasArray());
                    oyb.d(byteBuffer.arrayOffset() == 0);
                    ak0 ak0Var = (ak0) this.o;
                    byte[] bArrArray = byteBuffer.array();
                    int iRemaining = byteBuffer.remaining();
                    ak0Var.getClass();
                    pm0Var.X = ak0.b(iRemaining, bArrArray);
                    pm0Var.c = n24Var.Z;
                    return null;
                } catch (ImageDecoderException e) {
                    return e;
                }
            default:
                o1e o1eVar = (o1e) n24Var;
                q1e q1eVar = (q1e) o24Var;
                try {
                    ByteBuffer byteBuffer2 = o1eVar.X;
                    byteBuffer2.getClass();
                    byte[] bArrArray2 = byteBuffer2.array();
                    int iLimit = byteBuffer2.limit();
                    u1e u1eVar = (u1e) this.o;
                    if (z) {
                        u1eVar.reset();
                    }
                    h1e h1eVarC = u1eVar.C(0, bArrArray2, iLimit);
                    long j = o1eVar.Z;
                    long j2 = o1eVar.z0;
                    q1eVar.c = j;
                    q1eVar.X = h1eVarC;
                    if (j2 != Long.MAX_VALUE) {
                        j = j2;
                    }
                    q1eVar.Y = j;
                    q1eVar.o = false;
                    return null;
                } catch (SubtitleDecoderException e2) {
                    return e2;
                }
        }
    }

    public final boolean j() {
        boolean z;
        DecoderException decoderExceptionH;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.h > 0) {
                        break;
                    }
                    this.b.wait();
                } finally {
                }
            }
            if (this.l) {
                return false;
            }
            n24 n24Var = (n24) this.c.removeFirst();
            o24[] o24VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            o24 o24Var = o24VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (n24Var.f(4)) {
                o24Var.a(4);
            } else {
                o24Var.c = n24Var.Z;
                if (n24Var.f(134217728)) {
                    o24Var.a(134217728);
                }
                long j = n24Var.Z;
                synchronized (this.b) {
                    long j2 = this.m;
                    z = j2 == -9223372036854775807L || j >= j2;
                }
                if (!z) {
                    o24Var.o = true;
                }
                try {
                    decoderExceptionH = i(n24Var, o24Var, z2);
                } catch (OutOfMemoryError e) {
                    decoderExceptionH = h(e);
                } catch (RuntimeException e2) {
                    decoderExceptionH = h(e2);
                }
                if (decoderExceptionH != null) {
                    synchronized (this.b) {
                        this.j = decoderExceptionH;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k || o24Var.o) {
                        o24Var.w();
                    } else {
                        this.d.addLast(o24Var);
                    }
                    n24Var.v();
                    int i2 = this.g;
                    this.g = i2 + 1;
                    this.e[i2] = n24Var;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // defpackage.k24
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final o24 c() {
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (o24) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.k24
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void d(n24 n24Var) {
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                oyb.d(n24Var == this.i);
                this.c.addLast(n24Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(o24 o24Var) {
        synchronized (this.b) {
            o24Var.v();
            int i = this.h;
            this.h = i + 1;
            this.f[i] = o24Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    @Override // defpackage.k24
    public final void release() throws InterruptedException {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public qm0(n24[] n24VarArr, o24[] o24VarArr) {
        this.b = new Object();
        this.m = -9223372036854775807L;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = n24VarArr;
        this.g = n24VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = o24VarArr;
        this.h = o24VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        sda sdaVar = new sda(2, this);
        this.a = sdaVar;
        sdaVar.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qm0(ak0 ak0Var) {
        this(new n24[1], new pm0[1]);
        this.n = 0;
        this.o = ak0Var;
    }
}
