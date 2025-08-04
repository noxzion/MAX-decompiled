package defpackage;

import android.content.Context;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class m28 extends x28 implements d28 {
    public final Context U1;
    public final qe4 V1;
    public final a60 W1;
    public int X1;
    public boolean Y1;
    public boolean Z1;
    public xu5 a2;
    public xu5 b2;
    public long c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public int g2;

    public m28(Context context, h28 h28Var, Handler handler, h45 h45Var, c54 c54Var) {
        super(1, h28Var, 44100.0f);
        this.U1 = context.getApplicationContext();
        this.W1 = c54Var;
        this.g2 = -1000;
        this.V1 = new qe4(handler, 5, h45Var);
        c54Var.s = new lhd(20, this);
    }

    public final int A0(p28 p28Var, xu5 xu5Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(p28Var.a) || (i = oze.a) >= 24 || (i == 23 && oze.P(this.U1))) {
            return xu5Var.o;
        }
        return -1;
    }

    public final void B0() {
        long jMax;
        ArrayDeque arrayDeque;
        long jA;
        long jA0;
        boolean zN = n();
        c54 c54Var = (c54) this.W1;
        if (!c54Var.l() || c54Var.N) {
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(c54Var.i.a(zN), oze.Y(c54Var.u.e, c54Var.h()));
            while (true) {
                arrayDeque = c54Var.j;
                if (arrayDeque.isEmpty() || jMin < ((u44) arrayDeque.getFirst()).c) {
                    break;
                } else {
                    c54Var.C = (u44) arrayDeque.remove();
                }
            }
            long j = jMin - c54Var.C.c;
            boolean zIsEmpty = arrayDeque.isEmpty();
            it4 it4Var = c54Var.b;
            if (zIsEmpty) {
                qld qldVar = (qld) it4Var.c;
                if (qldVar.isActive()) {
                    if (qldVar.o >= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
                        long j2 = qldVar.n;
                        qldVar.j.getClass();
                        long j3 = j2 - ((r3.l * r3.c) * 2);
                        int i = qldVar.h.a;
                        int i2 = qldVar.g.a;
                        jA0 = i == i2 ? oze.a0(j, j3, qldVar.o, RoundingMode.FLOOR) : oze.a0(j, j3 * i, qldVar.o * i2, RoundingMode.FLOOR);
                    } else {
                        jA0 = (long) (qldVar.c * j);
                    }
                    j = jA0;
                }
                jA = c54Var.C.b + j;
            } else {
                u44 u44Var = (u44) arrayDeque.getFirst();
                jA = u44Var.b - oze.A(c54Var.C.a.a, u44Var.c - jMin);
            }
            long j4 = ((ggd) it4Var.b).q;
            jMax = oze.Y(c54Var.u.e, j4) + jA;
            long j5 = c54Var.j0;
            if (j4 > j5) {
                long jY = oze.Y(c54Var.u.e, j4 - j5);
                c54Var.j0 = j4;
                c54Var.k0 += jY;
                if (c54Var.l0 == null) {
                    c54Var.l0 = new Handler(Looper.myLooper());
                }
                c54Var.l0.removeCallbacksAndMessages(null);
                c54Var.l0.postDelayed(new ds1(22, c54Var), 100L);
            }
        }
        if (jMax != Long.MIN_VALUE) {
            if (!this.d2) {
                jMax = Math.max(this.c2, jMax);
            }
            this.c2 = jMax;
            this.d2 = false;
        }
    }

    @Override // defpackage.x28
    public final q24 G(p28 p28Var, xu5 xu5Var, xu5 xu5Var2) {
        q24 q24VarB = p28Var.b(xu5Var, xu5Var2);
        boolean z = this.U0 == null && u0(xu5Var2);
        int i = q24VarB.e;
        if (z) {
            i |= 32768;
        }
        if (A0(p28Var, xu5Var2) > this.X1) {
            i |= 64;
        }
        int i2 = i;
        return new q24(p28Var.a, xu5Var, xu5Var2, i2 == 0 ? q24VarB.d : 0, i2);
    }

    @Override // defpackage.d28
    public final boolean I() {
        boolean z = this.f2;
        this.f2 = false;
        return z;
    }

    @Override // defpackage.x28
    public final float S(float f, xu5[] xu5VarArr) {
        int iMax = -1;
        for (xu5 xu5Var : xu5VarArr) {
            int i = xu5Var.C;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList T(defpackage.pv0 r3, defpackage.xu5 r4, boolean r5) {
        /*
            r2 = this;
            java.lang.String r0 = r4.n
            if (r0 != 0) goto L7
            e8c r2 = defpackage.e8c.X
            goto L31
        L7:
            a60 r2 = r2.W1
            c54 r2 = (defpackage.c54) r2
            int r2 = r2.f(r4)
            r0 = 0
            if (r2 == 0) goto L2d
            java.lang.String r2 = "audio/raw"
            java.util.List r2 = defpackage.g38.e(r2, r0, r0)
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L20
            r2 = 0
            goto L26
        L20:
            java.lang.Object r2 = r2.get(r0)
            p28 r2 = (defpackage.p28) r2
        L26:
            if (r2 == 0) goto L2d
            e8c r2 = defpackage.ws6.n(r2)
            goto L31
        L2d:
            e8c r2 = defpackage.g38.g(r3, r4, r5, r0)
        L31:
            java.util.ArrayList r2 = defpackage.g38.h(r4, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m28.T(pv0, xu5, boolean):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3  */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.f28 U(defpackage.p28 r12, defpackage.xu5 r13, android.media.MediaCrypto r14, float r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m28.U(p28, xu5, android.media.MediaCrypto, float):f28");
    }

    @Override // defpackage.x28
    public final void V(n24 n24Var) {
        xu5 xu5Var;
        s44 s44Var;
        if (oze.a < 29 || (xu5Var = n24Var.c) == null || !Objects.equals(xu5Var.n, "audio/opus") || !this.y1) {
            return;
        }
        ByteBuffer byteBuffer = n24Var.w0;
        byteBuffer.getClass();
        xu5 xu5Var2 = n24Var.c;
        xu5Var2.getClass();
        if (byteBuffer.remaining() == 8) {
            int i = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            c54 c54Var = (c54) this.W1;
            AudioTrack audioTrack = c54Var.w;
            if (audioTrack == null || !c54.m(audioTrack) || (s44Var = c54Var.u) == null || !s44Var.k) {
                return;
            }
            c54Var.w.setOffloadDelayPadding(xu5Var2.E, i);
        }
    }

    @Override // defpackage.qi0, defpackage.jza
    public final void a(int i, Object obj) throws IllegalStateException {
        a60 a60Var = this.W1;
        if (i == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            c54 c54Var = (c54) a60Var;
            if (c54Var.P != fFloatValue) {
                c54Var.P = fFloatValue;
                if (c54Var.l()) {
                    if (oze.a >= 21) {
                        c54Var.w.setVolume(c54Var.P);
                        return;
                    }
                    AudioTrack audioTrack = c54Var.w;
                    float f = c54Var.P;
                    audioTrack.setStereoVolume(f, f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            k20 k20Var = (k20) obj;
            k20Var.getClass();
            c54 c54Var2 = (c54) a60Var;
            if (c54Var2.A.equals(k20Var)) {
                return;
            }
            c54Var2.A = k20Var;
            if (c54Var2.d0) {
                return;
            }
            a30 a30Var = c54Var2.y;
            if (a30Var != null) {
                a30Var.y0 = k20Var;
                a30Var.g(w20.b((Context) a30Var.b, k20Var, (i30) a30Var.x0));
            }
            c54Var2.d();
            return;
        }
        if (i == 6) {
            qb0 qb0Var = (qb0) obj;
            qb0Var.getClass();
            c54 c54Var3 = (c54) a60Var;
            if (c54Var3.b0.equals(qb0Var)) {
                return;
            }
            if (c54Var3.w != null) {
                c54Var3.b0.getClass();
            }
            c54Var3.b0 = qb0Var;
            return;
        }
        if (i == 12) {
            if (oze.a >= 23) {
                k28.a(a60Var, obj);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.g2 = ((Integer) obj).intValue();
            j28 j28Var = this.a1;
            if (j28Var != null && oze.a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.g2));
                j28Var.setParameters(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            obj.getClass();
            c54 c54Var4 = (c54) a60Var;
            c54Var4.E = ((Boolean) obj).booleanValue();
            u44 u44Var = new u44(c54Var4.t() ? wxa.d : c54Var4.D, -9223372036854775807L, -9223372036854775807L);
            if (c54Var4.l()) {
                c54Var4.B = u44Var;
                return;
            } else {
                c54Var4.C = u44Var;
                return;
            }
        }
        if (i != 10) {
            if (i == 11) {
                this.V0 = (p45) obj;
                return;
            }
            return;
        }
        obj.getClass();
        int iIntValue = ((Integer) obj).intValue();
        c54 c54Var5 = (c54) a60Var;
        if (c54Var5.a0 != iIntValue) {
            c54Var5.a0 = iIntValue;
            c54Var5.Z = iIntValue != 0;
            c54Var5.d();
        }
    }

    @Override // defpackage.x28
    public final void a0(Exception exc) {
        ez3.B("Audio codec error", exc);
        qe4 qe4Var = this.V1;
        Handler handler = (Handler) qe4Var.b;
        if (handler != null) {
            handler.post(new v50(qe4Var, exc, 0));
        }
    }

    @Override // defpackage.x28
    public final void b0(long j, String str, long j2) {
        qe4 qe4Var = this.V1;
        Handler handler = (Handler) qe4Var.b;
        if (handler != null) {
            handler.post(new u50(qe4Var, str, j, j2, 1));
        }
    }

    @Override // defpackage.x28
    public final void c0(String str) {
        qe4 qe4Var = this.V1;
        Handler handler = (Handler) qe4Var.b;
        if (handler != null) {
            handler.post(new c(qe4Var, 7, str));
        }
    }

    @Override // defpackage.d28
    /* renamed from: d */
    public final wxa mo1d() {
        return ((c54) this.W1).D;
    }

    @Override // defpackage.x28
    public final q24 d0(qe4 qe4Var) throws ExoPlaybackException {
        xu5 xu5Var = (xu5) qe4Var.c;
        xu5Var.getClass();
        this.a2 = xu5Var;
        q24 q24VarD0 = super.d0(qe4Var);
        qe4 qe4Var2 = this.V1;
        Handler handler = (Handler) qe4Var2.b;
        if (handler != null) {
            handler.post(new g5(qe4Var2, xu5Var, q24VarD0, 1));
        }
        return q24VarD0;
    }

    @Override // defpackage.d28
    public final long e() {
        if (this.w0 == 2) {
            B0();
        }
        return this.c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010b A[Catch: AudioSink$ConfigurationException -> 0x0109, TryCatch #0 {AudioSink$ConfigurationException -> 0x0109, blocks: (B:42:0x00dd, B:45:0x00e5, B:47:0x00e9, B:49:0x00f2, B:53:0x0103, B:56:0x010b, B:60:0x0115, B:61:0x011a), top: B:65:0x00dd }] */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e0(defpackage.xu5 r14, android.media.MediaFormat r15) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m28.e0(xu5, android.media.MediaFormat):void");
    }

    @Override // defpackage.d28
    public final void f(wxa wxaVar) {
        c54 c54Var = (c54) this.W1;
        c54Var.getClass();
        c54Var.D = new wxa(oze.i(wxaVar.a, 0.1f, 8.0f), oze.i(wxaVar.b, 0.1f, 8.0f));
        if (c54Var.t()) {
            c54Var.s();
            return;
        }
        u44 u44Var = new u44(wxaVar, -9223372036854775807L, -9223372036854775807L);
        if (c54Var.l()) {
            c54Var.B = u44Var;
        } else {
            c54Var.C = u44Var;
        }
    }

    @Override // defpackage.x28
    public final void f0() {
        this.W1.getClass();
    }

    @Override // defpackage.x28
    public final void h0() {
        ((c54) this.W1).M = true;
    }

    @Override // defpackage.qi0
    public final d28 k() {
        return this;
    }

    @Override // defpackage.qi0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l0(long r1, long r3, defpackage.j28 r5, java.nio.ByteBuffer r6, int r7, int r8, int r9, long r10, boolean r12, boolean r13, defpackage.xu5 r14) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r0 = this;
            r6.getClass()
            xu5 r1 = r0.b2
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L14
            r1 = r8 & 2
            if (r1 == 0) goto L14
            r5.getClass()
            r5.releaseOutputBuffer(r7, r3)
            return r2
        L14:
            a60 r1 = r0.W1
            if (r12 == 0) goto L29
            if (r5 == 0) goto L1d
            r5.releaseOutputBuffer(r7, r3)
        L1d:
            l24 r0 = r0.P1
            int r3 = r0.g
            int r3 = r3 + r9
            r0.g = r3
            c54 r1 = (defpackage.c54) r1
            r1.M = r2
            return r2
        L29:
            c54 r1 = (defpackage.c54) r1     // Catch: androidx.media3.exoplayer.audio.AudioSink$WriteException -> L3f androidx.media3.exoplayer.audio.AudioSink$InitializationException -> L41
            boolean r1 = r1.i(r6, r10, r9)     // Catch: androidx.media3.exoplayer.audio.AudioSink$WriteException -> L3f androidx.media3.exoplayer.audio.AudioSink$InitializationException -> L41
            if (r1 == 0) goto L3e
            if (r5 == 0) goto L36
            r5.releaseOutputBuffer(r7, r3)
        L36:
            l24 r0 = r0.P1
            int r1 = r0.f
            int r1 = r1 + r9
            r0.f = r1
            return r2
        L3e:
            return r3
        L3f:
            r1 = move-exception
            goto L43
        L41:
            r1 = move-exception
            goto L5c
        L43:
            boolean r2 = r0.y1
            if (r2 == 0) goto L53
            j9c r2 = r0.o
            r2.getClass()
            int r2 = r2.a
            if (r2 == 0) goto L53
            r2 = 5003(0x138b, float:7.01E-42)
            goto L55
        L53:
            r2 = 5002(0x138a, float:7.009E-42)
        L55:
            boolean r3 = r1.b
            androidx.media3.exoplayer.ExoPlaybackException r0 = r0.g(r1, r14, r3, r2)
            throw r0
        L5c:
            xu5 r2 = r0.a2
            boolean r3 = r0.y1
            if (r3 == 0) goto L6e
            j9c r3 = r0.o
            r3.getClass()
            int r3 = r3.a
            if (r3 == 0) goto L6e
            r3 = 5004(0x138c, float:7.012E-42)
            goto L70
        L6e:
            r3 = 5001(0x1389, float:7.008E-42)
        L70:
            boolean r4 = r1.b
            androidx.media3.exoplayer.ExoPlaybackException r0 = r0.g(r1, r2, r4, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m28.l0(long, long, j28, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, xu5):boolean");
    }

    @Override // defpackage.qi0
    public final boolean n() {
        if (this.L1) {
            c54 c54Var = (c54) this.W1;
            if (!c54Var.l() || (c54Var.V && !c54Var.j())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.x28
    public final void o0() throws IllegalStateException, ExoPlaybackException {
        try {
            c54 c54Var = (c54) this.W1;
            if (!c54Var.V && c54Var.l() && c54Var.c()) {
                c54Var.p();
                c54Var.V = true;
            }
        } catch (AudioSink$WriteException e) {
            throw g(e, e.c, e.b, this.y1 ? 5003 : 5002);
        }
    }

    @Override // defpackage.x28, defpackage.qi0
    public final boolean p() {
        return ((c54) this.W1).j() || super.p();
    }

    @Override // defpackage.x28, defpackage.qi0
    public final void q() {
        qe4 qe4Var = this.V1;
        this.e2 = true;
        this.a2 = null;
        try {
            ((c54) this.W1).d();
            try {
                super.q();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.q();
                throw th;
            } finally {
            }
        }
    }

    @Override // defpackage.qi0
    public final void r(boolean z, boolean z2) throws IllegalStateException {
        l24 l24Var = new l24(1);
        this.P1 = l24Var;
        qe4 qe4Var = this.V1;
        Handler handler = (Handler) qe4Var.b;
        if (handler != null) {
            handler.post(new p50(qe4Var, l24Var, 0));
        }
        j9c j9cVar = this.o;
        j9cVar.getClass();
        boolean z3 = j9cVar.b;
        a60 a60Var = this.W1;
        if (z3) {
            c54 c54Var = (c54) a60Var;
            c54Var.getClass();
            oyb.k(oze.a >= 21);
            oyb.k(c54Var.Z);
            if (!c54Var.d0) {
                c54Var.d0 = true;
                c54Var.d();
            }
        } else {
            c54 c54Var2 = (c54) a60Var;
            if (c54Var2.d0) {
                c54Var2.d0 = false;
                c54Var2.d();
            }
        }
        cza czaVar = this.Y;
        czaVar.getClass();
        c54 c54Var3 = (c54) a60Var;
        c54Var3.r = czaVar;
        z7e z7eVar = this.Z;
        z7eVar.getClass();
        c54Var3.i.J = z7eVar;
    }

    @Override // defpackage.x28, defpackage.qi0
    public final void s(long j, boolean z) throws IllegalStateException, ExoPlaybackException {
        super.s(j, z);
        ((c54) this.W1).d();
        this.c2 = j;
        this.f2 = false;
        this.d2 = true;
    }

    @Override // defpackage.qi0
    public final void t() {
        y20 y20Var;
        a30 a30Var = ((c54) this.W1).y;
        if (a30Var == null || !a30Var.a) {
            return;
        }
        a30Var.w0 = null;
        int i = oze.a;
        Context context = (Context) a30Var.b;
        if (i >= 23 && (y20Var = (y20) a30Var.X) != null) {
            x20.b(context, y20Var);
        }
        an anVar = (an) a30Var.Y;
        if (anVar != null) {
            context.unregisterReceiver(anVar);
        }
        z20 z20Var = (z20) a30Var.Z;
        if (z20Var != null) {
            z20Var.a.unregisterContentObserver(z20Var);
        }
        a30Var.a = false;
    }

    @Override // defpackage.qi0
    public final void u() throws IllegalStateException {
        a60 a60Var = this.W1;
        this.f2 = false;
        try {
            try {
                J();
                n0();
                zn4 zn4Var = this.U0;
                if (zn4Var != null) {
                    zn4Var.f(null);
                }
                this.U0 = null;
            } catch (Throwable th) {
                zn4 zn4Var2 = this.U0;
                if (zn4Var2 != null) {
                    zn4Var2.f(null);
                }
                this.U0 = null;
                throw th;
            }
        } finally {
            if (this.e2) {
                this.e2 = false;
                ((c54) a60Var).r();
            }
        }
    }

    @Override // defpackage.x28
    public final boolean u0(xu5 xu5Var) {
        j9c j9cVar = this.o;
        j9cVar.getClass();
        if (j9cVar.a != 0) {
            int iZ0 = z0(xu5Var);
            if ((iZ0 & 512) != 0) {
                j9c j9cVar2 = this.o;
                j9cVar2.getClass();
                if (j9cVar2.a == 2 || (iZ0 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 || (xu5Var.E == 0 && xu5Var.F == 0)) {
                    return true;
                }
            }
        }
        return ((c54) this.W1).f(xu5Var) != 0;
    }

    @Override // defpackage.qi0
    public final void v() throws IllegalStateException {
        ((c54) this.W1).o();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    @Override // defpackage.x28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int v0(defpackage.pv0 r14, defpackage.xu5 r15) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m28.v0(pv0, xu5):int");
    }

    @Override // defpackage.qi0
    public final void w() throws IllegalStateException {
        B0();
        c54 c54Var = (c54) this.W1;
        c54Var.Y = false;
        if (c54Var.l()) {
            n60 n60Var = c54Var.i;
            n60Var.d();
            if (n60Var.y == -9223372036854775807L) {
                l60 l60Var = n60Var.f;
                l60Var.getClass();
                l60Var.a();
            } else {
                n60Var.A = n60Var.b();
                if (!c54.m(c54Var.w)) {
                    return;
                }
            }
            c54Var.w.pause();
        }
    }

    public final int z0(xu5 xu5Var) {
        a50 a50VarE = ((c54) this.W1).e(xu5Var);
        if (!a50VarE.a) {
            return 0;
        }
        int i = a50VarE.b ? 1536 : 512;
        return a50VarE.c ? i | 2048 : i;
    }
}
