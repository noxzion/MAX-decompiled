package defpackage;

import android.media.MediaCodecInfo;
import android.view.View;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public abstract class u2 implements ko, kya, p0c {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ u2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.kya
    public long A() {
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            return -9223372036854775807L;
        }
        return oze.h0(vjeVarX0.n(n45Var.p0(), (tje) this.b, 0L).m);
    }

    @Override // defpackage.kya
    public void A0(int i, l68 l68Var) {
        n45 n45Var = (n45) this;
        n45Var.s0(ws6.n(l68Var), i, i + 1);
    }

    public abstract int B();

    @Override // defpackage.kya
    public void C0(l68 l68Var) {
        ((n45) this).O0(ws6.n(l68Var));
    }

    @Override // defpackage.kya
    public void D() {
        Y1(6);
    }

    @Override // defpackage.kya
    public void E() {
        V1(((n45) this).p0(), -9223372036854775807L, false);
    }

    @Override // defpackage.ko
    public void G1(int i, float f) {
    }

    @Override // defpackage.kya
    public void J0() {
        int iE;
        n45 n45Var = (n45) this;
        if (n45Var.x0().q() || n45Var.n()) {
            S1();
            return;
        }
        if (!j0()) {
            if (K1() && y1()) {
                V1(n45Var.p0(), -9223372036854775807L, false);
                return;
            } else {
                S1();
                return;
            }
        }
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            iE = -1;
        } else {
            int iP0 = n45Var.p0();
            n45Var.w2();
            int i = n45Var.V0;
            if (i == 1) {
                i = 0;
            }
            n45Var.w2();
            iE = vjeVarX0.e(iP0, i, n45Var.W0);
        }
        if (iE == -1) {
            S1();
        } else if (iE == n45Var.p0()) {
            V1(n45Var.p0(), -9223372036854775807L, true);
        } else {
            V1(iE, -9223372036854775807L, false);
        }
    }

    @Override // defpackage.kya
    public void K0() {
        n45 n45Var = (n45) this;
        n45Var.w2();
        X1(12, n45Var.L0);
    }

    @Override // defpackage.kya
    public boolean K1() {
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        return !vjeVarX0.q() && vjeVarX0.n(n45Var.p0(), (tje) this.b, 0L).a();
    }

    @Override // defpackage.kya
    public void L0() {
        n45 n45Var = (n45) this;
        n45Var.w2();
        X1(11, -n45Var.K0);
    }

    public abstract void L1(Object obj, Object obj2);

    @Override // defpackage.kya
    public boolean M() {
        int iL;
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            iL = -1;
        } else {
            int iP0 = n45Var.p0();
            n45Var.w2();
            int i = n45Var.V0;
            if (i == 1) {
                i = 0;
            }
            n45Var.w2();
            iL = vjeVarX0.l(iP0, i, n45Var.W0);
        }
        return iL != -1;
    }

    public void M1(u2 u2Var) {
        ((BitSet) this.b).or((BitSet) u2Var.b);
    }

    public abstract boolean N1();

    public abstract int O();

    public abstract uje O1();

    public d34 P1() {
        return (d34) ((t97) this.b).getValue();
    }

    public abstract void Q1();

    @Override // defpackage.kya
    public l68 R0() {
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            return null;
        }
        return vjeVarX0.n(n45Var.p0(), (tje) this.b, 0L).c;
    }

    public void R1(a34 a34Var) {
        P1().b(a34Var.b, null);
    }

    @Override // defpackage.kya
    public void S(int i) {
        ((n45) this).U(i, i + 1);
    }

    public void S1() {
        ((n45) this).w2();
    }

    @Override // defpackage.n0c
    public Object T0(Object obj, k77 k77Var) {
        return this.b;
    }

    public boolean T1(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        dfe dfeVar = (dfe) this.b;
        if (dfeVar == null) {
            return N1();
        }
        int iD = dfeVar.d(i, charSequence);
        if (iD == 0) {
            return true;
        }
        if (iD != 1) {
            return N1();
        }
        return false;
    }

    public boolean U1() {
        int i;
        jmd jmdVar = (jmd) this.b;
        View view = jmdVar.c.Y0;
        if (view != null) {
            i = 4;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(wn6.h(visibility, "Unknown visibility "));
                    }
                    i = 3;
                }
            }
        } else {
            i = 0;
        }
        int i2 = jmdVar.a;
        return i == i2 || !(i == 2 || i2 == 2);
    }

    @Override // defpackage.kya
    public void V() {
        n45 n45Var = (n45) this;
        if (n45Var.x0().q() || n45Var.n()) {
            S1();
            return;
        }
        boolean zM = M();
        if (K1() && !n1()) {
            if (zM) {
                Y1(7);
                return;
            } else {
                S1();
                return;
            }
        }
        if (zM) {
            long jK = n45Var.k();
            n45Var.w2();
            if (jK <= n45Var.M0) {
                Y1(7);
                return;
            }
        }
        W1(7, 0L);
    }

    public abstract void V1(int i, long j, boolean z);

    public void W1(int i, long j) {
        V1(((n45) this).p0(), j, false);
    }

    public void X1(int i, long j) {
        n45 n45Var = (n45) this;
        long jK = n45Var.k() + j;
        long jC = n45Var.c();
        if (jC != -9223372036854775807L) {
            jK = Math.min(jK, jC);
        }
        W1(i, Math.max(jK, 0L));
    }

    public void Y1(int i) {
        int iL;
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            iL = -1;
        } else {
            int iP0 = n45Var.p0();
            n45Var.w2();
            int i2 = n45Var.V0;
            if (i2 == 1) {
                i2 = 0;
            }
            n45Var.w2();
            iL = vjeVarX0.l(iP0, i2, n45Var.W0);
        }
        if (iL == -1) {
            S1();
        } else if (iL == n45Var.p0()) {
            V1(n45Var.p0(), -9223372036854775807L, true);
        } else {
            V1(iL, -9223372036854775807L, false);
        }
    }

    @Override // defpackage.kya
    public void Z(int i) {
        V1(i, -9223372036854775807L, false);
    }

    public boolean a() {
        n45 n45Var = (n45) this;
        return n45Var.getPlaybackState() == 3 && n45Var.u() && n45Var.v0() == 0;
    }

    public abstract long b0();

    @Override // defpackage.kya
    public void f0() {
        int iE;
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            iE = -1;
        } else {
            int iP0 = n45Var.p0();
            n45Var.w2();
            int i = n45Var.V0;
            if (i == 1) {
                i = 0;
            }
            n45Var.w2();
            iE = vjeVarX0.e(iP0, i, n45Var.W0);
        }
        if (iE == -1) {
            S1();
        } else if (iE == n45Var.p0()) {
            V1(n45Var.p0(), -9223372036854775807L, true);
        } else {
            V1(iE, -9223372036854775807L, false);
        }
    }

    public abstract int getRepeatMode();

    @Override // defpackage.kya
    public boolean j0() {
        int iE;
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            iE = -1;
        } else {
            int iP0 = n45Var.p0();
            n45Var.w2();
            int i = n45Var.V0;
            if (i == 1) {
                i = 0;
            }
            n45Var.w2();
            iE = vjeVarX0.e(iP0, i, n45Var.W0);
        }
        return iE != -1;
    }

    public abstract long k();

    public abstract boolean n();

    @Override // defpackage.kya
    public boolean n1() {
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        return !vjeVarX0.q() && vjeVarX0.n(n45Var.p0(), (tje) this.b, 0L).h;
    }

    public abstract int o0();

    @Override // defpackage.p0c
    public void o1(Object obj, k77 k77Var, Object obj2) {
        Object obj3 = this.b;
        this.b = obj2;
        L1(obj3, obj2);
    }

    @Override // defpackage.kya
    public long p() {
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        if (vjeVarX0.q()) {
            return -9223372036854775807L;
        }
        int iP0 = n45Var.p0();
        tje tjeVar = (tje) this.b;
        if (vjeVarX0.n(iP0, tjeVar, 0L).f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (oze.B(tjeVar.g) - tjeVar.f) - n45Var.b0();
    }

    public abstract int p0();

    public void pause() {
        ((n45) this).Y(false);
    }

    @Override // defpackage.kya
    public void play() {
        ((n45) this).Y(true);
    }

    public abstract long q();

    public void r(int i, long j) {
        V1(i, j, false);
    }

    @Override // defpackage.kya
    public void seekTo(long j) {
        W1(5, j);
    }

    @Override // defpackage.kya
    public void setPlaybackSpeed(float f) {
        n45 n45Var = (n45) this;
        n45Var.f(new wxa(f, n45Var.d().b));
    }

    @Override // defpackage.kya
    public void t(l68 l68Var, long j) {
        ((n45) this).H0(0, j, ws6.n(l68Var));
    }

    @Override // defpackage.kya
    public void t0(int i, int i2) {
        if (i != i2) {
            ((n45) this).u0(i, i + 1, i2);
        }
    }

    @Override // defpackage.kya
    public boolean t1(int i) {
        n45 n45Var = (n45) this;
        n45Var.w2();
        return n45Var.b1.a(i);
    }

    public String toString() {
        switch (this.a) {
            case 9:
                return "ObservableProperty(value=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.kya
    public void v() {
        ((n45) this).U(0, Integer.MAX_VALUE);
    }

    @Override // defpackage.kya
    public void w0(List list) {
        ((n45) this).d0(Integer.MAX_VALUE, list);
    }

    @Override // defpackage.kya
    public int x() {
        n45 n45Var = (n45) this;
        long jE0 = n45Var.e0();
        long jC = n45Var.c();
        if (jE0 == -9223372036854775807L || jC == -9223372036854775807L) {
            return 0;
        }
        if (jC == 0) {
            return 100;
        }
        return oze.j((int) ((jE0 * 100) / jC), 0, 100);
    }

    @Override // defpackage.kya
    public boolean y1() {
        n45 n45Var = (n45) this;
        vje vjeVarX0 = n45Var.x0();
        return !vjeVarX0.q() && vjeVarX0.n(n45Var.p0(), (tje) this.b, 0L).i;
    }

    public u2(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = new tje();
                break;
            case 4:
            case 5:
            default:
                this.b = new sje();
                break;
            case 6:
                this.b = new ArrayList();
                break;
            case 7:
                this.b = new BitSet(20);
                break;
            case 8:
                this.b = e34.a.getAccessor().d(d34.class);
                break;
        }
    }

    public u2(MediaCodecInfo mediaCodecInfo, String str) throws InvalidConfigException {
        this.a = 5;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.b = capabilitiesForType;
        } catch (RuntimeException e) {
            throw new InvalidConfigException(rf0.h("Unable to get CodecCapabilities for mime: ", str), e);
        }
    }
}
