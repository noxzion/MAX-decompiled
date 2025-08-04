package defpackage;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;

/* loaded from: classes.dex */
public abstract class pi0 implements iza {
    public boolean A0;
    public bza X;
    public int Y;
    public xjc Z;
    public final int a;
    public i9c c;
    public int o;
    public vu5[] w0;
    public long x0;
    public boolean z0;
    public final otf b = new otf();
    public long y0 = Long.MIN_VALUE;

    public pi0(int i) {
        this.a = i;
    }

    public static int b(int i, int i2, int i3) {
        return i | i2 | i3 | 128;
    }

    public static int h(int i) {
        return i & 128;
    }

    public static int i(int i) {
        return i & 64;
    }

    public abstract int A(vu5 vu5Var);

    public int B() {
        return 0;
    }

    @Override // defpackage.iza
    public void a(int i, Object obj) {
    }

    public final ExoPlaybackException c(MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, vu5 vu5Var) {
        return f(mediaCodecUtil$DecoderQueryException, vu5Var, false, 4002);
    }

    public final ExoPlaybackException f(Exception exc, vu5 vu5Var, boolean z, int i) {
        int iA;
        if (vu5Var == null || this.A0) {
            iA = 4;
        } else {
            this.A0 = true;
            try {
                iA = A(vu5Var) & 7;
            } catch (ExoPlaybackException unused) {
            } finally {
                this.A0 = false;
            }
        }
        return new ExoPlaybackException(1, exc, i, k(), this.o, vu5Var, vu5Var == null ? 4 : iA, z);
    }

    public c28 j() {
        return null;
    }

    public abstract String k();

    public final boolean l() {
        return this.y0 == Long.MIN_VALUE;
    }

    public abstract boolean m();

    public abstract boolean n();

    public abstract void o();

    public void p(boolean z, boolean z2) {
    }

    public abstract void q(long j, boolean z);

    public void r() {
    }

    public void s() {
    }

    public void t() {
    }

    public abstract void u(vu5[] vu5VarArr, long j, long j2);

    public final int v(otf otfVar, m24 m24Var, int i) {
        xjc xjcVar = this.Z;
        xjcVar.getClass();
        int iH = xjcVar.h(otfVar, m24Var, i);
        if (iH == -4) {
            if (m24Var.f(4)) {
                this.y0 = Long.MIN_VALUE;
                return this.z0 ? -4 : -3;
            }
            long j = m24Var.Y + this.x0;
            m24Var.Y = j;
            this.y0 = Math.max(this.y0, j);
        } else if (iH == -5) {
            vu5 vu5Var = (vu5) otfVar.b;
            vu5Var.getClass();
            long j2 = vu5Var.E0;
            if (j2 != Long.MAX_VALUE) {
                tu5 tu5VarA = vu5Var.a();
                tu5VarA.o = j2 + this.x0;
                otfVar.b = tu5VarA.a();
            }
        }
        return iH;
    }

    public abstract void w(long j, long j2);

    public final void x(vu5[] vu5VarArr, xjc xjcVar, long j, long j2) {
        swb.h(!this.z0);
        this.Z = xjcVar;
        if (this.y0 == Long.MIN_VALUE) {
            this.y0 = j;
        }
        this.w0 = vu5VarArr;
        this.x0 = j2;
        u(vu5VarArr, j, j2);
    }

    public final void y() {
        swb.h(this.Y == 0);
        this.b.w();
        r();
    }

    public void z(float f, float f2) {
    }
}
