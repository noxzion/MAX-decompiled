package defpackage;

import android.media.MediaMuxer;
import android.net.Uri;
import android.util.Size;
import android.view.Surface;
import androidx.camera.video.internal.audio.AudioSourceAccessException;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class y5c implements d7f {
    public static final Set h0 = Collections.unmodifiableSet(EnumSet.of(x5c.b, x5c.c));
    public static final Set i0 = Collections.unmodifiableSet(EnumSet.of(x5c.a, x5c.o, x5c.w0, x5c.Z, x5c.x0));
    public static final v2b j0;
    public static final mb0 k0;
    public static final z90 l0;
    public static final RuntimeException m0;
    public static final hs1 n0;
    public static final ryc o0;
    public static final int p0;
    public static final long q0;
    public Surface A;
    public Surface B;
    public MediaMuxer C;
    public final k96 D;
    public d60 E;
    public hx4 F;
    public r34 G;
    public xx4 H;
    public r34 I;
    public Uri J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public int S;
    public Throwable T;
    public xw4 U;
    public final ci9 V;
    public Throwable W;
    public boolean X;
    public ScheduledFuture Y;
    public boolean Z;
    public final k96 a;
    public vj4 a0;
    public final k96 b;
    public vj4 b0;
    public final Executor c;
    public double c0;
    public final Executor d;
    public boolean d0;
    public final ryc e;
    public ug4 e0;
    public final hs1 f;
    public int f0;
    public final hs1 g;
    public int g0;
    public final Object h = new Object();
    public final boolean i;
    public final int j;
    public x5c k;
    public x5c l;
    public int m;
    public na0 n;
    public na0 o;
    public long p;
    public na0 q;
    public boolean r;
    public cb0 s;
    public cb0 t;
    public nb0 u;
    public final ArrayList v;
    public Integer w;
    public Integer x;
    public y4e y;
    public kje z;

    static {
        ma0 ma0Var = ma0.f;
        v2b v2bVarJ = v2b.j(Arrays.asList(ma0Var, ma0.e, ma0.d), new k90(ma0Var, 1));
        j0 = v2bVarJ;
        lb0 lb0VarA = mb0.a();
        lb0VarA.a = v2bVarJ;
        lb0VarA.d = -1;
        mb0 mb0VarA = lb0VarA.a();
        k0 = mb0VarA;
        jg8 jg8VarA = z90.a();
        jg8VarA.o = -1;
        jg8VarA.c = mb0VarA;
        l0 = jg8VarA.i();
        m0 = new RuntimeException("The video frame producer became inactive before any data was received.");
        n0 = new hs1();
        o0 = new ryc(pa2.u());
        p0 = 3;
        q0 = 1000L;
    }

    public y5c(ExecutorService executorService, z90 z90Var, hs1 hs1Var, hs1 hs1Var2) {
        this.i = xf4.a.j(EncoderNotUsePersistentInputSurfaceQuirk.class) != null;
        this.k = x5c.a;
        this.l = null;
        this.m = 0;
        this.n = null;
        this.o = null;
        this.p = 0L;
        this.q = null;
        this.r = false;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = new ArrayList();
        this.w = null;
        this.x = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.f0 = 1;
        this.J = Uri.EMPTY;
        this.K = 0L;
        this.L = 0L;
        this.M = Long.MAX_VALUE;
        this.N = Long.MAX_VALUE;
        this.O = Long.MAX_VALUE;
        this.P = Long.MAX_VALUE;
        this.Q = 0L;
        this.R = 0L;
        this.S = 1;
        this.T = null;
        this.U = null;
        this.V = new ci9(60, (hs1) null);
        this.W = null;
        this.X = false;
        this.g0 = 3;
        this.Y = null;
        this.Z = false;
        this.b0 = null;
        this.c0 = 0.0d;
        this.d0 = false;
        this.e0 = null;
        this.c = executorService;
        Executor executorU = executorService == null ? pa2.u() : executorService;
        this.d = executorU;
        ryc rycVar = new ryc(executorU);
        this.e = rycVar;
        mb0 mb0VarA = z90Var.a;
        n80 n80Var = z90Var.b;
        Integer numValueOf = Integer.valueOf(z90Var.c);
        if (z90Var.a.d == -1) {
            xe9 xe9Var = new xe9(20);
            if (mb0VarA == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            lb0 lb0Var = new lb0();
            lb0Var.a = mb0VarA.a;
            lb0Var.b = mb0VarA.b;
            lb0Var.c = mb0VarA.c;
            lb0Var.d = Integer.valueOf(mb0VarA.d);
            xe9Var.accept(lb0Var);
            mb0VarA = lb0Var.a();
        }
        String strConcat = mb0VarA == null ? " videoSpec" : "";
        strConcat = n80Var == null ? strConcat.concat(" audioSpec") : strConcat;
        if (!strConcat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
        this.D = new k96(new z90(mb0VarA, n80Var, numValueOf.intValue()));
        this.j = 0;
        this.a = new k96(new ua0(this.m, m(this.k), null));
        this.b = new k96(Boolean.FALSE);
        this.f = hs1Var;
        this.g = hs1Var2;
        this.a0 = new vj4(hs1Var, rycVar, executorU);
    }

    public static Object l(k96 k96Var) {
        try {
            return k96Var.m().get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public static int m(x5c x5cVar) {
        return (x5cVar == x5c.X || (x5cVar == x5c.Z && ((DeactivateEncoderSurfaceBeforeStopEncoderQuirk) xf4.a.j(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class)) == null)) ? 1 : 2;
    }

    public static boolean p(a6c a6cVar, na0 na0Var) {
        return na0Var != null && a6cVar.c == na0Var.B0;
    }

    public static void r(hx4 hx4Var) {
        if (hx4Var instanceof xx4) {
            xx4 xx4Var = (xx4) hx4Var;
            xx4Var.h.execute(new lx4(xx4Var, 5));
        }
    }

    public final void A(Surface surface) {
        int iHashCode;
        if (this.A == surface) {
            return;
        }
        this.A = surface;
        synchronized (this.h) {
            if (surface != null) {
                try {
                    iHashCode = surface.hashCode();
                } finally {
                }
            } else {
                iHashCode = 0;
            }
            if (this.m != iHashCode) {
                this.m = iHashCode;
                this.a.v(new ua0(iHashCode, m(this.k), this.s));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(defpackage.x5c r4) {
        /*
            r3 = this;
            x5c r0 = r3.k
            if (r0 == r4) goto L62
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r4)
            java.util.Set r0 = defpackage.y5c.h0
            boolean r1 = r0.contains(r4)
            if (r1 == 0) goto L43
            x5c r1 = r3.k
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L4a
            java.util.Set r0 = defpackage.y5c.i0
            x5c r1 = r3.k
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L2d
            x5c r0 = r3.k
            r3.l = r0
            int r0 = m(r0)
            goto L4b
        L2d:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid state transition. Should not be transitioning to a PENDING state from state "
            r0.<init>(r1)
            x5c r3 = r3.k
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L43:
            x5c r0 = r3.l
            if (r0 == 0) goto L4a
            r0 = 0
            r3.l = r0
        L4a:
            r0 = 0
        L4b:
            r3.k = r4
            if (r0 != 0) goto L53
            int r0 = m(r4)
        L53:
            int r4 = r3.m
            cb0 r1 = r3.s
            ua0 r2 = new ua0
            r2.<init>(r4, r0, r1)
            k96 r3 = r3.a
            r3.v(r2)
            return
        L62:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempted to transition to state "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = ", but Recorder is already in state "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5c.B(x5c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:19:0x003f, B:20:0x0043, B:21:0x004b, B:23:0x0051, B:26:0x0060, B:30:0x006d, B:33:0x0087, B:35:0x0096, B:40:0x00a3, B:54:0x00b9, B:55:0x00c3, B:57:0x00c7, B:58:0x00cf, B:60:0x00ec, B:61:0x00fc, B:62:0x0108, B:64:0x010e, B:69:0x011d), top: B:85:0x0020, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:19:0x003f, B:20:0x0043, B:21:0x004b, B:23:0x0051, B:26:0x0060, B:30:0x006d, B:33:0x0087, B:35:0x0096, B:40:0x00a3, B:54:0x00b9, B:55:0x00c3, B:57:0x00c7, B:58:0x00cf, B:60:0x00ec, B:61:0x00fc, B:62:0x0108, B:64:0x010e, B:69:0x011d), top: B:85:0x0020, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e A[Catch: all -> 0x005d, LOOP:2: B:62:0x0108->B:64:0x010e, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:14:0x0020, B:15:0x002b, B:17:0x0031, B:19:0x003f, B:20:0x0043, B:21:0x004b, B:23:0x0051, B:26:0x0060, B:30:0x006d, B:33:0x0087, B:35:0x0096, B:40:0x00a3, B:54:0x00b9, B:55:0x00c3, B:57:0x00c7, B:58:0x00cf, B:60:0x00ec, B:61:0x00fc, B:62:0x0108, B:64:0x010e, B:69:0x011d), top: B:85:0x0020, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(defpackage.na0 r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5c.C(na0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(defpackage.na0 r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5c.D(na0):void");
    }

    public final void E(na0 na0Var, boolean z) {
        if (this.q != null) {
            throw new AssertionError("Attempted to start a new recording while another was in progress.");
        }
        re5 re5Var = na0Var.w0;
        if (re5Var.a.a > 0) {
            this.Q = Math.round(r1.a * 0.95d);
        } else {
            this.Q = 0L;
        }
        l90 l90Var = re5Var.a;
        if (l90Var.b > 0) {
            this.R = TimeUnit.MILLISECONDS.toNanos(l90Var.b);
        } else {
            this.R = 0L;
        }
        this.q = na0Var;
        int iT = hr1.t(this.f0);
        boolean z2 = na0Var.z0;
        if (iT != 0) {
            if (iT == 1) {
                this.f0 = z2 ? 4 : 3;
            } else if (iT == 2 || iT == 3 || iT == 4 || iT == 5) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state ".concat(m4b.n(this.f0)));
            }
        } else if (z2) {
            if (((z90) l(this.D)).b.e == 0) {
                throw new AssertionError("The Recorder doesn't support recording with audio");
            }
            try {
                if (!this.q.A0 || this.H == null) {
                    D(na0Var);
                }
                this.f0 = 4;
            } catch (AudioSourceAccessException | InvalidConfigException e) {
                this.f0 = e instanceof InvalidConfigException ? 5 : 6;
                this.W = e;
            }
        }
        G(na0Var, false);
        if (n()) {
            d60 d60Var = this.E;
            d60Var.a.execute(new b60(d60Var, na0Var.Y.get(), 0));
            this.H.k();
        }
        ((xx4) this.F).k();
        na0 na0Var2 = this.q;
        na0Var2.n(new d8f(na0Var2.w0, k()));
        if (z) {
            t(na0Var);
        }
    }

    public final void F(na0 na0Var, long j, int i, Exception exc) throws Exception {
        if (this.q != na0Var || this.r) {
            return;
        }
        this.r = true;
        this.S = i;
        this.T = exc;
        if (n()) {
            while (true) {
                ci9 ci9Var = this.V;
                if (ci9Var.g()) {
                    break;
                } else {
                    ci9Var.d();
                }
            }
            xx4 xx4Var = this.H;
            xx4Var.q.getClass();
            xx4Var.h.execute(new ox4(0, j, xhd.m(), xx4Var));
        }
        xw4 xw4Var = this.U;
        if (xw4Var != null) {
            xw4Var.close();
            this.U = null;
        }
        if (this.g0 != 2) {
            pzb pzbVar = new pzb(2, this.F);
            this.Y = pa2.A().schedule(new hg9(this.e, 28, pzbVar), 1000L, TimeUnit.MILLISECONDS);
        } else {
            r(this.F);
        }
        xx4 xx4Var2 = (xx4) this.F;
        xx4Var2.q.getClass();
        xx4Var2.h.execute(new ox4(0, j, xhd.m(), xx4Var2));
    }

    public final void G(final na0 na0Var, boolean z) {
        ArrayList arrayList = this.v;
        if (!arrayList.isEmpty()) {
            og7 og7VarB = ct0.b(arrayList);
            if (!og7VarB.isDone()) {
                og7VarB.cancel(true);
            }
            arrayList.clear();
        }
        final int i = 0;
        arrayList.add(hwf.f(new tn1(this) { // from class: r5c
            public final /* synthetic */ y5c b;

            {
                this.b = this;
            }

            @Override // defpackage.tn1
            public final String z(sn1 sn1Var) {
                switch (i) {
                    case 0:
                        y5c y5cVar = this.b;
                        hx4 hx4Var = y5cVar.F;
                        ul7 ul7Var = new ul7(false, y5cVar, sn1Var, na0Var);
                        ryc rycVar = y5cVar.e;
                        xx4 xx4Var = (xx4) hx4Var;
                        synchronized (xx4Var.b) {
                            xx4Var.r = ul7Var;
                            xx4Var.s = rycVar;
                        }
                        return "videoEncodingFuture";
                    default:
                        y5c y5cVar2 = this.b;
                        y5cVar2.getClass();
                        cv1 cv1Var = new cv1(y5cVar2, 4, sn1Var);
                        d60 d60Var = y5cVar2.E;
                        ryc rycVar2 = y5cVar2.e;
                        d60Var.a.execute(new g5(d60Var, rycVar2, new f2b(y5cVar2, 3, cv1Var), 3));
                        xx4 xx4Var2 = y5cVar2.H;
                        b0d b0dVar = new b0d(12, y5cVar2, sn1Var, cv1Var, na0Var, false);
                        synchronized (xx4Var2.b) {
                            xx4Var2.r = b0dVar;
                            xx4Var2.s = rycVar2;
                        }
                        return "audioEncodingFuture";
                }
            }
        }));
        if (n() && !z) {
            final int i2 = 1;
            arrayList.add(hwf.f(new tn1(this) { // from class: r5c
                public final /* synthetic */ y5c b;

                {
                    this.b = this;
                }

                @Override // defpackage.tn1
                public final String z(sn1 sn1Var) {
                    switch (i2) {
                        case 0:
                            y5c y5cVar = this.b;
                            hx4 hx4Var = y5cVar.F;
                            ul7 ul7Var = new ul7(false, y5cVar, sn1Var, na0Var);
                            ryc rycVar = y5cVar.e;
                            xx4 xx4Var = (xx4) hx4Var;
                            synchronized (xx4Var.b) {
                                xx4Var.r = ul7Var;
                                xx4Var.s = rycVar;
                            }
                            return "videoEncodingFuture";
                        default:
                            y5c y5cVar2 = this.b;
                            y5cVar2.getClass();
                            cv1 cv1Var = new cv1(y5cVar2, 4, sn1Var);
                            d60 d60Var = y5cVar2.E;
                            ryc rycVar2 = y5cVar2.e;
                            d60Var.a.execute(new g5(d60Var, rycVar2, new f2b(y5cVar2, 3, cv1Var), 3));
                            xx4 xx4Var2 = y5cVar2.H;
                            b0d b0dVar = new b0d(12, y5cVar2, sn1Var, cv1Var, na0Var, false);
                            synchronized (xx4Var2.b) {
                                xx4Var2.r = b0dVar;
                                xx4Var2.s = rycVar2;
                            }
                            return "audioEncodingFuture";
                    }
                }
            }));
        }
        ct0.a(ct0.b(arrayList), new nfc(24, this), pa2.j());
    }

    public final void H() {
        na0 na0Var = this.q;
        if (na0Var != null) {
            na0Var.n(new e8f(na0Var.w0, k()));
        }
    }

    public final void I(x5c x5cVar) {
        if (!h0.contains(this.k)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.k);
        }
        if (!i0.contains(x5cVar)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + x5cVar);
        }
        if (this.l != x5cVar) {
            this.l = x5cVar;
            this.a.v(new ua0(this.m, m(x5cVar), this.s));
        }
    }

    public final void J(xw4 xw4Var, na0 na0Var) {
        long size = xw4Var.size() + this.K;
        long j = this.Q;
        if (j != 0 && size > j) {
            String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.Q));
            s(na0Var, 2, null);
            return;
        }
        long jY = xw4Var.Y();
        long j2 = this.N;
        if (j2 == Long.MAX_VALUE) {
            this.N = jY;
            String.format("First audio time: %d (%s)", Long.valueOf(jY), e07.I(this.N));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(jY - Math.min(this.M, j2));
            e07.p("There should be a previous data for adjusting the duration.", this.P != Long.MAX_VALUE);
            long nanos2 = timeUnit.toNanos(jY - this.P) + nanos;
            long j3 = this.R;
            if (j3 != 0 && nanos2 > j3) {
                String.format("Audio data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.R));
                s(na0Var, 9, null);
                return;
            }
        }
        this.C.writeSampleData(this.w.intValue(), xw4Var.r(), xw4Var.F());
        this.K = size;
        this.P = jY;
    }

    public final void K(xw4 xw4Var, na0 na0Var) {
        if (this.x == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = xw4Var.size() + this.K;
        long j = this.Q;
        long j2 = 0;
        if (j != 0 && size > j) {
            String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.Q));
            s(na0Var, 2, null);
            return;
        }
        long jY = xw4Var.Y();
        long j3 = this.M;
        if (j3 == Long.MAX_VALUE) {
            this.M = jY;
            String.format("First video time: %d (%s)", Long.valueOf(jY), e07.I(this.M));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(jY - Math.min(j3, this.N));
            e07.p("There should be a previous data for adjusting the duration.", this.O != Long.MAX_VALUE);
            long nanos2 = timeUnit.toNanos(jY - this.O) + nanos;
            long j4 = this.R;
            if (j4 != 0 && nanos2 > j4) {
                String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.R));
                s(na0Var, 9, null);
                return;
            }
            j2 = nanos;
        }
        this.C.writeSampleData(this.x.intValue(), xw4Var.r(), xw4Var.F());
        this.K = size;
        this.L = j2;
        this.O = jY;
        H();
    }

    @Override // defpackage.d7f
    public final ns9 a() {
        return this.D;
    }

    @Override // defpackage.d7f
    public final void b(int i) {
        this.e.execute(new n30(i, 13, this));
    }

    @Override // defpackage.d7f
    public final ns9 c() {
        return this.a;
    }

    @Override // defpackage.d7f
    public final void d(y4e y4eVar) {
        f(y4eVar, kje.a);
    }

    @Override // defpackage.d7f
    public final ns9 e() {
        return this.b;
    }

    @Override // defpackage.d7f
    public final void f(y4e y4eVar, kje kjeVar) {
        synchronized (this.h) {
            try {
                Objects.toString(this.k);
                if (this.k == x5c.x0) {
                    B(x5c.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.execute(new px4(this, y4eVar, kjeVar, 24));
    }

    @Override // defpackage.d7f
    public final a2f g(fu1 fu1Var) {
        return new z5c(this.j, fu1Var);
    }

    public final void h(y4e y4eVar, kje kjeVar, boolean z) {
        Object value;
        ma0 ma0Var;
        if (y4eVar.a()) {
            return;
        }
        n5c n5cVar = new n5c(this);
        ryc rycVar = this.e;
        y4eVar.c(rycVar, n5cVar);
        z5c z5cVar = new z5c(0, y4eVar.e.p());
        zq4 zq4Var = y4eVar.c;
        lw1 lw1VarD = z5cVar.d(zq4Var);
        Size size = y4eVar.b;
        if (lw1VarD == null) {
            ma0Var = ma0.j;
        } else {
            TreeMap treeMap = lw1VarD.b;
            Size size2 = hjd.a;
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(size);
            if (entryCeilingEntry != null) {
                value = entryCeilingEntry.getValue();
            } else {
                Map.Entry entryFloorEntry = treeMap.floorEntry(size);
                value = entryFloorEntry != null ? entryFloorEntry.getValue() : null;
            }
            ma0Var = (ma0) value;
            if (ma0Var == null) {
                ma0Var = ma0.j;
            }
        }
        Objects.toString(ma0Var);
        Objects.toString(size);
        if (ma0Var != ma0.j) {
            nb0 nb0VarB = z5cVar.b(ma0Var, zq4Var);
            this.u = nb0VarB;
            if (nb0VarB == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        ug4 ug4Var = this.e0;
        if (ug4Var != null && !ug4Var.b) {
            ug4Var.b = true;
            ScheduledFuture scheduledFuture = (ScheduledFuture) ug4Var.f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                ug4Var.f = null;
            }
        }
        ug4 ug4Var2 = new ug4(this, y4eVar, kjeVar, z ? p0 : 0);
        this.e0 = ug4Var2;
        Objects.toString(this.F);
        vj4 vj4Var = this.a0;
        vj4Var.e();
        ct0.A((ch7) vj4Var.k).c(new px4(ug4Var2, y4eVar, kjeVar, 25), rycVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00a8 A[EDGE_INSN: B:109:0x00a8->B:29:0x00a8 BREAK  A[LOOP:0: B:26:0x009c->B:28:0x00a4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4 A[LOOP:0: B:26:0x009c->B:28:0x00a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013f A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:42:0x00d8, B:44:0x00dc, B:45:0x00e9, B:84:0x017f, B:48:0x00f6, B:50:0x00fa, B:52:0x0100, B:58:0x010b, B:60:0x0118, B:63:0x0124, B:64:0x0137, B:67:0x013b, B:69:0x013f, B:70:0x0151, B:72:0x0155, B:74:0x015b, B:78:0x0163, B:79:0x016d, B:81:0x0171, B:98:0x01a8, B:99:0x01af), top: B:106:0x00d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:42:0x00d8, B:44:0x00dc, B:45:0x00e9, B:84:0x017f, B:48:0x00f6, B:50:0x00fa, B:52:0x0100, B:58:0x010b, B:60:0x0118, B:63:0x0124, B:64:0x0137, B:67:0x013b, B:69:0x013f, B:70:0x0151, B:72:0x0155, B:74:0x015b, B:78:0x0163, B:79:0x016d, B:81:0x0171, B:98:0x01a8, B:99:0x01af), top: B:106:0x00d8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(java.lang.Throwable r17, int r18) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5c.i(java.lang.Throwable, int):void");
    }

    public final void j(na0 na0Var, int i, Throwable th) {
        Uri uri = Uri.EMPTY;
        na0Var.a(uri);
        oa0 oa0VarA = oa0.a(0L, 0L, new o80(1, 0.0d, this.W));
        e07.o(uri, "OutputUri cannot be null.");
        ca0 ca0Var = new ca0(uri);
        e07.j("An error type is required.", i != 0);
        na0Var.n(new a8f(na0Var.w0, oa0VarA, ca0Var, i, th));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.oa0 k() {
        /*
            r9 = this;
            long r0 = r9.L
            long r2 = r9.K
            int r4 = r9.f0
            int r5 = defpackage.hr1.t(r4)
            if (r5 == 0) goto L40
            r6 = 2
            if (r5 == r6) goto L40
            r7 = 5
            r8 = 3
            if (r5 == r8) goto L2b
            r6 = 4
            if (r5 == r6) goto L29
            if (r5 != r7) goto L19
            goto L41
        L19:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r0 = defpackage.m4b.n(r4)
            java.lang.String r1 = "Invalid internal audio state: "
            java.lang.String r0 = r1.concat(r0)
            r9.<init>(r0)
            throw r9
        L29:
            r6 = r8
            goto L41
        L2b:
            na0 r4 = r9.q
            if (r4 == 0) goto L39
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.Y
            boolean r4 = r4.get()
            if (r4 == 0) goto L39
            r6 = r7
            goto L41
        L39:
            boolean r4 = r9.X
            if (r4 == 0) goto L3e
            goto L41
        L3e:
            r6 = 0
            goto L41
        L40:
            r6 = 1
        L41:
            java.lang.Throwable r4 = r9.W
            double r7 = r9.c0
            o80 r9 = new o80
            r9.<init>(r6, r7, r4)
            oa0 r9 = defpackage.oa0.a(r0, r2, r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5c.k():oa0");
    }

    public final boolean n() {
        return this.f0 == 4;
    }

    public final boolean o() {
        na0 na0Var = this.q;
        return na0Var != null && na0Var.A0;
    }

    public final na0 q(x5c x5cVar) {
        boolean z;
        if (x5cVar == x5c.c) {
            z = true;
        } else {
            if (x5cVar != x5c.b) {
                throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
            }
            z = false;
        }
        if (this.n != null) {
            throw new AssertionError("Cannot make pending recording active because another recording is already active.");
        }
        na0 na0Var = this.o;
        if (na0Var == null) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        this.n = na0Var;
        na0Var.Z.g(pa2.j(), new blb(1, this));
        this.o = null;
        if (z) {
            B(x5c.Y);
        } else {
            B(x5c.X);
        }
        return na0Var;
    }

    public final void s(na0 na0Var, int i, IOException iOException) {
        boolean z;
        if (na0Var != this.q) {
            throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
        }
        synchronized (this.h) {
            try {
                z = false;
                switch (this.k.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.k);
                    case 4:
                    case 5:
                        B(x5c.Z);
                        z = true;
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                        if (na0Var != this.n) {
                            throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            F(na0Var, -1L, i, iOException);
        }
    }

    public final void t(na0 na0Var) {
        if (this.q != na0Var || this.r) {
            return;
        }
        if (n()) {
            this.H.e();
        }
        ((xx4) this.F).e();
        na0 na0Var2 = this.q;
        na0Var2.n(new b8f(na0Var2.w0, k()));
    }

    public final void u() {
        d60 d60Var = this.E;
        if (d60Var == null) {
            throw new AssertionError("Cannot release null audio source.");
        }
        this.E = null;
        String.format("Releasing audio source: 0x%x", Integer.valueOf(d60Var.hashCode()));
        ct0.a(hwf.f(new rgc(8, d60Var)), new u5g(23, d60Var), pa2.j());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void v(boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.h) {
            try {
                z2 = true;
                z3 = false;
                switch (this.k.ordinal()) {
                    case 0:
                    case 3:
                    case 8:
                        break;
                    case 1:
                    case 2:
                        I(x5c.w0);
                        break;
                    case 4:
                    case 5:
                        e07.p("In-progress recording shouldn't be null when in state " + this.k, this.q != null);
                        if (this.n != this.q) {
                            throw new AssertionError("In-progress recording does not match the active recording. Unable to reset encoder.");
                        }
                        if (!o()) {
                            B(x5c.w0);
                            z3 = true;
                            z2 = false;
                        }
                        break;
                    case 6:
                        B(x5c.w0);
                        z2 = false;
                        break;
                    case 7:
                    default:
                        z2 = false;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            if (z3) {
                F(this.q, -1L, 4, null);
            }
        } else if (z) {
            x();
        } else {
            w();
        }
    }

    public final void w() {
        xx4 xx4Var = this.H;
        if (xx4Var != null) {
            xx4Var.h.execute(new lx4(xx4Var, 4));
            this.H = null;
            this.I = null;
        }
        if (this.E != null) {
            u();
        }
        this.f0 = 1;
        x();
    }

    public final void x() {
        y4e y4eVar;
        hx4 hx4Var = this.F;
        boolean z = true;
        if (hx4Var != null) {
            vj4 vj4Var = this.b0;
            if (vj4Var != null) {
                e07.p(null, ((xx4) vj4Var.f) == hx4Var);
                Objects.toString(this.F);
                this.b0.u();
                this.b0 = null;
                this.F = null;
                this.G = null;
                A(null);
            } else {
                Objects.toString(hx4Var);
                vj4 vj4Var2 = this.a0;
                vj4Var2.e();
                ct0.A((ch7) vj4Var2.k);
            }
        }
        synchronized (this.h) {
            try {
                switch (this.k.ordinal()) {
                    case 1:
                    case 2:
                        I(x5c.a);
                        break;
                    case 4:
                    case 5:
                    case 8:
                        if (o()) {
                            z = false;
                            break;
                        }
                    case 3:
                    case 6:
                    case 7:
                        B(x5c.a);
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.Z = false;
        if (!z || (y4eVar = this.y) == null || y4eVar.a()) {
            return;
        }
        h(this.y, this.z, false);
    }

    public final void y() {
        if (h0.contains(this.k)) {
            B(this.l);
        } else {
            throw new AssertionError("Cannot restore non-pending state when in state " + this.k);
        }
    }

    public final void z(cb0 cb0Var) {
        Objects.toString(cb0Var);
        this.s = cb0Var;
        synchronized (this.h) {
            this.a.v(new ua0(this.m, m(this.k), cb0Var));
        }
    }
}
