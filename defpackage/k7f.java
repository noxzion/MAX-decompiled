package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import androidx.work.WorkRequest;
import defpackage.a84;
import defpackage.bj6;
import defpackage.f84;
import defpackage.hs1;
import defpackage.iy3;
import defpackage.jn;
import defpackage.kk9;
import defpackage.l68;
import defpackage.lja;
import defpackage.mk9;
import defpackage.mn;
import defpackage.no4;
import defpackage.nz3;
import defpackage.oyb;
import defpackage.pi6;
import defpackage.qe4;
import defpackage.qe8;
import defpackage.s59;
import defpackage.smc;
import defpackage.uy3;
import defpackage.x3a;
import defpackage.xh6;
import defpackage.ydc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.MissingResourceException;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class k7f implements hya, hd, AudioManager.OnAudioFocusChangeListener, r30 {
    public final s30 X;
    public j7f Y;
    public v2f Z;
    public final g15 a;
    public final g35 b;
    public final String c = k7f.class.getName();
    public final n45 o;

    public k7f(Context context, g15 g15Var, g35 g35Var, t97 t97Var, gza gzaVar) throws MissingResourceException {
        Object d94Var;
        this.a = g15Var;
        this.b = g35Var;
        this.X = new s30(context, this);
        if (gzaVar.b) {
            int i = gzaVar.g;
            if (i < 0) {
                throw new IllegalStateException("The playback_buffer must be greater than or equal to 0".toString());
            }
            int i2 = gzaVar.d;
            if (i2 < 0) {
                throw new IllegalStateException("The playback_buffer_after_rebuffer must be greater than or equal to 0".toString());
            }
            int i3 = gzaVar.e;
            if (i3 < i) {
                throw new IllegalStateException("The min_buffer must be greater than or equal to playback_buffer".toString());
            }
            if (i3 < i2) {
                throw new IllegalStateException("The min_buffer must be greater than or equal to playback_buffer_after_rebuffer".toString());
            }
            int i4 = gzaVar.f;
            if (i4 < i3) {
                throw new IllegalStateException("The max_buffer must be greater than or equal to min_buffer".toString());
            }
            int i5 = gzaVar.h;
            if (i5 <= 0) {
                throw new IllegalStateException("The format_max_input_size_scale_up_factor must be greater than 0".toString());
            }
            ve veVar = new ve();
            veVar.a = 5000;
            veVar.b = 13000;
            veVar.c = 500;
            veVar.d = 3000;
            veVar.e = 4;
            veVar.a = i3;
            veVar.b = i4;
            veVar.c = i;
            veVar.d = i2;
            veVar.e = i5;
            d94Var = new e49(veVar);
        } else {
            int i6 = gzaVar.g;
            d94.l("bufferForPlaybackMs", i6, 0, "0");
            int i7 = gzaVar.d;
            d94.l("bufferForPlaybackAfterRebufferMs", i7, 0, "0");
            int i8 = gzaVar.e;
            d94.l("minBufferMs", i8, i6, "bufferForPlaybackMs");
            d94.l("minBufferMs", i8, i7, "bufferForPlaybackAfterRebufferMs");
            int i9 = gzaVar.f;
            d94.l("maxBufferMs", i9, i8, "minBufferMs");
            d94Var = new d94(new l34(1), i8, i9, i6, i7, gzaVar.c);
        }
        bc4 bc4Var = new bc4(context, new om3());
        nb4 nb4VarF = bc4Var.f();
        nb4VarF.getClass();
        lb4 lb4Var = new lb4(nb4VarF);
        String iSO3Language = ((lqc) ((f03) t97Var.getValue())).u().getISO3Language();
        if (iSO3Language == null) {
            lb4Var.h(new String[0]);
        } else {
            lb4Var.h(new String[]{iSO3Language});
        }
        q35 q35Var = new q35(context);
        oyb.k(!q35Var.v);
        q35Var.e = new k94(3, bc4Var);
        oyb.k(!q35Var.v);
        q35Var.f = new k94(7, d94Var);
        n45 n45VarA = q35Var.a();
        this.o = n45VarA;
        n45VarA.B0.a(this);
        g44 g44Var = n45VarA.H0;
        g44Var.getClass();
        g44Var.Y.a(this);
    }

    public final long F0() {
        if (this.Z != null) {
            return this.o.k();
        }
        return 0L;
    }

    @Override // defpackage.hd
    public final void G(gd gdVar, int i) {
        udd.q(this.c, wn6.h(i, "Player. Video frames dropped: "));
    }

    public final long G0() {
        v2f v2fVar = this.Z;
        if (v2fVar == null) {
            return 0L;
        }
        if (v2fVar.k() > 0) {
            return v2fVar.k();
        }
        n45 n45Var = this.o;
        if (n45Var.c() > 0) {
            return n45Var.c();
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final void H0(v2f v2fVar) {
        no4 no4VarU;
        Object dhbVar;
        no4 no4VarU2;
        no4 no4Var;
        j7f j7fVar;
        v2f v2fVar2 = this.Z;
        if (v2fVar2 != null && v2fVar2.equals(v2fVar) && this.o.getPlaybackState() != 1) {
            String str = this.c;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "Player. Restart same content: " + this.Z, null);
            }
            if (this.o.getPlaybackState() == 4) {
                udd.q(this.c, "Player. Video ended. Seek to start");
                J0();
            }
            if (this.o.getPlaybackState() == 3 && (j7fVar = this.Y) != null) {
                j7fVar.y(true);
            }
            this.o.Y(true);
            j7f j7fVar2 = this.Y;
            if (j7fVar2 != null) {
                j7fVar2.i();
            }
            this.X.p(3);
            return;
        }
        String str2 = this.c;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, "Player. Prepare new video content: " + v2fVar, null);
        }
        j7f j7fVar3 = this.Y;
        if (j7fVar3 != null) {
            j7fVar3.y0();
        }
        boolean zF = hhd.f(this.Z, v2fVar);
        this.Z = v2fVar;
        this.o.Y(true);
        String str3 = this.c;
        fn6 fn6Var3 = udd.e;
        if (fn6Var3 != null && fn6Var3.c()) {
            fn6Var3.d(tn7.X, str3, "Player. Prepare mediaSource by content:" + v2fVar, null);
        }
        Uri uriL = v2fVar.l();
        g35 g35Var = this.b;
        final nz3 nz3Var = v2fVar.c0() ^ true ? (nz3) g35Var.b.getValue() : (nz3) g35Var.a.getValue();
        if (v2fVar instanceof yy3) {
            dhbVar = new qe8(nz3Var) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final jn a;
                public final nz3 b;
                public final ydc c;
                public final s59 d;
                public final mk9 e;
                public final long f;
                public final long g;

                {
                    jn jnVar = new jn(nz3Var);
                    this.a = jnVar;
                    this.b = nz3Var;
                    this.c = new ydc(6);
                    this.e = new mk9(9);
                    this.f = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
                    this.g = 5000000L;
                    this.d = new s59();
                    ((a84) jnVar.o).c = true;
                }

                @Override // defpackage.qe8
                public final qe8 a() {
                    oyb.h(null, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
                    throw null;
                }

                @Override // defpackage.qe8
                public final void b(boolean z) {
                    ((a84) this.a.o).c = z;
                }

                @Override // defpackage.qe8
                public final qe8 c() {
                    oyb.h(null, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
                    throw null;
                }

                @Override // defpackage.qe8
                public final void d(smc smcVar) {
                    smcVar.getClass();
                    a84 a84Var = (a84) this.a.o;
                    a84Var.getClass();
                    a84Var.b = smcVar;
                }

                @Override // defpackage.qe8
                /* renamed from: f, reason: merged with bridge method [inline-methods] */
                public final uy3 e(l68 l68Var) {
                    lja mnVar;
                    l68Var.b.getClass();
                    lja iy3Var = new iy3();
                    List list = l68Var.b.e;
                    if (list.isEmpty()) {
                        mnVar = iy3Var;
                    } else {
                        mnVar = new mn(iy3Var, list, false, 16);
                    }
                    no4 no4VarV = this.c.v(l68Var);
                    mk9 mk9Var = this.e;
                    long j = this.g;
                    return new uy3(l68Var, this.b, mnVar, this.a, this.d, no4VarV, mk9Var, this.f, j);
                }
            }.e(l68.c(uriL));
        } else if (v2fVar instanceof vj6) {
            dhbVar = new qe8(nz3Var) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                public final x3a a;
                public final a84 b;
                public final s59 e;
                public final mk9 g;
                public final boolean h;
                public final int i;
                public final long j;
                public final ydc f = new ydc(6);
                public final kk9 c = new kk9();
                public final hs1 d = f84.F0;

                {
                    this.a = new x3a(10, nz3Var);
                    a84 a84Var = xh6.a;
                    this.b = a84Var;
                    this.g = new mk9(9);
                    this.e = new s59();
                    this.i = 1;
                    this.j = -9223372036854775807L;
                    this.h = true;
                    a84Var.c = true;
                }

                @Override // defpackage.qe8
                public final qe8 a() {
                    oyb.h(null, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
                    throw null;
                }

                @Override // defpackage.qe8
                public final void b(boolean z) {
                    this.b.c = z;
                }

                @Override // defpackage.qe8
                public final qe8 c() {
                    oyb.h(null, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
                    throw null;
                }

                @Override // defpackage.qe8
                public final void d(smc smcVar) {
                    a84 a84Var = this.b;
                    smcVar.getClass();
                    a84Var.b = smcVar;
                }

                @Override // defpackage.qe8
                /* renamed from: f, reason: merged with bridge method [inline-methods] */
                public final pi6 e(l68 l68Var) {
                    l68Var.b.getClass();
                    bj6 qe4Var = this.c;
                    List list = l68Var.b.e;
                    if (!list.isEmpty()) {
                        qe4Var = new qe4(qe4Var, 18, list);
                    }
                    a84 a84Var = this.b;
                    no4 no4VarV = this.f.v(l68Var);
                    mk9 mk9Var = this.g;
                    getClass();
                    f84 f84Var = new f84(this.a, mk9Var, qe4Var);
                    return new pi6(l68Var, this.a, a84Var, this.e, no4VarV, mk9Var, f84Var, this.j, this.h, this.i);
                }
            }.e(l68.c(uriL));
        } else if (v2fVar instanceof z79) {
            List list = ((z79) v2fVar).a;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                x79 x79Var = (x79) list.get(i);
                ss8 ss8Var = new ss8(24, new t74());
                Object obj = new Object();
                mk9 mk9Var = new mk9(9);
                l68 l68VarC = l68.c(x79Var.e);
                l68VarC.b.getClass();
                l68VarC.b.getClass();
                w58 w58Var = l68VarC.b.c;
                if (w58Var == null) {
                    no4Var = no4.a;
                } else {
                    synchronized (obj) {
                        try {
                            no4VarU2 = !w58Var.equals(null) ? ydc.u(w58Var) : null;
                            no4VarU2.getClass();
                        } finally {
                        }
                    }
                    no4Var = no4VarU2;
                }
                arrayList.add(new dhb(l68VarC, nz3Var, ss8Var, no4Var, mk9Var, 1048576));
            }
            zh0[] zh0VarArr = (zh0[]) arrayList.toArray(new zh0[0]);
            dhbVar = new vm8((zh0[]) Arrays.copyOf(zh0VarArr, zh0VarArr.length));
        } else {
            ss8 ss8Var2 = new ss8(24, new t74());
            Object obj2 = new Object();
            mk9 mk9Var2 = new mk9(9);
            l68 l68VarC2 = l68.c(uriL);
            l68VarC2.b.getClass();
            l68VarC2.b.getClass();
            w58 w58Var2 = l68VarC2.b.c;
            if (w58Var2 == null) {
                no4VarU = no4.a;
            } else {
                synchronized (obj2) {
                    try {
                        no4VarU = w58Var2.equals(null) ? null : ydc.u(w58Var2);
                        no4VarU.getClass();
                    } finally {
                    }
                }
            }
            dhbVar = new dhb(l68VarC2, nz3Var, ss8Var2, no4VarU, mk9Var2, 1048576);
        }
        long jK = zF ? this.o.k() : Math.max(v2fVar.d(), 0L);
        if (v2fVar.c0() || jK == 0) {
            n45 n45Var = this.o;
            n45Var.w2();
            List listSingletonList = Collections.singletonList(dhbVar);
            n45Var.w2();
            n45Var.w2();
            n45Var.o2(listSingletonList, -1, -9223372036854775807L, true);
        } else {
            n45 n45Var2 = this.o;
            n45Var2.w2();
            List listSingletonList2 = Collections.singletonList(dhbVar);
            n45Var2.w2();
            n45Var2.o2(listSingletonList2, 0, jK, false);
        }
        this.o.prepare();
        j7f j7fVar4 = this.Y;
        if (j7fVar4 != null) {
            j7fVar4.i();
        }
        this.X.p(3);
    }

    public final void I0(long j) {
        String strI = us8.i(j, "Player. Seek to: ");
        String str = this.c;
        udd.q(str, strI);
        if (this.Z == null) {
            return;
        }
        n45 n45Var = this.o;
        if (n45Var.c() == 0 || j <= n45Var.c()) {
            n45Var.W1(5, j);
            return;
        }
        udd.q(str, "Player. Can't seek to: " + j + ", position greater than duration. Seek to end.");
        n45Var.W1(5, n45Var.c());
    }

    public final void J0() {
        udd.q(this.c, "Player. Seek to start: 0");
        this.o.W1(5, 0L);
    }

    @Override // defpackage.hd
    public final void K(gd gdVar, l24 l24Var) {
        udd.q(this.c, "Player. Video renderer is disabled");
    }

    public final void K0(boolean z) {
        this.o.setRepeatMode(z ? 2 : 0);
    }

    public final void L0(Surface surface) {
        String str = this.c;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Player. Set surface " + surface, null);
        }
        if (surface != null) {
            this.o.m(surface);
            return;
        }
        n45 n45Var = this.o;
        n45Var.w2();
        n45Var.p2(null);
        n45Var.k2(0, 0);
    }

    public final void M0() {
        n45 n45Var = this.o;
        n45Var.w2();
        if (n45Var.r1) {
            return;
        }
        udd.q(this.c, "Player. Stop");
        n45Var.stop();
        j7f j7fVar = this.Y;
        if (j7fVar != null) {
            j7fVar.u();
        }
    }

    @Override // defpackage.hd
    public final void R(gd gdVar, i78 i78Var, IOException iOException, boolean z) {
        udd.s(this.c, "Player. Load error, wasCanceled " + z + ", videoContent: " + this.Z, iOException);
    }

    @Override // defpackage.r30
    public final boolean a() {
        n45 n45Var = this.o;
        int playbackState = n45Var.getPlaybackState();
        return (playbackState == 2 || playbackState == 3) && n45Var.u() && n45Var.v0() == 0;
    }

    @Override // defpackage.r30
    public final float e() {
        n45 n45Var = this.o;
        n45Var.w2();
        return n45Var.l1;
    }

    @Override // defpackage.hd
    public final void e0(gd gdVar, Object obj, long j) {
        String str = this.c;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Player. First frame rendered: output=" + obj + " renderTimeMs=" + j, null);
        }
    }

    @Override // defpackage.hya
    public final void f(float f) {
        j7f j7fVar = this.Y;
        if (j7fVar != null) {
            j7fVar.t(f);
        }
    }

    @Override // defpackage.hya
    public final void f0(vje vjeVar, int i) {
        udd.p(this.c, "Player. onTimelineChanged %d", Integer.valueOf(i));
    }

    @Override // defpackage.r30
    public final void g(float f) {
        n45 n45Var = this.o;
        n45Var.w2();
        float f2 = n45Var.l1;
        String str = this.c;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Player. New volume: " + f + ", prev: " + f2, null);
        }
        this.o.g(f);
        if (f2 <= 0.0f && f > 0.0f) {
            this.X.p(3);
        } else if (f2 != f && f <= 0.0f) {
            this.X.o();
        }
    }

    @Override // defpackage.hya
    public final void h(int i) {
        String str = this.c;
        if (i == 1) {
            udd.q(str, "Player. State changed: ExoPlayer.STATE_IDLE");
            return;
        }
        if (i == 2) {
            udd.q(str, "Player. State changed: ExoPlayer.STATE_BUFFERING");
            j7f j7fVar = this.Y;
            if (j7fVar != null) {
                j7fVar.y0();
                return;
            }
            return;
        }
        n45 n45Var = this.o;
        if (i == 3) {
            udd.q(str, "Player. State changed: ExoPlayer.STATE_READY");
            j7f j7fVar2 = this.Y;
            if (j7fVar2 != null) {
                j7fVar2.y(n45Var.u());
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        udd.q(str, "Player. State changed: ExoPlayer.STATE_ENDED");
        n45Var.w2();
        if (n45Var.V0 == 1) {
            udd.q(str, "Player. State ended, but video is looping. Restart");
            play();
        } else {
            j7f j7fVar3 = this.Y;
            if (j7fVar3 != null) {
                j7fVar3.o();
            }
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        String str = this.c;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, wn6.h(i, "Player. On audio focus change: "), null);
        }
        this.X.n(i);
    }

    @Override // defpackage.r30
    public final void pause() {
        n45 n45Var = this.o;
        n45Var.w2();
        if (n45Var.r1) {
            return;
        }
        udd.q(this.c, "Player. Pause");
        n45Var.Y(false);
        j7f j7fVar = this.Y;
        if (j7fVar != null) {
            j7fVar.h();
        }
    }

    @Override // defpackage.r30
    public final void play() {
        udd.q(this.c, "Player. Play");
        n45 n45Var = this.o;
        if (n45Var.getPlaybackState() == 4) {
            J0();
        }
        n45Var.Y(true);
        j7f j7fVar = this.Y;
        if (j7fVar != null) {
            j7fVar.i();
        }
        this.X.p(3);
    }

    @Override // defpackage.hya
    public final void x0(PlaybackException playbackException) {
        udd.s(this.c, "Player. Error", playbackException);
        ((r4a) this.a).c(new HandledException(playbackException), false);
        j7f j7fVar = this.Y;
        if (j7fVar != null) {
            j7fVar.f();
        }
    }
}
