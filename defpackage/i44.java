package defpackage;

import android.util.SparseArray;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class i44 {
    public final boolean a;
    public final boolean b;
    public int d;
    public long j;
    public long l;
    public final SparseArray c = new SparseArray();
    public h50 e = h50.e;
    public int f = -1;
    public ir1[] g = new ir1[0];
    public long h = -9223372036854775807L;
    public long i = -1;
    public long k = Long.MAX_VALUE;

    public i44(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        if (z) {
            this.l = Long.MAX_VALUE;
        }
    }

    public final int a(h50 h50Var, long j) throws AudioProcessor$UnhandledAudioFormatException {
        c();
        c();
        h50 h50Var2 = this.e;
        if (h50Var.a != h50Var2.a || !n1g.b(h50Var) || !n1g.b(h50Var2)) {
            throw new AudioProcessor$UnhandledAudioFormatException("Can not add source. MixerFormat=" + this.e, h50Var);
        }
        long jA0 = oze.a0(j - this.h, h50Var.a, 1000000L, RoundingMode.CEILING);
        int i = this.d;
        this.d = i + 1;
        this.c.append(i, new h44(this, h50Var, j12.a(h50Var.b, this.e.b), jA0));
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
        }
        return i;
    }

    public final ir1 b(long j) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(this.f * this.e.d).order(ByteOrder.nativeOrder());
        byteBufferOrder.mark();
        ir1 ir1Var = new ir1();
        ir1Var.c = byteBufferOrder;
        ir1Var.a = j;
        ir1Var.b = this.f + j;
        return ir1Var;
    }

    public final void c() {
        oyb.j("Audio mixer is not configured.", !this.e.equals(h50.e));
    }

    public final void d(h50 h50Var) throws AudioProcessor$UnhandledAudioFormatException {
        oyb.j("Audio mixer already configured.", this.e.equals(h50.e));
        if (!n1g.b(h50Var)) {
            throw new AudioProcessor$UnhandledAudioFormatException("Can not mix to this AudioFormat.", h50Var);
        }
        this.e = h50Var;
        this.f = (500 * h50Var.a) / 1000;
        this.h = 0L;
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
        }
        this.g = new ir1[]{b(0L), b(this.f)};
        this.i = Math.min(this.k, this.j + this.f);
    }

    public final boolean e() {
        c();
        long j = this.j;
        return j >= this.k || (j >= this.l && this.c.size() == 0);
    }

    public final void f(int i, ByteBuffer byteBuffer) {
        int i2;
        i44 i44Var = this;
        c();
        if (byteBuffer.hasRemaining()) {
            SparseArray sparseArray = i44Var.c;
            oyb.j("Source not found.", oze.l(sparseArray, i));
            h44 h44Var = (h44) sparseArray.get(i);
            if (h44Var.a >= i44Var.i) {
                return;
            }
            long jMin = Math.min(h44Var.a + (byteBuffer.remaining() / h44Var.b.d), i44Var.i);
            if (h44Var.c.d) {
                h44Var.a(jMin, byteBuffer);
                return;
            }
            long j = h44Var.a;
            long j2 = i44Var.j;
            if (j < j2) {
                h44Var.a(Math.min(jMin, j2), byteBuffer);
                if (h44Var.a == jMin) {
                    return;
                }
            }
            ir1[] ir1VarArr = i44Var.g;
            int length = ir1VarArr.length;
            int i3 = 0;
            while (i3 < length) {
                ir1 ir1Var = ir1VarArr[i3];
                long j3 = h44Var.a;
                if (j3 >= ir1Var.b) {
                    i2 = i3;
                } else {
                    int i4 = ((int) (j3 - ir1Var.a)) * i44Var.e.d;
                    ByteBuffer byteBuffer2 = (ByteBuffer) ir1Var.c;
                    byteBuffer2.position(byteBuffer2.position() + i4);
                    long jMin2 = Math.min(jMin, ir1Var.b);
                    h50 h50Var = i44Var.e;
                    oyb.d(jMin2 >= h44Var.a);
                    i2 = i3;
                    n1g.E(byteBuffer, h44Var.b, (ByteBuffer) ir1Var.c, h50Var, h44Var.c, (int) (jMin2 - h44Var.a), true, h44Var.d.b);
                    h44Var.a = jMin2;
                    byteBuffer2.reset();
                    if (h44Var.a == jMin) {
                        return;
                    }
                }
                i3 = i2 + 1;
                i44Var = this;
            }
        }
    }
}
