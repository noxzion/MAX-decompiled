package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class qld implements k50 {
    public int b;
    public float c = 1.0f;
    public float d = 1.0f;
    public h50 e;
    public h50 f;
    public h50 g;
    public h50 h;
    public boolean i;
    public old j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public qld() {
        h50 h50Var = h50.e;
        this.e = h50Var;
        this.f = h50Var;
        this.g = h50Var;
        this.h = h50Var;
        ByteBuffer byteBuffer = k50.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
    }

    @Override // defpackage.k50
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
        this.m = k50.a;
        return byteBuffer;
    }

    @Override // defpackage.k50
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

    @Override // defpackage.k50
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

    @Override // defpackage.k50
    public final boolean d() {
        old oldVar;
        return this.p && ((oldVar = this.j) == null || (oldVar.n * oldVar.c) * 2 == 0);
    }

    @Override // defpackage.k50
    public final h50 e(h50 h50Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (h50Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(h50Var);
        }
        int i = this.b;
        if (i == -1) {
            i = h50Var.a;
        }
        this.e = h50Var;
        h50 h50Var2 = new h50(i, h50Var.b, 2);
        this.f = h50Var2;
        this.i = true;
        return h50Var2;
    }

    @Override // defpackage.k50
    public final long f(long j) {
        return g(j);
    }

    @Override // defpackage.k50
    public final void flush() {
        if (isActive()) {
            h50 h50Var = this.e;
            this.g = h50Var;
            h50 h50Var2 = this.f;
            this.h = h50Var2;
            if (this.i) {
                this.j = new old(h50Var.a, h50Var.b, this.c, this.d, h50Var2.a, 1);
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
        this.m = k50.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    public final long g(long j) {
        if (this.o < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return (long) (j / this.c);
        }
        long j2 = this.n;
        this.j.getClass();
        long j3 = j2 - ((r3.l * r3.c) * 2);
        int i = this.h.a;
        int i2 = this.g.a;
        return i == i2 ? oze.a0(j, this.o, j3, RoundingMode.FLOOR) : oze.a0(j, this.o * i2, j3 * i, RoundingMode.FLOOR);
    }

    @Override // defpackage.k50
    public final boolean isActive() {
        return this.f.a != -1 && (Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a);
    }

    @Override // defpackage.k50
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        h50 h50Var = h50.e;
        this.e = h50Var;
        this.f = h50Var;
        this.g = h50Var;
        this.h = h50Var;
        ByteBuffer byteBuffer = k50.a;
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
