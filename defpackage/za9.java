package defpackage;

import androidx.media3.common.PlaybackException;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class za9 implements hya {
    public final /* synthetic */ nb9 a;

    public za9(nb9 nb9Var) {
        this.a = nb9Var;
    }

    @Override // defpackage.hya
    public final void H(int i, l68 l68Var) {
        l68 l68VarR0;
        long jL = this.a.l();
        m68 m68VarM = this.a.m();
        nb9 nb9Var = this.a;
        nb9Var.B = l68Var;
        r38 r38Var = nb9Var.m;
        nb9Var.x = r38Var != null ? r38Var.a() : false;
        nb9 nb9Var2 = this.a;
        r38 r38Var2 = nb9Var2.m;
        nb9Var2.D = (r38Var2 == null || (l68VarR0 = r38Var2.R0()) == null) ? null : l68VarR0.d;
        nb9 nb9Var3 = this.a;
        r38 r38Var3 = nb9Var3.m;
        nb9Var3.C = nb9.d(nb9Var3, r38Var3 != null ? r38Var3.h() : -1);
        nb9 nb9Var4 = this.a;
        r38 r38Var4 = nb9Var4.m;
        nb9.d(nb9Var4, r38Var4 != null ? r38Var4.i() : -1);
        r38 r38Var5 = this.a.m;
        if (r38Var5 != null) {
            r38Var5.n1();
        }
        nb9 nb9Var5 = this.a;
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var5.o) {
            Iterator it = nb9Var5.o.iterator();
            while (it.hasNext()) {
                ((ya9) it.next()).c(jL, m68VarM, nb9Var5.l(), nb9Var5.m());
            }
        }
    }

    @Override // defpackage.hya
    public final void Y(kya kyaVar, fya fyaVar) {
        float fE = kyaVar.e();
        nb9 nb9Var = this.a;
        r38 r38Var = nb9Var.m;
        if (r38Var != null) {
            r38Var.g(fE);
        }
        nb9Var.E = kyaVar.c();
        kyaVar.n();
        wi5 wi5Var = fyaVar.a;
        if (wi5Var.a.get(9)) {
            kyaVar.E0();
        }
        if (wi5Var.a.get(8)) {
            kyaVar.getRepeatMode();
        }
    }

    @Override // defpackage.hya
    public final void b0(z78 z78Var) {
        nb9 nb9Var = this.a;
        nb9Var.D = z78Var;
        int i = nb9.K;
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var.o) {
            Iterator it = nb9Var.o.iterator();
            while (it.hasNext()) {
            }
        }
    }

    @Override // defpackage.hya
    public final void h(int i) {
        l68 l68VarR0;
        int i2 = nb9.K;
        udd.q("nb9", "onPlaybackStateChanged " + i);
        nb9 nb9Var = this.a;
        nb9Var.v = i;
        r38 r38Var = nb9Var.m;
        nb9Var.y = r38Var != null && r38Var.getPlaybackState() == 2;
        nb9 nb9Var2 = this.a;
        r38 r38Var2 = nb9Var2.m;
        nb9Var2.x = r38Var2 != null ? r38Var2.a() : false;
        nb9 nb9Var3 = this.a;
        r38 r38Var3 = nb9Var3.m;
        nb9Var3.A = r38Var3 != null && r38Var3.getPlaybackState() == 4;
        nb9 nb9Var4 = this.a;
        r38 r38Var4 = nb9Var4.m;
        nb9Var4.B = r38Var4 != null ? r38Var4.R0() : null;
        nb9 nb9Var5 = this.a;
        r38 r38Var5 = nb9Var5.m;
        nb9Var5.D = (r38Var5 == null || (l68VarR0 = r38Var5.R0()) == null) ? null : l68VarR0.d;
        if (i == 1) {
            this.a.G.m(null, Float.valueOf(0.0f));
            nb9 nb9Var6 = this.a;
            nb9Var6.w = false;
            nb9Var6.f();
            nb9 nb9Var7 = this.a;
            udd.q("nb9", "notifyListeners");
            synchronized (nb9Var7.o) {
                Iterator it = nb9Var7.o.iterator();
                while (it.hasNext()) {
                    ((ya9) it.next()).e(nb9Var7.l(), nb9Var7.m(), nb9Var7.o());
                }
            }
            return;
        }
        if (i == 2) {
            nb9 nb9Var8 = this.a;
            udd.q("nb9", "notifyListeners");
            synchronized (nb9Var8.o) {
                Iterator it2 = nb9Var8.o.iterator();
                while (it2.hasNext()) {
                    ((ya9) it2.next()).d(nb9Var8.l(), nb9Var8.m());
                }
            }
            return;
        }
        if (i != 4) {
            return;
        }
        this.a.f();
        nb9 nb9Var9 = this.a;
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var9.o) {
            Iterator it3 = nb9Var9.o.iterator();
            while (it3.hasNext()) {
                ya9 ya9Var = (ya9) it3.next();
                nb9Var9.G.m(null, Float.valueOf(1.0f));
                ya9Var.f(nb9Var9.l(), nb9Var9.m());
            }
        }
    }

    @Override // defpackage.hya
    public final void n(boolean z) {
        r38 r38Var;
        int i = nb9.K;
        udd.q("nb9", "onIsPlayingChanged " + z);
        nb9 nb9Var = this.a;
        nb9Var.w = (z || (r38Var = nb9Var.m) == null || r38Var.getPlaybackState() != 3) ? false : true;
        r38 r38Var2 = this.a.m;
        if (r38Var2 != null) {
            r38Var2.n1();
        }
        nb9 nb9Var2 = this.a;
        nb9Var2.x = z;
        if (z) {
            nb9Var2.u();
            nb9 nb9Var3 = this.a;
            udd.q("nb9", "notifyListeners");
            synchronized (nb9Var3.o) {
                Iterator it = nb9Var3.o.iterator();
                while (it.hasNext()) {
                    ((ya9) it.next()).h(nb9Var3.l(), nb9Var3.m());
                }
            }
            return;
        }
        if (nb9Var2.w) {
            nb9Var2.f();
            nb9 nb9Var4 = this.a;
            udd.q("nb9", "notifyListeners");
            synchronized (nb9Var4.o) {
                Iterator it2 = nb9Var4.o.iterator();
                while (it2.hasNext()) {
                    ((ya9) it2.next()).i(nb9Var4.l(), nb9Var4.m());
                }
            }
        }
    }

    @Override // defpackage.hya
    public final void onRepeatModeChanged(int i) {
        nb9 nb9Var = this.a;
        int i2 = nb9.K;
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var.o) {
            Iterator it = nb9Var.o.iterator();
            while (it.hasNext()) {
                ((ya9) it.next()).getClass();
            }
        }
    }

    @Override // defpackage.hya
    public final void p0(wxa wxaVar) {
        float f = wxaVar.a;
        nb9 nb9Var = this.a;
        if (!(f == nb9Var.F)) {
            nb9Var.F = f;
            int i = nb9.K;
            udd.q("nb9", "notifyListeners");
            synchronized (nb9Var.o) {
                Iterator it = nb9Var.o.iterator();
                while (it.hasNext()) {
                    ((ya9) it.next()).q();
                }
            }
        }
    }

    @Override // defpackage.hya
    public final void q(jya jyaVar, jya jyaVar2, int i) {
        z78 z78Var;
        Integer num;
        String str;
        Long lH;
        if (i != 1 || jyaVar.b == jyaVar2.b) {
            return;
        }
        l68 l68Var = jyaVar.c;
        long jLongValue = (l68Var == null || (str = l68Var.a) == null || (lH = o0e.H(str)) == null) ? -1L : lH.longValue();
        ns7 ns7Var = m68.a;
        l68 l68Var2 = jyaVar.c;
        int iIntValue = (l68Var2 == null || (z78Var = l68Var2.d) == null || (num = z78Var.H) == null) ? -1 : num.intValue();
        ns7Var.getClass();
        m68 m68VarC = ns7.c(iIntValue);
        r38 r38Var = this.a.m;
        if (r38Var != null && jyaVar.b == r38Var.i()) {
            nb9 nb9Var = this.a;
            int i2 = nb9.K;
            udd.q("nb9", "notifyListeners");
            synchronized (nb9Var.o) {
                Iterator it = nb9Var.o.iterator();
                while (it.hasNext()) {
                    ((ya9) it.next()).j(jLongValue, m68VarC);
                }
            }
            return;
        }
        r38 r38Var2 = this.a.m;
        if (r38Var2 == null || jyaVar.b != r38Var2.h()) {
            return;
        }
        nb9 nb9Var2 = this.a;
        int i3 = nb9.K;
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var2.o) {
            Iterator it2 = nb9Var2.o.iterator();
            while (it2.hasNext()) {
                ((ya9) it2.next()).g(jLongValue, m68VarC);
            }
        }
    }

    @Override // defpackage.hya
    public final void x0(PlaybackException playbackException) {
        nb9 nb9Var = this.a;
        int i = nb9.K;
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var.o) {
            Iterator it = nb9Var.o.iterator();
            while (it.hasNext()) {
                ((ya9) it.next()).b(nb9Var.l(), nb9Var.m());
            }
        }
    }
}
