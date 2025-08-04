package defpackage;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.PowerManager;
import java.util.Set;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class h30 implements MediaRecorder.OnInfoListener, ya9 {
    public static final /* synthetic */ int B0 = 0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final Context a;
    public final tt0 b;
    public final nb9 c;
    public final t97 o;
    public final r7e w0;
    public final r7e x0;
    public final r7e y0;
    public volatile long z0 = -1;
    public volatile long A0 = -1;

    public h30(Context context, tt0 tt0Var, t97 t97Var, nb9 nb9Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = context;
        this.b = tt0Var;
        this.c = nb9Var;
        this.o = t97Var;
        this.X = t97Var2;
        this.Y = t97Var3;
        this.Z = t97Var4;
        this.w0 = new r7e(new xq(1, t97Var4));
        final int i = 0;
        this.x0 = new r7e(new s16(this) { // from class: c30
            public final /* synthetic */ h30 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ((PowerManager) this.b.a.getSystemService("power")).newWakeLock(32, "ru.ok.tamtam:tam-tam-prox");
                    default:
                        return ((PowerManager) this.b.a.getSystemService("power")).newWakeLock(536870918, "ru.ok.tamtam:tam-tam-screen-dim");
                }
            }
        });
        final int i2 = 1;
        this.y0 = new r7e(new s16(this) { // from class: c30
            public final /* synthetic */ h30 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ((PowerManager) this.b.a.getSystemService("power")).newWakeLock(32, "ru.ok.tamtam:tam-tam-prox");
                    default:
                        return ((PowerManager) this.b.a.getSystemService("power")).newWakeLock(536870918, "ru.ok.tamtam:tam-tam-screen-dim");
                }
            }
        });
        synchronized (nb9Var.o) {
            nb9Var.o.add(this);
        }
        tt0Var.d(this);
    }

    public static void o(PowerManager.WakeLock wakeLock, int i) {
        if (wakeLock.isHeld()) {
            udd.q("h30", "Releasing " + wakeLock);
            wakeLock.release(i);
        }
    }

    @Override // defpackage.ya9
    public final void a(long j, m68 m68Var) {
        r(j, m68Var, false);
    }

    @Override // defpackage.ya9
    public final void b(long j, m68 m68Var) {
        udd.s("h30", "onError " + j + " type " + m68Var, null);
        t();
        r(j, m68Var, false);
        n();
        if (m68Var == m68.c) {
            p(j, 0L);
        }
    }

    @Override // defpackage.ya9
    public final void c(long j, m68 m68Var, long j2, m68 m68Var2) {
        StringBuilder sb = new StringBuilder("onAudioChanged prev=");
        sb.append(j);
        sb.append(" prevType=");
        sb.append(m68Var);
        hr1.s(sb, ", curr=", j2, " currType=");
        sb.append(m68Var2);
        udd.q("h30", sb.toString());
        boolean z = this.c.A;
        if (j != -1 && m68Var == m68.c && !z) {
            p(j, 0L);
        }
        r(j, m68Var, false);
    }

    @Override // defpackage.ya9
    public final void d(long j, m68 m68Var) {
        udd.q("h30", "onBuffering " + j + " type " + m68Var);
        ns7 ns7Var = m68.a;
        t();
        m68 m68Var2 = m68.c;
        r7e r7eVar = this.y0;
        if (m68Var == m68Var2) {
            if (!l()) {
                ((PowerManager.WakeLock) r7eVar.getValue()).acquire();
            }
        } else if (l()) {
            o((PowerManager.WakeLock) r7eVar.getValue(), 0);
        }
        r(j, m68Var, false);
    }

    @Override // defpackage.ya9
    public final void e(long j, m68 m68Var, long j2) {
        udd.q("h30", "onStop " + j + " type " + m68Var);
        t();
        r(j, m68Var, false);
        n();
        if (m68Var == m68.c) {
            p(j, j2);
        }
    }

    @Override // defpackage.ya9
    public final void f(long j, m68 m68Var) {
        udd.q("h30", "onPause " + j + " type " + m68Var);
        r(j, m68Var, false);
    }

    @Override // defpackage.ya9
    public final void g(long j, m68 m68Var) {
        udd.q("h30", "onSkipToPrevious " + j + " type " + m68Var);
        r(j, m68Var, false);
    }

    @Override // defpackage.ya9
    public final void h(long j, m68 m68Var) {
        udd.q("h30", "onPlay " + j + " type " + m68Var);
        ns7 ns7Var = m68.a;
        t();
        m68 m68Var2 = m68.c;
        r7e r7eVar = this.y0;
        if (m68Var == m68Var2) {
            if (!l()) {
                ((PowerManager.WakeLock) r7eVar.getValue()).acquire();
            }
        } else if (l()) {
            o((PowerManager.WakeLock) r7eVar.getValue(), 0);
        }
        r(j, m68Var, true);
    }

    @Override // defpackage.ya9
    public final void i(long j, m68 m68Var) {
        udd.q("h30", "onPause " + j + " type " + m68Var);
        r(j, m68Var, false);
        if (m68Var == m68.c) {
            if (l()) {
                o((PowerManager.WakeLock) this.y0.getValue(), 0);
            }
            p(j, this.c.o());
        }
    }

    @Override // defpackage.ya9
    public final void j(long j, m68 m68Var) {
        udd.q("h30", "onSkipToNext " + j + " type " + m68Var);
        r(j, m68Var, false);
    }

    public final boolean k() {
        Object kccVar;
        r7e r7eVar = this.x0;
        if (!r7eVar.a()) {
            return false;
        }
        try {
            kccVar = Boolean.valueOf(((PowerManager.WakeLock) r7eVar.getValue()).isHeld());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            ((r4a) ((g15) this.X.getValue())).c(new HandledException(thA), true);
        }
        Boolean bool = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = bool;
        }
        return ((Boolean) kccVar).booleanValue();
    }

    public final boolean l() {
        Object kccVar;
        r7e r7eVar = this.y0;
        if (!r7eVar.a()) {
            return false;
        }
        try {
            kccVar = Boolean.valueOf(((PowerManager.WakeLock) r7eVar.getValue()).isHeld());
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            ((r4a) ((g15) this.X.getValue())).c(new HandledException(thA), true);
        }
        Boolean bool = Boolean.FALSE;
        if (kccVar instanceof kcc) {
            kccVar = bool;
        }
        return ((Boolean) kccVar).booleanValue();
    }

    public final void m() {
        udd.q("h30", "onDeviceAwayFromEar");
        if (k()) {
            r7e r7eVar = this.x0;
            if (r7eVar.a()) {
                o((PowerManager.WakeLock) r7eVar.getValue(), 0);
            }
            nb9 nb9Var = this.c;
            if (nb9Var.x) {
                if (nb9Var.m() == m68.c) {
                    nb9Var.q();
                }
            }
        }
    }

    public final void n() {
        r7e r7eVar = this.y0;
        try {
            if (r7eVar.a()) {
                o((PowerManager.WakeLock) r7eVar.getValue(), 0);
            }
            r7e r7eVar2 = this.x0;
            if (r7eVar2.a()) {
                o((PowerManager.WakeLock) r7eVar2.getValue(), 1);
            }
        } catch (Throwable th) {
            ((r4a) ((g15) this.X.getValue())).c(new HandledException(th), true);
        }
    }

    @a1e
    public final void onEvent(l89 l89Var) {
        nb9 nb9Var = this.c;
        if (l89Var.X.contains(Long.valueOf(nb9Var.l())) && nb9Var.C == null) {
            udd.q("h30", "stop");
            t();
            nb9Var.t();
            n();
        }
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        if (i == 800 || i == 801) {
            this.b.c(new wt(1));
        }
    }

    public final void p(long j, long j2) {
        if (j == -1 || j2 < 0) {
            return;
        }
        xs7.E((ou3) this.w0.getValue(), null, null, new e30(this, j2, j, null), 3);
    }

    public final void r(long j, m68 m68Var, boolean z) {
        udd.q("h30", "sendEvent " + j + ", " + m68Var + ", " + z);
        if (j == -1) {
            return;
        }
        if (j == this.z0 && this.A0 != -1) {
            s(j, m68Var, this.A0);
            return;
        }
        udd.q("h30", "track changed, should update chatId");
        if (j != this.z0 || this.A0 == -1) {
            xs7.E((ou3) this.w0.getValue(), null, null, new g30(this, j, m68Var, null), 3);
        } else {
            s(j, m68Var, this.A0);
        }
    }

    public final void s(long j, m68 m68Var, long j2) {
        udd.q("h30", "send event internal trackId=" + j + " trackType=" + m68Var + " chatId=" + j2);
        this.b.c(new c50(m68Var.ordinal(), j, j2));
    }

    public final void t() {
        udd.q("h30", "unsubscribe sensors controller");
        cyc cycVar = (cyc) this.o.getValue();
        Set set = cycVar.c;
        if (set.remove(this) && set.size() == 0 && cycVar.b != null) {
            cycVar.a.unregisterListener(cycVar);
        }
    }
}
