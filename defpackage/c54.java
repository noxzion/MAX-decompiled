package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class c54 implements a60 {
    public static final Object m0 = new Object();
    public static ExecutorService n0;
    public static int o0;
    public k20 A;
    public u44 B;
    public u44 C;
    public wxa D;
    public boolean E;
    public ByteBuffer F;
    public int G;
    public long H;
    public long I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public boolean N;
    public long O;
    public float P;
    public ByteBuffer Q;
    public int R;
    public ByteBuffer S;
    public byte[] T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final Context a;
    public int a0;
    public final it4 b;
    public qb0 b0;
    public final boolean c;
    public i30 c0;
    public final h12 d;
    public boolean d0;
    public final dse e;
    public long e0;
    public final e8c f;
    public long f0;
    public final e8c g;
    public boolean g0;
    public final ga3 h;
    public boolean h0;
    public final n60 i;
    public Looper i0;
    public final ArrayDeque j;
    public long j0;
    public final boolean k;
    public long k0;
    public int l;
    public Handler l0;
    public a54 m;
    public final x44 n;
    public final x44 o;
    public final m54 p;
    public final b2b q;
    public cza r;
    public lhd s;
    public s44 t;
    public s44 u;
    public f50 v;
    public AudioTrack w;
    public w20 x;
    public a30 y;
    public w44 z;

    public c54(q44 q44Var) {
        w20 w20VarB;
        Context context = (Context) q44Var.d;
        this.a = context;
        k20 k20Var = k20.g;
        this.A = k20Var;
        if (context != null) {
            w20 w20Var = w20.c;
            int i = oze.a;
            w20VarB = w20.b(context, k20Var, null);
        } else {
            w20VarB = (w20) q44Var.e;
        }
        this.x = w20VarB;
        this.b = (it4) q44Var.f;
        int i2 = oze.a;
        this.c = i2 >= 21 && q44Var.a;
        this.k = i2 >= 23 && q44Var.b;
        this.l = 0;
        this.p = (m54) q44Var.g;
        b2b b2bVar = (b2b) q44Var.h;
        b2bVar.getClass();
        this.q = b2bVar;
        ga3 ga3Var = new ga3(false, 1);
        this.h = ga3Var;
        ga3Var.g();
        this.i = new n60(new c9(8, this));
        h12 h12Var = new h12();
        this.d = h12Var;
        dse dseVar = new dse();
        dseVar.m = oze.f;
        this.e = dseVar;
        lle lleVar = new lle();
        po5 po5Var = ws6.b;
        Object[] objArr = {lleVar, h12Var, dseVar};
        e07.n(3, objArr);
        this.f = ws6.h(3, objArr);
        this.g = ws6.n(new kle());
        this.P = 1.0f;
        this.a0 = 0;
        this.b0 = new qb0();
        wxa wxaVar = wxa.d;
        this.C = new u44(wxaVar, 0L, 0L);
        this.D = wxaVar;
        this.E = false;
        this.j = new ArrayDeque();
        this.n = new x44(1);
        this.o = new x44(1);
    }

    public static boolean m(AudioTrack audioTrack) {
        return oze.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(long r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = 1
            boolean r2 = r16.t()
            r3 = 4
            r4 = 1610612736(0x60000000, float:3.689349E19)
            r5 = 22
            r6 = 1342177280(0x50000000, float:8.589935E9)
            r7 = 21
            boolean r8 = r0.c
            it4 r9 = r0.b
            if (r2 != 0) goto L5b
            boolean r2 = r0.d0
            if (r2 != 0) goto L55
            s44 r2 = r0.u
            int r10 = r2.c
            if (r10 != 0) goto L55
            xu5 r2 = r2.a
            int r2 = r2.D
            if (r8 == 0) goto L33
            int r10 = defpackage.oze.a
            if (r2 == r7) goto L55
            if (r2 == r6) goto L55
            if (r2 == r5) goto L55
            if (r2 == r4) goto L55
            if (r2 != r3) goto L33
            goto L55
        L33:
            wxa r2 = r0.D
            r9.getClass()
            float r10 = r2.a
            java.lang.Object r11 = r9.c
            qld r11 = (defpackage.qld) r11
            float r12 = r11.c
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 == 0) goto L48
            r11.c = r10
            r11.i = r1
        L48:
            float r10 = r11.d
            float r12 = r2.b
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L57
            r11.d = r12
            r11.i = r1
            goto L57
        L55:
            wxa r2 = defpackage.wxa.d
        L57:
            r0.D = r2
        L59:
            r11 = r2
            goto L5e
        L5b:
            wxa r2 = defpackage.wxa.d
            goto L59
        L5e:
            boolean r2 = r0.d0
            if (r2 != 0) goto L84
            s44 r2 = r0.u
            int r10 = r2.c
            if (r10 != 0) goto L84
            xu5 r2 = r2.a
            int r2 = r2.D
            if (r8 == 0) goto L7b
            int r8 = defpackage.oze.a
            if (r2 == r7) goto L84
            if (r2 == r6) goto L84
            if (r2 == r5) goto L84
            if (r2 == r4) goto L84
            if (r2 != r3) goto L7b
            goto L84
        L7b:
            boolean r2 = r0.E
            java.lang.Object r3 = r9.b
            ggd r3 = (defpackage.ggd) r3
            r3.o = r2
            goto L85
        L84:
            r2 = 0
        L85:
            r0.E = r2
            java.util.ArrayDeque r2 = r0.j
            u44 r3 = new u44
            r4 = 0
            r6 = r17
            long r12 = java.lang.Math.max(r4, r6)
            s44 r4 = r0.u
            long r5 = r16.h()
            int r4 = r4.e
            long r14 = defpackage.oze.Y(r4, r5)
            r10 = r3
            r10.<init>(r11, r12, r14)
            r2.add(r3)
            s44 r2 = r0.u
            f50 r2 = r2.i
            r0.v = r2
            r2.b()
            lhd r2 = r0.s
            if (r2 == 0) goto Lc9
            boolean r0 = r0.E
            java.lang.Object r2 = r2.b
            m28 r2 = (defpackage.m28) r2
            qe4 r2 = r2.V1
            java.lang.Object r3 = r2.b
            android.os.Handler r3 = (android.os.Handler) r3
            if (r3 == 0) goto Lc9
            t50 r4 = new t50
            r4.<init>(r2, r0, r1)
            r3.post(r4)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c54.a(long):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.xu5 r28, int[] r29) throws androidx.media3.exoplayer.audio.AudioSink$ConfigurationException {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c54.b(xu5, int[]):void");
    }

    public final boolean c() throws Exception {
        if (!this.v.f()) {
            ByteBuffer byteBuffer = this.S;
            if (byteBuffer == null) {
                return true;
            }
            u(Long.MIN_VALUE, byteBuffer);
            return this.S == null;
        }
        this.v.h();
        q(Long.MIN_VALUE);
        if (!this.v.e()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.S;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    public final void d() throws IllegalStateException {
        w44 w44Var;
        if (l()) {
            this.H = 0L;
            this.I = 0L;
            this.J = 0L;
            this.K = 0L;
            this.h0 = false;
            this.L = 0;
            this.C = new u44(this.D, 0L, 0L);
            this.O = 0L;
            this.B = null;
            this.j.clear();
            this.Q = null;
            this.R = 0;
            this.S = null;
            this.W = false;
            this.V = false;
            this.X = false;
            this.F = null;
            this.G = 0;
            this.e.o = 0L;
            f50 f50Var = this.u.i;
            this.v = f50Var;
            f50Var.b();
            AudioTrack audioTrack = this.i.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.w.pause();
            }
            if (m(this.w)) {
                a54 a54Var = this.m;
                a54Var.getClass();
                a54Var.b(this.w);
            }
            int i = oze.a;
            if (i < 21 && !this.Z) {
                this.a0 = 0;
            }
            s44 s44Var = this.u;
            z50 z50Var = new z50(s44Var.g, s44Var.e, s44Var.f, s44Var.h, s44Var.l, s44Var.c == 1);
            s44 s44Var2 = this.t;
            if (s44Var2 != null) {
                this.u = s44Var2;
                this.t = null;
            }
            n60 n60Var = this.i;
            n60Var.d();
            n60Var.c = null;
            n60Var.f = null;
            if (i >= 24 && (w44Var = this.z) != null) {
                w44Var.c();
                this.z = null;
            }
            AudioTrack audioTrack2 = this.w;
            ga3 ga3Var = this.h;
            lhd lhdVar = this.s;
            ga3Var.c();
            Handler handler = new Handler(Looper.myLooper());
            synchronized (m0) {
                try {
                    if (n0 == null) {
                        n0 = Executors.newSingleThreadExecutor(new v93(2, "ExoPlayer:AudioTrackReleaseThread"));
                    }
                    o0++;
                    n0.execute(new co1(audioTrack2, lhdVar, handler, z50Var, ga3Var, 3));
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.w = null;
        }
        this.o.b = null;
        this.n.b = null;
        this.j0 = 0L;
        this.k0 = 0L;
        Handler handler2 = this.l0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final a50 e(xu5 xu5Var) {
        int i;
        boolean zBooleanValue;
        AudioManager audioManager;
        if (this.g0) {
            return a50.d;
        }
        k20 k20Var = this.A;
        b2b b2bVar = this.q;
        b2bVar.getClass();
        xu5Var.getClass();
        k20Var.getClass();
        int i2 = oze.a;
        if (i2 < 29 || (i = xu5Var.C) == -1) {
            return a50.d;
        }
        Boolean bool = (Boolean) b2bVar.c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = (Context) b2bVar.b;
            if (context == null || (audioManager = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)) == null) {
                b2bVar.c = Boolean.FALSE;
            } else {
                String parameters = audioManager.getParameters("offloadVariableRateSupported");
                b2bVar.c = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            }
            zBooleanValue = ((Boolean) b2bVar.c).booleanValue();
        }
        String str = xu5Var.n;
        str.getClass();
        int iB = c49.b(str, xu5Var.j);
        if (iB == 0 || i2 < oze.r(iB)) {
            return a50.d;
        }
        int iT = oze.t(xu5Var.B);
        if (iT == 0) {
            return a50.d;
        }
        try {
            AudioFormat audioFormatS = oze.s(i, iT, iB);
            return i2 >= 31 ? k44.a(audioFormatS, (AudioAttributes) k20Var.b().b, zBooleanValue) : j44.a(audioFormatS, (AudioAttributes) k20Var.b().b, zBooleanValue);
        } catch (IllegalArgumentException unused) {
            return a50.d;
        }
    }

    public final int f(xu5 xu5Var) {
        n();
        if (!"audio/raw".equals(xu5Var.n)) {
            return this.x.d(this.A, xu5Var) != null ? 2 : 0;
        }
        int i = xu5Var.D;
        if (oze.L(i)) {
            return (i == 2 || (this.c && i == 4)) ? 2 : 1;
        }
        us8.l(i, "Invalid PCM encoding: ");
        return 0;
    }

    public final long g() {
        return this.u.c == 0 ? this.H / r0.b : this.I;
    }

    public final long h() {
        s44 s44Var = this.u;
        if (s44Var.c != 0) {
            return this.K;
        }
        long j = this.J;
        long j2 = s44Var.d;
        int i = oze.a;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0106, code lost:
    
        if (r9.b() == 0) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(java.nio.ByteBuffer r25, long r26, int r28) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c54.i(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean j() {
        return l() && !(oze.a >= 29 && this.w.isOffloadedPlayback() && this.X) && this.i.c(h());
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k() throws androidx.media3.exoplayer.audio.AudioSink$InitializationException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c54.k():boolean");
    }

    public final boolean l() {
        return this.w != null;
    }

    public final void n() {
        Context context;
        w20 w20VarC;
        y20 y20Var;
        if (this.y != null || (context = this.a) == null) {
            return;
        }
        this.i0 = Looper.myLooper();
        a30 a30Var = new a30(context, new r34(1, this), this.A, this.c0);
        this.y = a30Var;
        if (a30Var.a) {
            w20VarC = (w20) a30Var.w0;
            w20VarC.getClass();
        } else {
            a30Var.a = true;
            z20 z20Var = (z20) a30Var.Z;
            if (z20Var != null) {
                z20Var.a.registerContentObserver(z20Var.b, false, z20Var);
            }
            int i = oze.a;
            Handler handler = (Handler) a30Var.o;
            Context context2 = (Context) a30Var.b;
            if (i >= 23 && (y20Var = (y20) a30Var.X) != null) {
                x20.a(context2, y20Var, handler);
            }
            an anVar = (an) a30Var.Y;
            w20VarC = w20.c(context2, anVar != null ? context2.registerReceiver(anVar, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler) : null, (k20) a30Var.y0, (i30) a30Var.x0);
            a30Var.w0 = w20VarC;
        }
        this.x = w20VarC;
    }

    public final void o() throws IllegalStateException {
        this.Y = true;
        if (l()) {
            n60 n60Var = this.i;
            if (n60Var.y != -9223372036854775807L) {
                n60Var.J.getClass();
                n60Var.y = oze.S(SystemClock.elapsedRealtime());
            }
            l60 l60Var = n60Var.f;
            l60Var.getClass();
            l60Var.a();
            this.w.play();
        }
    }

    public final void p() throws IllegalStateException {
        if (this.W) {
            return;
        }
        this.W = true;
        long jH = h();
        n60 n60Var = this.i;
        n60Var.A = n60Var.b();
        n60Var.J.getClass();
        n60Var.y = oze.S(SystemClock.elapsedRealtime());
        n60Var.B = jH;
        if (m(this.w)) {
            this.X = false;
        }
        this.w.stop();
        this.G = 0;
    }

    public final void q(long j) throws Exception {
        ByteBuffer byteBufferD;
        if (!this.v.f()) {
            ByteBuffer byteBuffer = this.Q;
            if (byteBuffer == null) {
                byteBuffer = k50.a;
            }
            u(j, byteBuffer);
            return;
        }
        while (!this.v.e()) {
            do {
                byteBufferD = this.v.d();
                if (byteBufferD.hasRemaining()) {
                    u(j, byteBufferD);
                } else {
                    ByteBuffer byteBuffer2 = this.Q;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.v.i(this.Q);
                    }
                }
            } while (!byteBufferD.hasRemaining());
            return;
        }
    }

    public final void r() throws IllegalStateException {
        d();
        po5 po5VarListIterator = this.f.listIterator(0);
        while (po5VarListIterator.hasNext()) {
            ((k50) po5VarListIterator.next()).reset();
        }
        po5 po5VarListIterator2 = this.g.listIterator(0);
        while (po5VarListIterator2.hasNext()) {
            ((k50) po5VarListIterator2.next()).reset();
        }
        f50 f50Var = this.v;
        if (f50Var != null) {
            f50Var.j();
        }
        this.Y = false;
        this.g0 = false;
    }

    public final void s() {
        if (l()) {
            try {
                this.w.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.D.a).setPitch(this.D.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                ez3.k0("Failed to set playback params", e);
            }
            wxa wxaVar = new wxa(this.w.getPlaybackParams().getSpeed(), this.w.getPlaybackParams().getPitch());
            this.D = wxaVar;
            float f = wxaVar.a;
            n60 n60Var = this.i;
            n60Var.j = f;
            l60 l60Var = n60Var.f;
            if (l60Var != null) {
                l60Var.a();
            }
            n60Var.d();
        }
    }

    public final boolean t() {
        s44 s44Var = this.u;
        return s44Var != null && s44Var.j && oze.a >= 23;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(long r13, java.nio.ByteBuffer r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c54.u(long, java.nio.ByteBuffer):void");
    }
}
