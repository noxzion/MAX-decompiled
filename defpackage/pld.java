package defpackage;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class pld implements i50 {
    public int b;
    public float c;
    public float d;
    public g50 e;
    public g50 f;
    public g50 g;
    public g50 h;
    public boolean i;
    public old j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // defpackage.i50
    public final ByteBuffer a() {
        old oldVar = this.j;
        if (oldVar != null) {
            int i = oldVar.n;
            int i2 = oldVar.c;
            int i3 = i * i2 * 2;
            if (i3 > 0) {
                if (this.k.capacity() < i3) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                int iMin = Math.min(shortBuffer.remaining() / i2, oldVar.n);
                int i4 = iMin * i2;
                shortBuffer.put(oldVar.m, 0, i4);
                int i5 = oldVar.n - iMin;
                oldVar.n = i5;
                short[] sArr = oldVar.m;
                System.arraycopy(sArr, i4, sArr, 0, i5 * i2);
                this.o += i3;
                this.k.limit(i3);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = i50.a;
        return byteBuffer;
    }

    @Override // defpackage.i50
    public final void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            old oldVar = this.j;
            oldVar.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = oldVar.c;
            int i2 = iRemaining2 / i;
            short[] sArrC = oldVar.c(oldVar.k, oldVar.l, i2);
            oldVar.k = sArrC;
            shortBufferAsShortBuffer.get(sArrC, oldVar.l * i, ((i2 * i) * 2) / 2);
            oldVar.l += i2;
            oldVar.g();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.i50
    public final void c() {
        old oldVar = this.j;
        if (oldVar != null) {
            int i = oldVar.l;
            float f = oldVar.d;
            float f2 = oldVar.e;
            int i2 = oldVar.n + ((int) ((((i / (f / f2)) + oldVar.p) / (oldVar.f * f2)) + 0.5f));
            short[] sArr = oldVar.k;
            int i3 = oldVar.i * 2;
            oldVar.k = oldVar.c(sArr, i, i3 + i);
            int i4 = 0;
            while (true) {
                int i5 = oldVar.c;
                if (i4 >= i3 * i5) {
                    break;
                }
                oldVar.k[(i5 * i) + i4] = 0;
                i4++;
            }
            oldVar.l = i3 + oldVar.l;
            oldVar.g();
            if (oldVar.n > i2) {
                oldVar.n = i2;
            }
            oldVar.l = 0;
            oldVar.s = 0;
            oldVar.p = 0;
        }
        this.p = true;
    }

    @Override // defpackage.i50
    public final boolean d() {
        old oldVar;
        return this.p && ((oldVar = this.j) == null || (oldVar.n * oldVar.c) * 2 == 0);
    }

    @Override // defpackage.i50
    public final g50 e(g50 g50Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (g50Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(g50Var);
        }
        int i = this.b;
        if (i == -1) {
            i = g50Var.a;
        }
        this.e = g50Var;
        g50 g50Var2 = new g50(i, g50Var.b, 2);
        this.f = g50Var2;
        this.i = true;
        return g50Var2;
    }

    @Override // defpackage.i50
    public final void flush() {
        if (isActive()) {
            g50 g50Var = this.e;
            this.g = g50Var;
            g50 g50Var2 = this.f;
            this.h = g50Var2;
            if (this.i) {
                this.j = new old(g50Var.a, g50Var.b, this.c, this.d, g50Var2.a, 0);
            } else {
                old oldVar = this.j;
                if (oldVar != null) {
                    oldVar.l = 0;
                    oldVar.n = 0;
                    oldVar.p = 0;
                    oldVar.q = 0;
                    oldVar.r = 0;
                    oldVar.s = 0;
                    oldVar.t = 0;
                    oldVar.u = 0;
                    oldVar.v = 0;
                    oldVar.w = 0;
                }
            }
        }
        this.m = i50.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.i50
    public final boolean isActive() {
        return this.f.a != -1 && (Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a);
    }

    @Override // defpackage.i50
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        g50 g50Var = g50.e;
        this.e = g50Var;
        this.f = g50Var;
        this.g = g50Var;
        this.h = g50Var;
        ByteBuffer byteBuffer = i50.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
