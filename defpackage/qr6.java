package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class qr6 extends qi0 {
    public final hq6 G0;
    public final n24 H0;
    public final ArrayDeque I0;
    public boolean J0;
    public boolean K0;
    public pr6 L0;
    public long M0;
    public long N0;
    public int O0;
    public int P0;
    public xu5 Q0;
    public qm0 R0;
    public n24 S0;
    public ar6 T0;
    public Bitmap U0;
    public boolean V0;
    public tu1 W0;
    public tu1 X0;
    public int Y0;

    public qr6(mod modVar) {
        super(4);
        this.G0 = modVar;
        this.T0 = ar6.a;
        this.H0 = new n24(0);
        this.L0 = pr6.c;
        this.I0 = new ArrayDeque();
        this.N0 = -9223372036854775807L;
        this.M0 = -9223372036854775807L;
        this.O0 = 0;
        this.P0 = 1;
    }

    @Override // defpackage.qi0
    public final int D(xu5 xu5Var) {
        return ((mod) this.G0).S(xu5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F(long r13) throws androidx.media3.exoplayer.ExoPlaybackException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr6.F(long):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G(long r13) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr6.G(long):boolean");
    }

    public final void H() throws ExoPlaybackException, InterruptedException {
        xu5 xu5Var = this.Q0;
        mod modVar = (mod) this.G0;
        int iS = modVar.S(xu5Var);
        if (iS != qi0.b(4, 0, 0, 0) && iS != qi0.b(3, 0, 0, 0)) {
            throw g(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.Q0, false, 4005);
        }
        qm0 qm0Var = this.R0;
        if (qm0Var != null) {
            qm0Var.release();
        }
        this.R0 = new qm0((ak0) modVar.b);
    }

    public final void J() throws InterruptedException {
        this.S0 = null;
        this.O0 = 0;
        this.N0 = -9223372036854775807L;
        qm0 qm0Var = this.R0;
        if (qm0Var != null) {
            qm0Var.release();
            this.R0 = null;
        }
    }

    @Override // defpackage.qi0, defpackage.jza
    public final void a(int i, Object obj) {
        if (i != 15) {
            return;
        }
        ar6 ar6Var = obj instanceof ar6 ? (ar6) obj : null;
        if (ar6Var == null) {
            ar6Var = ar6.a;
        }
        this.T0 = ar6Var;
    }

    @Override // defpackage.qi0
    public final String l() {
        return "ImageRenderer";
    }

    @Override // defpackage.qi0
    public final boolean n() {
        return this.K0;
    }

    @Override // defpackage.qi0
    public final boolean p() {
        int i = this.P0;
        return i == 3 || (i == 0 && this.V0);
    }

    @Override // defpackage.qi0
    public final void q() throws InterruptedException {
        this.Q0 = null;
        this.L0 = pr6.c;
        this.I0.clear();
        J();
        this.T0.getClass();
    }

    @Override // defpackage.qi0
    public final void r(boolean z, boolean z2) {
        this.P0 = z2 ? 1 : 0;
    }

    @Override // defpackage.qi0
    public final void s(long j, boolean z) {
        this.P0 = Math.min(this.P0, 1);
        this.K0 = false;
        this.J0 = false;
        this.U0 = null;
        this.W0 = null;
        this.X0 = null;
        this.V0 = false;
        this.S0 = null;
        qm0 qm0Var = this.R0;
        if (qm0Var != null) {
            qm0Var.flush();
        }
        this.I0.clear();
    }

    @Override // defpackage.qi0
    public final void t() throws InterruptedException {
        J();
    }

    @Override // defpackage.qi0
    public final void u() throws InterruptedException {
        J();
        this.P0 = Math.min(this.P0, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r7) goto L14;
     */
    @Override // defpackage.qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(defpackage.xu5[] r6, long r7, long r9) {
        /*
            r5 = this;
            pr6 r6 = r5.L0
            long r6 = r6.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L31
            java.util.ArrayDeque r6 = r5.I0
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L26
            long r7 = r5.N0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 == 0) goto L31
            long r2 = r5.M0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L26
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 < 0) goto L26
            goto L31
        L26:
            pr6 r7 = new pr6
            long r0 = r5.N0
            r7.<init>(r0, r9)
            r6.add(r7)
            goto L38
        L31:
            pr6 r6 = new pr6
            r6.<init>(r0, r9)
            r5.L0 = r6
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr6.x(xu5[], long, long):void");
    }

    @Override // defpackage.qi0
    public final void z(long j, long j2) throws ExoPlaybackException, InterruptedException {
        if (this.K0) {
            return;
        }
        if (this.Q0 == null) {
            qe4 qe4Var = this.c;
            qe4Var.t();
            n24 n24Var = this.H0;
            n24Var.v();
            int iY = y(qe4Var, n24Var, 2);
            if (iY != -5) {
                if (iY == -4) {
                    oyb.k(n24Var.f(4));
                    this.J0 = true;
                    this.K0 = true;
                    return;
                }
                return;
            }
            xu5 xu5Var = (xu5) qe4Var.c;
            oyb.l(xu5Var);
            this.Q0 = xu5Var;
            H();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (F(j)) {
            }
            while (G(j)) {
            }
            Trace.endSection();
        } catch (ImageDecoderException e) {
            throw g(e, null, false, 4003);
        }
    }
}
