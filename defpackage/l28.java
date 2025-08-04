package defpackage;

import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class l28 extends w28 implements c28 {
    public final Context U1;
    public final otf V1;
    public final b54 W1;
    public int X1;
    public boolean Y1;
    public vu5 Z1;
    public long a2;
    public boolean b2;
    public boolean c2;
    public boolean d2;
    public o45 e2;

    public l28(Context context, g28 g28Var, pv0 pv0Var, Handler handler, g45 g45Var, b54 b54Var) {
        super(1, g28Var, pv0Var, 44100.0f);
        this.U1 = context.getApplicationContext();
        this.W1 = b54Var;
        this.V1 = new otf(handler, g45Var);
        b54Var.r = new wwc(16, this);
    }

    public static ws6 s0(pv0 pv0Var, vu5 vu5Var, boolean z, b54 b54Var) {
        String str = vu5Var.A0;
        if (str == null) {
            po5 po5Var = ws6.b;
            return e8c.X;
        }
        if (b54Var.g(vu5Var) != 0) {
            List listE = f38.e("audio/raw", false, false);
            o28 o28Var = listE.isEmpty() ? null : (o28) listE.get(0);
            if (o28Var != null) {
                return ws6.n(o28Var);
            }
        }
        pv0Var.getClass();
        List listE2 = f38.e(str, z, false);
        String strB = f38.b(vu5Var);
        if (strB == null) {
            return ws6.j(listE2);
        }
        List listE3 = f38.e(strB, z, false);
        ts6 ts6VarI = ws6.i();
        ts6VarI.e(listE2);
        ts6VarI.e(listE3);
        return ts6VarI.j();
    }

    @Override // defpackage.w28
    public final p24 D(o28 o28Var, vu5 vu5Var, vu5 vu5Var2) {
        p24 p24VarB = o28Var.b(vu5Var, vu5Var2);
        int iR0 = r0(o28Var, vu5Var2);
        int i = this.X1;
        int i2 = p24VarB.e;
        if (iR0 > i) {
            i2 |= 64;
        }
        int i3 = i2;
        return new p24(o28Var.a, vu5Var, vu5Var2, i3 != 0 ? 0 : p24VarB.d, i3);
    }

    @Override // defpackage.w28
    public final float N(float f, vu5[] vu5VarArr) {
        int iMax = -1;
        for (vu5 vu5Var : vu5VarArr) {
            int i = vu5Var.O0;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // defpackage.w28
    public final ArrayList O(pv0 pv0Var, vu5 vu5Var, boolean z) {
        ws6 ws6VarS0 = s0(pv0Var, vu5Var, z, this.W1);
        Pattern pattern = f38.a;
        ArrayList arrayList = new ArrayList(ws6VarS0);
        Collections.sort(arrayList, new i63(3, new hy5(17, vu5Var)));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    @Override // defpackage.w28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.e28 Q(defpackage.o28 r12, defpackage.vu5 r13, android.media.MediaCrypto r14, float r15) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l28.Q(o28, vu5, android.media.MediaCrypto, float):e28");
    }

    @Override // defpackage.w28
    public final void V(Exception exc) {
        oyb.b("Audio codec error", exc);
        otf otfVar = this.V1;
        Handler handler = (Handler) otfVar.a;
        if (handler != null) {
            handler.post(new w50(otfVar, exc, 0));
        }
    }

    @Override // defpackage.w28
    public final void W(long j, String str, long j2) {
        otf otfVar = this.V1;
        Handler handler = (Handler) otfVar.a;
        if (handler != null) {
            handler.post(new u50(otfVar, str, j, j2, 0));
        }
    }

    @Override // defpackage.w28
    public final void X(String str) {
        otf otfVar = this.V1;
        Handler handler = (Handler) otfVar.a;
        if (handler != null) {
            handler.post(new c(otfVar, 6, str));
        }
    }

    @Override // defpackage.w28
    public final p24 Y(otf otfVar) {
        p24 p24VarY = super.Y(otfVar);
        vu5 vu5Var = (vu5) otfVar.b;
        otf otfVar2 = this.V1;
        Handler handler = (Handler) otfVar2.a;
        if (handler != null) {
            handler.post(new g5(otfVar2, vu5Var, p24VarY, 2));
        }
        return p24VarY;
    }

    @Override // defpackage.w28
    public final void Z(vu5 vu5Var, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        vu5 vu5Var2 = this.Z1;
        int[] iArr = null;
        if (vu5Var2 != null) {
            vu5Var = vu5Var2;
        } else if (this.Y0 != null) {
            int iU = "audio/raw".equals(vu5Var.A0) ? vu5Var.P0 : (mze.a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? mze.u(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding");
            tu5 tu5Var = new tu5();
            tu5Var.k = "audio/raw";
            tu5Var.z = iU;
            tu5Var.A = vu5Var.Q0;
            tu5Var.B = vu5Var.R0;
            tu5Var.x = mediaFormat.getInteger("channel-count");
            tu5Var.y = mediaFormat.getInteger("sample-rate");
            vu5 vu5Var3 = new vu5(tu5Var);
            if (this.Y1 && vu5Var3.N0 == 6 && (i = vu5Var.N0) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = i2;
                }
            }
            vu5Var = vu5Var3;
        }
        try {
            this.W1.b(vu5Var, iArr);
        } catch (AudioSink$ConfigurationException e) {
            throw f(e, e.a, false, 5001);
        }
    }

    @Override // defpackage.pi0, defpackage.iza
    public final void a(int i, Object obj) {
        b54 b54Var = this.W1;
        if (i == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            if (b54Var.J != fFloatValue) {
                b54Var.J = fFloatValue;
                if (b54Var.n()) {
                    if (mze.a >= 21) {
                        b54Var.u.setVolume(b54Var.J);
                        return;
                    }
                    AudioTrack audioTrack = b54Var.u;
                    float f = b54Var.J;
                    audioTrack.setStereoVolume(f, f);
                }
                return;
            }
            return;
        }
        if (i == 3) {
            j20 j20Var = (j20) obj;
            if (b54Var.v.equals(j20Var)) {
                return;
            }
            b54Var.v = j20Var;
            if (b54Var.Y) {
                return;
            }
            b54Var.d();
            return;
        }
        if (i == 6) {
            pb0 pb0Var = (pb0) obj;
            if (b54Var.X.equals(pb0Var)) {
                return;
            }
            pb0Var.getClass();
            if (b54Var.u != null) {
                b54Var.X.getClass();
            }
            b54Var.X = pb0Var;
            return;
        }
        switch (i) {
            case 9:
                b54Var.s(b54Var.h().a, ((Boolean) obj).booleanValue());
                break;
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                if (b54Var.W != iIntValue) {
                    b54Var.W = iIntValue;
                    b54Var.V = iIntValue != 0;
                    b54Var.d();
                    break;
                }
                break;
            case 11:
                this.e2 = (o45) obj;
                break;
        }
    }

    @Override // defpackage.w28
    public final void b0() {
        this.W1.G = true;
    }

    @Override // defpackage.w28
    public final void c0(m24 m24Var) {
        if (!this.b2 || m24Var.f(Integer.MIN_VALUE)) {
            return;
        }
        if (Math.abs(m24Var.Y - this.a2) > 500000) {
            this.a2 = m24Var.Y;
        }
        this.b2 = false;
    }

    @Override // defpackage.c28
    public final vxa d() {
        b54 b54Var = this.W1;
        return b54Var.k ? b54Var.y : b54Var.h().a;
    }

    @Override // defpackage.c28, defpackage.d28
    public final long e() {
        if (this.Y == 2) {
            t0();
        }
        return this.a2;
    }

    @Override // defpackage.w28
    public final boolean e0(long j, long j2, i28 i28Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, vu5 vu5Var) throws ExoPlaybackException {
        byteBuffer.getClass();
        if (this.Z1 != null && (i2 & 2) != 0) {
            i28Var.getClass();
            i28Var.releaseOutputBuffer(i, false);
            return true;
        }
        b54 b54Var = this.W1;
        if (z) {
            if (i28Var != null) {
                i28Var.releaseOutputBuffer(i, false);
            }
            this.P1.g += i3;
            b54Var.G = true;
            return true;
        }
        try {
            if (!b54Var.k(byteBuffer, j3, i3)) {
                return false;
            }
            if (i28Var != null) {
                i28Var.releaseOutputBuffer(i, false);
            }
            this.P1.f += i3;
            return true;
        } catch (AudioSink$InitializationException e) {
            throw f(e, e.b, e.a, 5001);
        } catch (AudioSink$WriteException e2) {
            throw f(e2, vu5Var, e2.a, 5002);
        }
    }

    @Override // defpackage.c28
    public final void g(vxa vxaVar) {
        b54 b54Var = this.W1;
        b54Var.getClass();
        vxa vxaVar2 = new vxa(mze.i(vxaVar.a, 0.1f, 8.0f), mze.i(vxaVar.b, 0.1f, 8.0f));
        if (!b54Var.k || mze.a < 23) {
            b54Var.s(vxaVar2, b54Var.h().b);
        } else {
            b54Var.t(vxaVar2);
        }
    }

    @Override // defpackage.w28
    public final void h0() throws ExoPlaybackException {
        try {
            b54 b54Var = this.W1;
            if (!b54Var.S && b54Var.n() && b54Var.c()) {
                b54Var.p();
                b54Var.S = true;
            }
        } catch (AudioSink$WriteException e) {
            throw f(e, e.b, e.a, 5002);
        }
    }

    @Override // defpackage.pi0
    public final c28 j() {
        return this;
    }

    @Override // defpackage.pi0
    public final String k() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.w28, defpackage.pi0
    public final boolean m() {
        if (this.L1) {
            b54 b54Var = this.W1;
            if (!b54Var.n() || (b54Var.S && !b54Var.l())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w28
    public final boolean m0(vu5 vu5Var) {
        return this.W1.g(vu5Var) != 0;
    }

    @Override // defpackage.w28, defpackage.pi0
    public final boolean n() {
        return this.W1.l() || super.n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if ((r4.isEmpty() ? null : (defpackage.o28) r4.get(0)) != null) goto L30;
     */
    @Override // defpackage.w28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int n0(defpackage.pv0 r11, defpackage.vu5 r12) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l28.n0(pv0, vu5):int");
    }

    @Override // defpackage.pi0
    public final void o() {
        otf otfVar = this.V1;
        this.d2 = true;
        try {
            this.W1.d();
            try {
                this.P0 = null;
                this.Q1 = -9223372036854775807L;
                this.R1 = -9223372036854775807L;
                this.S1 = 0;
                K();
            } finally {
            }
        } catch (Throwable th) {
            try {
                this.P0 = null;
                this.Q1 = -9223372036854775807L;
                this.R1 = -9223372036854775807L;
                this.S1 = 0;
                K();
                throw th;
            } finally {
            }
        }
    }

    @Override // defpackage.pi0
    public final void p(boolean z, boolean z2) {
        l24 l24Var = new l24(0);
        this.P1 = l24Var;
        otf otfVar = this.V1;
        Handler handler = (Handler) otfVar.a;
        if (handler != null) {
            handler.post(new x50(otfVar, l24Var, 0));
        }
        i9c i9cVar = this.c;
        i9cVar.getClass();
        boolean z3 = i9cVar.a;
        b54 b54Var = this.W1;
        if (z3) {
            b54Var.getClass();
            swb.h(mze.a >= 21);
            swb.h(b54Var.V);
            if (!b54Var.Y) {
                b54Var.Y = true;
                b54Var.d();
            }
        } else if (b54Var.Y) {
            b54Var.Y = false;
            b54Var.d();
        }
        bza bzaVar = this.X;
        bzaVar.getClass();
        b54Var.q = bzaVar;
    }

    @Override // defpackage.w28, defpackage.pi0
    public final void q(long j, boolean z) {
        super.q(j, z);
        this.W1.d();
        this.a2 = j;
        this.b2 = true;
        this.c2 = true;
    }

    @Override // defpackage.pi0
    public final void r() {
        b54 b54Var = this.W1;
        try {
            try {
                F();
                g0();
                yn4 yn4Var = this.S0;
                if (yn4Var != null) {
                    yn4Var.f(null);
                }
                this.S0 = null;
            } catch (Throwable th) {
                yn4 yn4Var2 = this.S0;
                if (yn4Var2 != null) {
                    yn4Var2.f(null);
                }
                this.S0 = null;
                throw th;
            }
        } finally {
            if (this.d2) {
                this.d2 = false;
                b54Var.r();
            }
        }
    }

    public final int r0(o28 o28Var, vu5 vu5Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(o28Var.a) || (i = mze.a) >= 24 || (i == 23 && mze.C(this.U1))) {
            return vu5Var.B0;
        }
        return -1;
    }

    @Override // defpackage.pi0
    public final void s() throws IllegalStateException {
        b54 b54Var = this.W1;
        b54Var.U = true;
        if (b54Var.n()) {
            l60 l60Var = b54Var.i.f;
            l60Var.getClass();
            l60Var.a();
            b54Var.u.play();
        }
    }

    @Override // defpackage.pi0
    public final void t() throws IllegalStateException {
        t0();
        b54 b54Var = this.W1;
        b54Var.U = false;
        if (b54Var.n()) {
            m60 m60Var = b54Var.i;
            m60Var.l = 0L;
            m60Var.w = 0;
            m60Var.v = 0;
            m60Var.m = 0L;
            m60Var.C = 0L;
            m60Var.F = 0L;
            m60Var.k = false;
            if (m60Var.x == -9223372036854775807L) {
                l60 l60Var = m60Var.f;
                l60Var.getClass();
                l60Var.a();
                b54Var.u.pause();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c3 A[Catch: Exception -> 0x01c9, TRY_LEAVE, TryCatch #0 {Exception -> 0x01c9, blocks: (B:90:0x019d, B:92:0x01c3), top: B:164:0x019d }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t0() {
        /*
            Method dump skipped, instructions count: 897
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l28.t0():void");
    }
}
