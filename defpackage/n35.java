package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Looper;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Collections;
import java.util.MissingResourceException;
import java.util.concurrent.CopyOnWriteArraySet;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class n35 implements gya, AudioManager.OnAudioFocusChangeListener {
    public static final /* synthetic */ int C0 = 0;
    public int A0;
    public boolean B0;
    public final mn X;
    public al7 Y;
    public u2f Z;
    public final tgd a;
    public final kv2 b;
    public final g15 c;
    public final f35 o;
    public float w0 = 0.0f;
    public yh0 x0;
    public int y0;
    public int z0;

    public n35(Context context, g15 g15Var, f35 f35Var, oa7 oa7Var, i03 i03Var) throws MissingResourceException {
        this.c = g15Var;
        this.o = f35Var;
        c94.a("bufferForPlaybackMs", 500, 0, "0");
        c94.a("bufferForPlaybackAfterRebufferMs", 3000, 0, "0");
        c94.a("minBufferMs", 7000, 500, "bufferForPlaybackMs");
        c94.a("minBufferMs", 7000, 3000, "bufferForPlaybackAfterRebufferMs");
        c94.a("maxBufferMs", 15000, 7000, "minBufferMs");
        c94 c94Var = new c94(new l34(0), 7000, 15000, 500, 3000);
        ac4 ac4Var = new ac4(context, new zl3());
        ob4 ob4VarB = ac4Var.b();
        String iSO3Language = i03Var.u().getISO3Language();
        if (iSO3Language == null) {
            ob4VarB.c(new String[0]);
        } else {
            ob4VarB.c(new String[]{iSO3Language});
        }
        hbe hbeVar = new hbe(context);
        p35 p35Var = new p35(context, hbeVar);
        swb.h(!p35Var.p);
        p35Var.e = new k94(4, ac4Var);
        swb.h(!p35Var.p);
        p35Var.f = new k94(1, c94Var);
        swb.h(!p35Var.p);
        p35Var.p = true;
        tgd tgdVar = new tgd(p35Var);
        this.a = tgdVar;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.getClass();
        oz2 oz2Var = m45Var.B0;
        oz2Var.getClass();
        ((CopyOnWriteArraySet) oz2Var.d).add(new oh7(this));
        tgdVar.Z1();
        f44 f44Var = m45Var.G0;
        f44Var.getClass();
        oz2 oz2Var2 = f44Var.Y;
        oz2Var2.getClass();
        ((CopyOnWriteArraySet) oz2Var2.d).add(new oh7(this));
        kv2 kv2Var = new kv2();
        kv2Var.o = Collections.emptyList();
        kv2Var.b = tgdVar;
        kv2Var.a = ac4Var;
        kv2Var.X = i03Var;
        kv2Var.Y = oa7Var;
        kv2Var.Z = hbeVar;
        this.b = kv2Var;
        this.X = new mn(20, new ep(context));
        context.registerReceiver(new an(6, this), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
    }

    public static void u() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new RuntimeException("This thread is NOT main!");
        }
    }

    public final void A() {
        u();
        u2f u2fVar = this.Z;
        tgd tgdVar = this.a;
        if (u2fVar != null && u2fVar.m() > 0) {
            u2f u2fVar2 = this.Z;
            if (!((jj0) u2fVar2).c) {
                udd.p("n35", "seekToStart seekTo: %d", Long.valueOf(u2fVar2.m()));
                tgdVar.r(tgdVar.p0(), this.Z.m());
                return;
            }
        }
        udd.q("n35", "seekToStart seekTo: 0");
        tgdVar.r(tgdVar.p0(), 0L);
    }

    public final void D() {
        udd.q("n35", "Stop");
        u();
        tgd tgdVar = this.a;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        m45Var.s2();
        m45Var.M0.d(1, m45Var.u());
        m45Var.n2(null);
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        al7 al7Var = this.Y;
        if (al7Var != null) {
            al7Var.o();
        }
    }

    @Override // defpackage.gya
    public final void I(voe voeVar, epe epeVar) {
        p98 p98Var;
        u();
        if (!this.B0) {
            this.B0 = this.b.l();
        }
        al7 al7Var = this.Y;
        if (al7Var == null || (p98Var = al7Var.e) == null) {
            return;
        }
        p98Var.K();
    }

    public final boolean a() {
        tgd tgdVar = this.a;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        int i = m45Var.o1.e;
        if (i != 2 && i != 3) {
            return false;
        }
        tgdVar.Z1();
        if (!m45Var.u()) {
            return false;
        }
        tgdVar.Z1();
        m45Var.s2();
        return m45Var.o1.m == 0;
    }

    public final void g(float f) {
        u();
        tgd tgdVar = this.a;
        float fE = tgdVar.e();
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        float fI = mze.i(f, 0.0f, 1.0f);
        if (m45Var.i1 != fI) {
            m45Var.i1 = fI;
            m45Var.k2(1, 2, Float.valueOf(m45Var.M0.e * fI));
            m45Var.B0.m(22, new u35(0, fI));
        }
        al7 al7Var = this.Y;
        if (al7Var != null) {
            p98 p98Var = al7Var.e;
            if (p98Var != null) {
                p98Var.d1();
            }
            if (al7Var.b.a()) {
                if (al7Var.k()) {
                    al7Var.a();
                } else {
                    al7Var.o();
                }
            }
        }
        if (fE > 0.0f || f <= 0.0f) {
            return;
        }
        w();
    }

    @Override // defpackage.gya
    public final void h(int i) {
        p98 p98Var;
        p98 p98Var2;
        u();
        if (i == 1) {
            udd.q("n35", "onPlayerStateChanged ExoPlayer.STATE_IDLE");
            return;
        }
        if (i == 2) {
            udd.q("n35", "onPlayerStateChanged ExoPlayer.STATE_BUFFERING");
            al7 al7Var = this.Y;
            if (al7Var == null || (p98Var = al7Var.e) == null) {
                return;
            }
            p98Var.y0();
            return;
        }
        if (i == 3) {
            udd.q("n35", "onPlayerStateChanged ExoPlayer.STATE_READY");
            al7 al7Var2 = this.Y;
            if (al7Var2 == null || (p98Var2 = al7Var2.e) == null) {
                return;
            }
            p98Var2.j1();
            return;
        }
        if (i != 4) {
            return;
        }
        udd.q("n35", "onPlayerStateChanged ExoPlayer.STATE_ENDED");
        if (this.a.getRepeatMode() == 1) {
            udd.q("n35", "State ended, but video is looping. Restart");
            play();
            return;
        }
        al7 al7Var3 = this.Y;
        if (al7Var3 != null) {
            p98 p98Var3 = al7Var3.e;
            if (p98Var3 != null) {
                p98Var3.o();
            }
            al7Var3.o();
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        udd.p("n35", "On audio focus change, %d", Integer.valueOf(i));
        tgd tgdVar = this.a;
        if (i == -3) {
            if (!a() || tgdVar.e() <= 0.0f) {
                return;
            }
            udd.n("n35", "onAudioFocusChange: AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK. Setting volume to 0.2");
            g(0.2f);
            return;
        }
        if (i == -2) {
            if (!a() || tgdVar.e() <= 0.0f) {
                return;
            }
            udd.n("n35", "onAudioFocusChange: AUDIOFOCUS_LOSS_TRANSIENT. Pausing current player");
            pause();
            return;
        }
        if (i == -1) {
            udd.n("n35", "onAudioFocusChange: AUDIOFOCUS_LOSS");
            if (!a() || tgdVar.e() <= 0.0f) {
                return;
            }
            udd.n("n35", "onAudioFocusChange: AUDIOFOCUS_LOSS. Stop");
            pause();
            return;
        }
        if (i != 1) {
            return;
        }
        if (!a()) {
            udd.n("n35", "onAudioFocusChange: AUDIOFOCUS_GAIN. Resuming player");
            play();
        }
        float fE = tgdVar.e();
        if (fE <= 0.0f || fE >= 1.0d) {
            return;
        }
        udd.n("n35", "onAudioFocusChange: AUDIOFOCUS_GAIN. Volume up");
        g(1.0f);
    }

    public final void pause() {
        udd.q("n35", "Pause");
        u();
        this.a.Y(false);
        al7 al7Var = this.Y;
        if (al7Var != null) {
            p98 p98Var = al7Var.e;
            if (p98Var != null) {
                p98Var.h();
            }
            al7Var.o();
        }
    }

    public final void play() {
        udd.q("n35", "Play");
        u();
        tgd tgdVar = this.a;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        if (m45Var.o1.e == 4) {
            A();
        }
        tgdVar.Y(true);
        al7 al7Var = this.Y;
        if (al7Var != null) {
            al7Var.l();
        }
        w();
    }

    @Override // defpackage.gya
    public final void r(PlaybackException playbackException) {
        u();
        udd.s("n35", "onPlayerError", playbackException);
        if (playbackException != null) {
            ((r4a) this.c).c(new HandledException(playbackException), false);
        }
        al7 al7Var = this.Y;
        if (al7Var != null) {
            p98 p98Var = al7Var.e;
            if (p98Var != null) {
                p98Var.D1(playbackException);
            }
            al7Var.o();
        }
    }

    public final long v() {
        u2f u2fVar = this.Z;
        if (u2fVar == null) {
            return 0L;
        }
        long jK = u2fVar.k();
        tgd tgdVar = this.a;
        if (jK > 0) {
            tgdVar.Z1();
            return Math.min(tgdVar.c.c(), this.Z.k() - this.Z.m());
        }
        tgdVar.Z1();
        return tgdVar.c.c();
    }

    public final void w() {
        if (this.a.e() <= 0.0f || !a()) {
            return;
        }
        ((AudioManager) this.X.get()).requestAudioFocus(new AudioFocusRequest.Builder(1).setOnAudioFocusChangeListener(this).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).build());
    }

    @Override // defpackage.gya
    public final void y(int i) {
        udd.p("n35", "onTimelineChanged %d", Integer.valueOf(i));
    }
}
