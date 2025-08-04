package defpackage;

import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;

/* loaded from: classes.dex */
public abstract class qi0 implements jza {
    public long A0;
    public boolean C0;
    public boolean D0;
    public h9c F0;
    public int X;
    public cza Y;
    public z7e Z;
    public final int b;
    public j9c o;
    public int w0;
    public yjc x0;
    public xu5[] y0;
    public long z0;
    public final Object a = new Object();
    public final qe4 c = new qe4(19);
    public long B0 = Long.MIN_VALUE;
    public vje E0 = vje.a;

    public qi0(int i) {
        this.b = i;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static int i(int i) {
        return i & 384;
    }

    public static int j(int i) {
        return i & 64;
    }

    public static boolean o(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    public final void A(xu5[] xu5VarArr, yjc yjcVar, long j, long j2, se8 se8Var) {
        oyb.k(!this.C0);
        this.x0 = yjcVar;
        if (this.B0 == Long.MIN_VALUE) {
            this.B0 = j;
        }
        this.y0 = xu5VarArr;
        this.z0 = j2;
        x(xu5VarArr, j, j2);
    }

    public final void B() {
        oyb.k(this.w0 == 0);
        this.c.t();
        u();
    }

    public void C(float f, float f2) {
    }

    public abstract int D(xu5 xu5Var);

    public int E() {
        return 0;
    }

    @Override // defpackage.jza
    public void a(int i, Object obj) {
    }

    public final ExoPlaybackException c(MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, xu5 xu5Var) {
        return g(mediaCodecUtil$DecoderQueryException, xu5Var, false, 4002);
    }

    public final ExoPlaybackException g(Throwable th, xu5 xu5Var, boolean z, int i) {
        int iD;
        if (xu5Var == null || this.D0) {
            iD = 4;
        } else {
            this.D0 = true;
            try {
                iD = D(xu5Var) & 7;
            } catch (ExoPlaybackException unused) {
            } finally {
                this.D0 = false;
            }
        }
        return new ExoPlaybackException(1, th, i, l(), this.X, xu5Var, xu5Var == null ? 4 : iD, z);
    }

    public void h() {
    }

    public d28 k() {
        return null;
    }

    public abstract String l();

    public final boolean m() {
        return this.B0 == Long.MIN_VALUE;
    }

    public abstract boolean n();

    public abstract boolean p();

    public void q() {
    }

    public void r(boolean z, boolean z2) {
    }

    public void s(long j, boolean z) {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void w() {
    }

    public abstract void x(xu5[] xu5VarArr, long j, long j2);

    public final int y(qe4 qe4Var, n24 n24Var, int i) {
        yjc yjcVar = this.x0;
        yjcVar.getClass();
        int iJ = yjcVar.j(qe4Var, n24Var, i);
        if (iJ == -4) {
            if (n24Var.f(4)) {
                this.B0 = Long.MIN_VALUE;
                return this.C0 ? -4 : -3;
            }
            long j = n24Var.Z + this.z0;
            n24Var.Z = j;
            this.B0 = Math.max(this.B0, j);
        } else if (iJ == -5) {
            xu5 xu5Var = (xu5) qe4Var.c;
            xu5Var.getClass();
            long j2 = xu5Var.s;
            if (j2 != Long.MAX_VALUE) {
                uu5 uu5VarA = xu5Var.a();
                uu5VarA.r = j2 + this.z0;
                qe4Var.c = uu5VarA.a();
            }
        }
        return iJ;
    }

    public abstract void z(long j, long j2);
}
