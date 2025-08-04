package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class m45 extends u2 {
    public final y45 A0;
    public final oz2 B0;
    public final CopyOnWriteArraySet C0;
    public final pje D0;
    public final ArrayList E0;
    public final boolean F0;
    public final f44 G0;
    public final Looper H0;
    public final bf0 I0;
    public final y7e J0;
    public final g45 K0;
    public final i45 L0;
    public final p30 M0;
    public final qzd N0;
    public final om3 O0;
    public final gk9 P0;
    public final long Q0;
    public int R0;
    public int S0;
    public int T0;
    public boolean U0;
    public int V0;
    public final wtc W0;
    public final ga3 X;
    public xed X0;
    public final Context Y;
    public dya Y0;
    public final u2 Z;
    public y78 Z0;
    public final AudioTrack a1;
    public Object b1;
    public final ope c;
    public Surface c1;
    public final int d1;
    public int e1;
    public int f1;
    public final int g1;
    public final j20 h1;
    public float i1;
    public boolean j1;
    public final boolean k1;
    public boolean l1;
    public final sf4 m1;
    public y78 n1;
    public final dya o;
    public txa o1;
    public int p1;
    public long q1;
    public final pi0[] w0;
    public final du7 x0;
    public final g8e y0;
    public final z35 z0;

    static {
        a55.a("goog.exo.exoplayer");
    }

    public m45(p35 p35Var, u2 u2Var) {
        super(2);
        this.X = new ga3(false, 0);
        try {
            new StringBuilder(String.valueOf(Integer.toHexString(System.identityHashCode(this))).length() + 30 + String.valueOf(mze.e).length());
            Context context = p35Var.a;
            Looper looper = p35Var.i;
            this.Y = context.getApplicationContext();
            e26 e26Var = p35Var.h;
            y7e y7eVar = p35Var.b;
            this.G0 = (f44) e26Var.mo45apply(y7eVar);
            this.h1 = p35Var.j;
            this.d1 = p35Var.k;
            this.j1 = false;
            this.Q0 = p35Var.o;
            g45 g45Var = new g45(this);
            this.K0 = g45Var;
            this.L0 = new i45();
            Handler handler = new Handler(looper);
            pi0[] pi0VarArrA = ((hbe) p35Var.c.get()).a(handler, g45Var, g45Var, g45Var, g45Var);
            this.w0 = pi0VarArrA;
            swb.h(pi0VarArrA.length > 0);
            this.x0 = (du7) p35Var.e.get();
            this.I0 = (bf0) p35Var.g.get();
            this.F0 = p35Var.l;
            this.W0 = p35Var.m;
            this.H0 = looper;
            this.J0 = y7eVar;
            this.Z = u2Var == null ? this : u2Var;
            this.B0 = new oz2(looper, y7eVar, new z35(this));
            this.C0 = new CopyOnWriteArraySet();
            this.E0 = new ArrayList();
            this.X0 = new xed();
            this.c = new ope(new i9c[pi0VarArrA.length], new f55[pi0VarArrA.length], upe.b, (bu7) null);
            this.D0 = new pje();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            for (int i = 0; i < 20; i++) {
                int i2 = iArr[i];
                swb.h(!false);
                sparseBooleanArray.append(i2, true);
            }
            this.x0.getClass();
            swb.h(!false);
            sparseBooleanArray.append(29, true);
            swb.h(!false);
            vi5 vi5Var = new vi5(sparseBooleanArray);
            this.o = new dya(vi5Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i3 = 0; i3 < vi5Var.a.size(); i3++) {
                int iA = vi5Var.a(i3);
                swb.h(!false);
                sparseBooleanArray2.append(iA, true);
            }
            swb.h(!false);
            sparseBooleanArray2.append(4, true);
            swb.h(!false);
            sparseBooleanArray2.append(10, true);
            swb.h(!false);
            this.Y0 = new dya(new vi5(sparseBooleanArray2));
            this.y0 = this.J0.a(this.H0, null);
            z35 z35Var = new z35(this);
            this.z0 = z35Var;
            this.o1 = txa.h(this.c);
            this.G0.R(this.Z, this.H0);
            int i4 = mze.a;
            this.A0 = new y45(this.w0, this.x0, this.c, (c94) p35Var.f.get(), this.I0, this.R0, this.G0, this.W0, p35Var.n, false, this.H0, this.J0, z35Var, i4 < 31 ? new bza() : e45.a());
            this.i1 = 1.0f;
            this.R0 = 0;
            y78 y78Var = y78.W0;
            this.Z0 = y78Var;
            this.n1 = y78Var;
            int iGenerateAudioSessionId = -1;
            this.p1 = -1;
            if (i4 < 21) {
                AudioTrack audioTrack = this.a1;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.a1.release();
                    this.a1 = null;
                }
                if (this.a1 == null) {
                    this.a1 = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.g1 = this.a1.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) this.Y.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                if (audioManager != null) {
                    iGenerateAudioSessionId = audioManager.generateAudioSessionId();
                }
                this.g1 = iGenerateAudioSessionId;
            }
            e8c e8cVar = e8c.X;
            this.k1 = true;
            f44 f44Var = this.G0;
            f44Var.getClass();
            oz2 oz2Var = this.B0;
            oz2Var.getClass();
            ((CopyOnWriteArraySet) oz2Var.d).add(new oh7(f44Var));
            ((f54) this.I0).b(this.G0, new Handler(this.H0));
            this.C0.add(this.K0);
            ud udVar = new ud(context, handler, this.K0);
            n20 n20Var = (n20) udVar.o;
            Context context2 = (Context) udVar.c;
            if (udVar.b) {
                context2.unregisterReceiver(n20Var);
                udVar.b = false;
            }
            p30 p30Var = new p30(context, handler, this.K0);
            this.M0 = p30Var;
            if (!mze.a((j20) p30Var.i, null)) {
                p30Var.i = null;
                p30Var.d = 0;
            }
            qzd qzdVar = new qzd(context, handler, this.K0);
            this.N0 = qzdVar;
            int iX = mze.x(this.h1.c);
            if (qzdVar.d != iX) {
                qzdVar.d = iX;
                qzdVar.b();
                m45 m45Var = qzdVar.b.a;
                sf4 sf4VarA2 = a2(m45Var.N0);
                if (!sf4VarA2.equals(m45Var.m1)) {
                    m45Var.m1 = sf4VarA2;
                    m45Var.B0.m(29, new r34(20, sf4VarA2));
                }
            }
            om3 om3Var = new om3();
            this.O0 = om3Var;
            this.P0 = new gk9(context);
            this.m1 = a2(qzdVar);
            k2(1, 10, Integer.valueOf(this.g1));
            k2(2, 10, Integer.valueOf(this.g1));
            k2(1, 3, this.h1);
            k2(2, 4, Integer.valueOf(this.d1));
            k2(2, 5, 0);
            k2(1, 9, Boolean.valueOf(this.j1));
            k2(2, 7, this.L0);
            k2(6, 8, this.L0);
            this.X.g();
        } catch (Throwable th) {
            this.X.g();
            throw th;
        }
    }

    public static sf4 a2(qzd qzdVar) {
        qzdVar.getClass();
        int i = mze.a;
        AudioManager audioManager = qzdVar.c;
        return new sf4(0, i >= 28 ? audioManager.getStreamMinVolume(qzdVar.d) : 0, audioManager.getStreamMaxVolume(qzdVar.d));
    }

    public static long e2(txa txaVar) {
        sje sjeVar = new sje();
        pje pjeVar = new pje();
        txaVar.a.h(txaVar.b.a, pjeVar);
        long j = txaVar.c;
        if (j != -9223372036854775807L) {
            return pjeVar.X + j;
        }
        return txaVar.a.n(pjeVar.c, sjeVar, 0L).B0;
    }

    public static boolean f2(txa txaVar) {
        return txaVar.e == 3 && txaVar.l && txaVar.m == 0;
    }

    @Override // defpackage.u2, defpackage.kya
    public final int B() {
        s2();
        if (this.o1.a.q()) {
            return 0;
        }
        txa txaVar = this.o1;
        return txaVar.a.b(txaVar.b.a);
    }

    @Override // defpackage.u2, defpackage.kya
    public final int O() {
        s2();
        if (n()) {
            return this.o1.b.c;
        }
        return -1;
    }

    @Override // defpackage.u2
    public final uje O1() {
        s2();
        return this.o1.a;
    }

    @Override // defpackage.u2
    public final void Q1() {
        s2();
    }

    public final y78 Z1() {
        uje ujeVarO1 = O1();
        if (ujeVarO1.q()) {
            return this.n1;
        }
        j68 j68Var = ujeVarO1.n(p0(), (sje) this.b, 0L).c;
        w78 w78VarA = this.n1.a();
        y78 y78Var = j68Var.o;
        if (y78Var != null) {
            CharSequence charSequence = y78Var.a;
            if (charSequence != null) {
                w78VarA.a = charSequence;
            }
            CharSequence charSequence2 = y78Var.b;
            if (charSequence2 != null) {
                w78VarA.b = charSequence2;
            }
            CharSequence charSequence3 = y78Var.c;
            if (charSequence3 != null) {
                w78VarA.c = charSequence3;
            }
            CharSequence charSequence4 = y78Var.o;
            if (charSequence4 != null) {
                w78VarA.d = charSequence4;
            }
            CharSequence charSequence5 = y78Var.X;
            if (charSequence5 != null) {
                w78VarA.e = charSequence5;
            }
            CharSequence charSequence6 = y78Var.Y;
            if (charSequence6 != null) {
                w78VarA.f = charSequence6;
            }
            CharSequence charSequence7 = y78Var.Z;
            if (charSequence7 != null) {
                w78VarA.g = charSequence7;
            }
            Uri uri = y78Var.w0;
            if (uri != null) {
                w78VarA.h = uri;
            }
            zxb zxbVar = y78Var.x0;
            if (zxbVar != null) {
                w78VarA.i = zxbVar;
            }
            zxb zxbVar2 = y78Var.y0;
            if (zxbVar2 != null) {
                w78VarA.j = zxbVar2;
            }
            byte[] bArr = y78Var.z0;
            if (bArr != null) {
                w78VarA.k = (byte[]) bArr.clone();
                w78VarA.l = y78Var.A0;
            }
            Uri uri2 = y78Var.B0;
            if (uri2 != null) {
                w78VarA.m = uri2;
            }
            Integer num = y78Var.C0;
            if (num != null) {
                w78VarA.n = num;
            }
            Integer num2 = y78Var.D0;
            if (num2 != null) {
                w78VarA.o = num2;
            }
            Integer num3 = y78Var.E0;
            if (num3 != null) {
                w78VarA.p = num3;
            }
            Boolean bool = y78Var.F0;
            if (bool != null) {
                w78VarA.q = bool;
            }
            Integer num4 = y78Var.G0;
            if (num4 != null) {
                w78VarA.r = num4;
            }
            Integer num5 = y78Var.H0;
            if (num5 != null) {
                w78VarA.r = num5;
            }
            Integer num6 = y78Var.I0;
            if (num6 != null) {
                w78VarA.s = num6;
            }
            Integer num7 = y78Var.J0;
            if (num7 != null) {
                w78VarA.t = num7;
            }
            Integer num8 = y78Var.K0;
            if (num8 != null) {
                w78VarA.u = num8;
            }
            Integer num9 = y78Var.L0;
            if (num9 != null) {
                w78VarA.v = num9;
            }
            Integer num10 = y78Var.M0;
            if (num10 != null) {
                w78VarA.w = num10;
            }
            CharSequence charSequence8 = y78Var.N0;
            if (charSequence8 != null) {
                w78VarA.x = charSequence8;
            }
            CharSequence charSequence9 = y78Var.O0;
            if (charSequence9 != null) {
                w78VarA.y = charSequence9;
            }
            CharSequence charSequence10 = y78Var.P0;
            if (charSequence10 != null) {
                w78VarA.z = charSequence10;
            }
            Integer num11 = y78Var.Q0;
            if (num11 != null) {
                w78VarA.A = num11;
            }
            Integer num12 = y78Var.R0;
            if (num12 != null) {
                w78VarA.B = num12;
            }
            CharSequence charSequence11 = y78Var.S0;
            if (charSequence11 != null) {
                w78VarA.C = charSequence11;
            }
            CharSequence charSequence12 = y78Var.T0;
            if (charSequence12 != null) {
                w78VarA.D = charSequence12;
            }
            CharSequence charSequence13 = y78Var.U0;
            if (charSequence13 != null) {
                w78VarA.E = charSequence13;
            }
            Bundle bundle = y78Var.V0;
            if (bundle != null) {
                w78VarA.F = bundle;
            }
        }
        return new y78(w78VarA);
    }

    @Override // defpackage.u2, defpackage.kya
    public final long b0() {
        s2();
        if (!n()) {
            return k();
        }
        txa txaVar = this.o1;
        uje ujeVar = txaVar.a;
        Object obj = txaVar.b.a;
        pje pjeVar = this.D0;
        ujeVar.h(obj, pjeVar);
        txa txaVar2 = this.o1;
        return txaVar2.c == -9223372036854775807L ? mze.M(txaVar2.a.n(p0(), (sje) this.b, 0L).B0) : mze.M(pjeVar.X) + mze.M(this.o1.c);
    }

    public final kza b2(iza izaVar) {
        int iD2 = d2();
        uje ujeVar = this.o1.a;
        if (iD2 == -1) {
            iD2 = 0;
        }
        y45 y45Var = this.A0;
        return new kza(y45Var, izaVar, ujeVar, iD2, this.J0, y45Var.y0);
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        s2();
        if (!n()) {
            uje ujeVarO1 = O1();
            if (ujeVarO1.q()) {
                return -9223372036854775807L;
            }
            return mze.M(ujeVarO1.n(p0(), (sje) this.b, 0L).C0);
        }
        txa txaVar = this.o1;
        re8 re8Var = txaVar.b;
        uje ujeVar = txaVar.a;
        Object obj = re8Var.a;
        pje pjeVar = this.D0;
        ujeVar.h(obj, pjeVar);
        return mze.M(pjeVar.a(re8Var.b, re8Var.c));
    }

    public final long c2(txa txaVar) {
        if (txaVar.a.q()) {
            return mze.D(this.q1);
        }
        if (txaVar.b.a()) {
            return txaVar.s;
        }
        uje ujeVar = txaVar.a;
        re8 re8Var = txaVar.b;
        long j = txaVar.s;
        Object obj = re8Var.a;
        pje pjeVar = this.D0;
        ujeVar.h(obj, pjeVar);
        return j + pjeVar.X;
    }

    public final int d2() {
        if (this.o1.a.q()) {
            return this.p1;
        }
        txa txaVar = this.o1;
        return txaVar.a.h(txaVar.b.a, this.D0).c;
    }

    public final txa g2(txa txaVar, uje ujeVar, Pair pair) {
        List list;
        swb.e(ujeVar.q() || pair != null);
        uje ujeVar2 = txaVar.a;
        txa txaVarG = txaVar.g(ujeVar);
        if (ujeVar.q()) {
            re8 re8Var = txa.t;
            long jD = mze.D(this.q1);
            txa txaVarA = txaVarG.b(re8Var, jD, jD, jD, 0L, voe.o, this.c, e8c.X).a(re8Var);
            txaVarA.q = txaVarA.s;
            return txaVarA;
        }
        Object obj = txaVarG.b.a;
        int i = mze.a;
        boolean z = !obj.equals(pair.first);
        re8 re8Var2 = z ? new re8(pair.first) : txaVarG.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jD2 = mze.D(b0());
        if (!ujeVar2.q()) {
            jD2 -= ujeVar2.h(obj, this.D0).X;
        }
        if (z || jLongValue < jD2) {
            swb.h(!re8Var2.a());
            voe voeVar = z ? voe.o : txaVarG.h;
            ope opeVar = z ? this.c : txaVarG.i;
            if (z) {
                po5 po5Var = ws6.b;
                list = e8c.X;
            } else {
                list = txaVarG.j;
            }
            txa txaVarA2 = txaVarG.b(re8Var2, jLongValue, jLongValue, jLongValue, 0L, voeVar, opeVar, list).a(re8Var2);
            txaVarA2.q = jLongValue;
            return txaVarA2;
        }
        if (jLongValue != jD2) {
            swb.h(!re8Var2.a());
            long jMax = Math.max(0L, txaVarG.r - (jLongValue - jD2));
            long j = txaVarG.q;
            if (txaVarG.k.equals(txaVarG.b)) {
                j = jLongValue + jMax;
            }
            txa txaVarB = txaVarG.b(re8Var2, jLongValue, jLongValue, jLongValue, jMax, txaVarG.h, txaVarG.i, txaVarG.j);
            txaVarB.q = j;
            return txaVarB;
        }
        int iB = ujeVar.b(txaVarG.k.a);
        if (iB != -1 && ujeVar.g(iB, this.D0, false).c == ujeVar.h(re8Var2.a, this.D0).c) {
            return txaVarG;
        }
        ujeVar.h(re8Var2.a, this.D0);
        long jA = re8Var2.a() ? this.D0.a(re8Var2.b, re8Var2.c) : this.D0.o;
        txa txaVarA3 = txaVarG.b(re8Var2, txaVarG.s, txaVarG.s, txaVarG.d, jA - txaVarG.s, txaVarG.h, txaVarG.i, txaVarG.j).a(re8Var2);
        txaVarA3.q = jA;
        return txaVarA3;
    }

    @Override // defpackage.u2, defpackage.kya
    public final int getRepeatMode() {
        s2();
        return this.R0;
    }

    public final Pair h2(uje ujeVar, int i, long j) {
        if (ujeVar.q()) {
            this.p1 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.q1 = j;
            return null;
        }
        if (i == -1 || i >= ujeVar.p()) {
            i = ujeVar.a(false);
            j = mze.M(ujeVar.n(i, (sje) this.b, 0L).B0);
        }
        return ujeVar.j((sje) this.b, this.D0, i, mze.D(j));
    }

    public final void i2(int i, int i2) {
        if (i == this.e1 && i2 == this.f1) {
            return;
        }
        this.e1 = i;
        this.f1 = i2;
        this.B0.m(24, new a45(i, i2, 1));
    }

    public final void j2(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            this.E0.remove(i2);
        }
        xed xedVar = this.X0;
        int[] iArr = xedVar.b;
        int[] iArr2 = new int[iArr.length - i];
        int i3 = 0;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 < 0 || i5 >= i) {
                int i6 = i4 - i3;
                if (i5 >= 0) {
                    i5 -= i;
                }
                iArr2[i6] = i5;
            } else {
                i3++;
            }
        }
        this.X0 = new xed(iArr2, new Random(xedVar.a.nextLong()));
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final long k() {
        s2();
        return mze.M(c2(this.o1));
    }

    public final void k2(int i, int i2, Object obj) {
        for (pi0 pi0Var : this.w0) {
            if (pi0Var.a == i) {
                kza kzaVarB2 = b2(pi0Var);
                swb.h(!kzaVarB2.g);
                kzaVarB2.d = i2;
                swb.h(!kzaVarB2.g);
                kzaVarB2.e = obj;
                kzaVarB2.c();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l2(java.util.List r15, int r16, long r17, boolean r19) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.l2(java.util.List, int, long, boolean):void");
    }

    public final void m2(Surface surface) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (pi0 pi0Var : this.w0) {
            if (pi0Var.a == 2) {
                kza kzaVarB2 = b2(pi0Var);
                swb.h(!kzaVarB2.g);
                kzaVarB2.d = 1;
                swb.h(true ^ kzaVarB2.g);
                kzaVarB2.e = surface;
                kzaVarB2.c();
                arrayList.add(kzaVarB2);
            }
        }
        Object obj = this.b1;
        if (obj != null && obj != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((kza) it.next()).a(this.Q0);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj2 = this.b1;
            Surface surface2 = this.c1;
            if (obj2 == surface2) {
                surface2.release();
                this.c1 = null;
            }
        }
        this.b1 = surface;
        if (z) {
            n2(new ExoPlaybackException(2, new ExoTimeoutException("Detaching surface timed out."), 1003));
        }
    }

    @Override // defpackage.u2, defpackage.kya
    public final boolean n() {
        s2();
        return this.o1.b.a();
    }

    public final void n2(ExoPlaybackException exoPlaybackException) {
        txa txaVar = this.o1;
        txa txaVarA = txaVar.a(txaVar.b);
        txaVarA.q = txaVarA.s;
        txaVarA.r = 0L;
        txa txaVarF = txaVarA.f(1);
        if (exoPlaybackException != null) {
            txaVarF = txaVarF.e(exoPlaybackException);
        }
        txa txaVar2 = txaVarF;
        this.S0++;
        g8e g8eVar = this.A0.w0;
        g8eVar.getClass();
        e8e e8eVarB = g8e.b();
        e8eVarB.a = g8eVar.a.obtainMessage(6);
        e8eVarB.b();
        q2(txaVar2, 0, 1, false, txaVar2.a.q() && !this.o1.a.q(), 4, c2(txaVar2), -1);
    }

    @Override // defpackage.u2, defpackage.kya
    public final int o0() {
        s2();
        if (n()) {
            return this.o1.b.b;
        }
        return -1;
    }

    public final void o2() {
        int iL;
        int iE;
        dya dyaVar = this.Y0;
        int i = mze.a;
        u2 u2Var = this.Z;
        boolean zN = u2Var.n();
        uje ujeVarO1 = u2Var.O1();
        boolean zQ = ujeVarO1.q();
        sje sjeVar = (sje) u2Var.b;
        boolean z = !zQ && ujeVarO1.n(u2Var.p0(), sjeVar, 0L).w0;
        uje ujeVarO12 = u2Var.O1();
        if (ujeVarO12.q()) {
            iL = -1;
        } else {
            int iP0 = u2Var.p0();
            int repeatMode = u2Var.getRepeatMode();
            if (repeatMode == 1) {
                repeatMode = 0;
            }
            u2Var.Q1();
            iL = ujeVarO12.l(iP0, repeatMode, false);
        }
        boolean z2 = iL != -1;
        uje ujeVarO13 = u2Var.O1();
        if (ujeVarO13.q()) {
            iE = -1;
        } else {
            int iP02 = u2Var.p0();
            int repeatMode2 = u2Var.getRepeatMode();
            if (repeatMode2 == 1) {
                repeatMode2 = 0;
            }
            u2Var.Q1();
            iE = ujeVarO13.e(iP02, repeatMode2, false);
        }
        boolean z3 = iE != -1;
        uje ujeVarO14 = u2Var.O1();
        boolean z4 = !ujeVarO14.q() && ujeVarO14.n(u2Var.p0(), sjeVar, 0L).a();
        uje ujeVarO15 = u2Var.O1();
        boolean z5 = !ujeVarO15.q() && ujeVarO15.n(u2Var.p0(), sjeVar, 0L).x0;
        boolean zQ2 = u2Var.O1().q();
        c9 c9Var = new c9(19);
        vi5 vi5Var = this.o.a;
        ui5 ui5Var = (ui5) c9Var.b;
        ui5Var.getClass();
        for (int i2 = 0; i2 < vi5Var.a.size(); i2++) {
            ui5Var.a(vi5Var.a(i2));
        }
        boolean z6 = !zN;
        c9Var.g(4, z6);
        c9Var.g(5, z && !zN);
        c9Var.g(6, z2 && !zN);
        c9Var.g(7, !zQ2 && (z2 || !z4 || z) && !zN);
        c9Var.g(8, z3 && !zN);
        c9Var.g(9, !zQ2 && (z3 || (z4 && z5)) && !zN);
        c9Var.g(10, z6);
        c9Var.g(11, z && !zN);
        c9Var.g(12, z && !zN);
        dya dyaVar2 = new dya(ui5Var.d());
        this.Y0 = dyaVar2;
        if (dyaVar2.equals(dyaVar)) {
            return;
        }
        this.B0.l(13, new z35(this));
    }

    @Override // defpackage.u2, defpackage.kya
    public final int p0() {
        s2();
        int iD2 = d2();
        if (iD2 == -1) {
            return 0;
        }
        return iD2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void p2(int i, int i2, boolean z) {
        int i3 = 0;
        ?? r4 = (!z || i == -1) ? 0 : 1;
        if (r4 != 0 && i != 1) {
            i3 = 1;
        }
        txa txaVar = this.o1;
        if (txaVar.l == r4 && txaVar.m == i3) {
            return;
        }
        this.S0++;
        txa txaVarD = txaVar.d(i3, r4);
        g8e g8eVar = this.A0.w0;
        g8eVar.getClass();
        e8e e8eVarB = g8e.b();
        e8eVarB.a = g8eVar.a.obtainMessage(1, r4, i3);
        e8eVarB.b();
        q2(txaVarD, 0, i2, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // defpackage.u2, defpackage.kya
    public final long q() {
        s2();
        return mze.M(this.o1.r);
    }

    public final void q2(final txa txaVar, final int i, final int i2, boolean z, boolean z2, int i3, long j, int i4) {
        Pair pair;
        int i5;
        j68 j68Var;
        boolean z3;
        boolean z4;
        int i6;
        Object obj;
        j68 j68Var2;
        Object obj2;
        int i7;
        long j2;
        long j3;
        long jE2;
        long jE22;
        Object obj3;
        j68 j68Var3;
        Object obj4;
        int i8;
        txa txaVar2 = this.o1;
        this.o1 = txaVar;
        boolean z5 = !txaVar2.a.equals(txaVar.a);
        uje ujeVar = txaVar2.a;
        uje ujeVar2 = txaVar.a;
        if (ujeVar2.q() && ujeVar.q()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (ujeVar2.q() != ujeVar.q()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else {
            re8 re8Var = txaVar2.b;
            Object obj5 = re8Var.a;
            pje pjeVar = this.D0;
            int i9 = ujeVar.h(obj5, pjeVar).c;
            sje sjeVar = (sje) this.b;
            Object obj6 = ujeVar.n(i9, sjeVar, 0L).a;
            re8 re8Var2 = txaVar.b;
            if (obj6.equals(ujeVar2.n(ujeVar2.h(re8Var2.a, pjeVar).c, sjeVar, 0L).a)) {
                pair = (z2 && i3 == 0 && re8Var.d < re8Var2.d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z2 && i3 == 0) {
                    i5 = 1;
                } else if (z2 && i3 == 1) {
                    i5 = 2;
                } else {
                    if (!z5) {
                        throw new IllegalStateException();
                    }
                    i5 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        y78 y78VarZ1 = this.Z0;
        if (zBooleanValue) {
            j68Var = !txaVar.a.q() ? txaVar.a.n(txaVar.a.h(txaVar.b.a, this.D0).c, (sje) this.b, 0L).c : null;
            this.n1 = y78.W0;
        } else {
            j68Var = null;
        }
        if (zBooleanValue || !txaVar2.j.equals(txaVar.j)) {
            w78 w78VarA = this.n1.a();
            List list = txaVar.j;
            for (int i10 = 0; i10 < list.size(); i10++) {
                y29 y29Var = (y29) list.get(i10);
                int i11 = 0;
                while (true) {
                    w29[] w29VarArr = y29Var.a;
                    if (i11 < w29VarArr.length) {
                        w29VarArr[i11].p(w78VarA);
                        i11++;
                    }
                }
            }
            this.n1 = new y78(w78VarA);
            y78VarZ1 = Z1();
        }
        boolean z6 = !y78VarZ1.equals(this.Z0);
        this.Z0 = y78VarZ1;
        boolean z7 = txaVar2.l != txaVar.l;
        boolean z8 = txaVar2.e != txaVar.e;
        if (z8 || z7) {
            r2();
        }
        boolean z9 = txaVar2.g != txaVar.g;
        if (!txaVar2.a.equals(txaVar.a)) {
            final int i12 = 0;
            this.B0.l(0, new kh7() { // from class: x35
                @Override // defpackage.kh7
                public final void invoke(Object obj7) {
                    gya gyaVar = (gya) obj7;
                    switch (i12) {
                        case 0:
                            uje ujeVar3 = txaVar.a;
                            gyaVar.y(i);
                            break;
                        default:
                            gyaVar.d(i, txaVar.l);
                            break;
                    }
                }
            });
        }
        if (z2) {
            pje pjeVar2 = new pje();
            if (txaVar2.a.q()) {
                z3 = z8;
                z4 = z9;
                i6 = i4;
                obj = null;
                j68Var2 = null;
                obj2 = null;
                i7 = -1;
            } else {
                Object obj7 = txaVar2.b.a;
                txaVar2.a.h(obj7, pjeVar2);
                int i13 = pjeVar2.c;
                int iB = txaVar2.a.b(obj7);
                z3 = z8;
                z4 = z9;
                obj2 = obj7;
                obj = txaVar2.a.n(i13, (sje) this.b, 0L).a;
                j68Var2 = ((sje) this.b).c;
                i6 = i13;
                i7 = iB;
            }
            if (i3 == 0) {
                if (txaVar2.b.a()) {
                    re8 re8Var3 = txaVar2.b;
                    jE2 = pjeVar2.a(re8Var3.b, re8Var3.c);
                    jE22 = e2(txaVar2);
                } else if (txaVar2.b.e != -1) {
                    jE2 = e2(this.o1);
                    jE22 = jE2;
                } else {
                    j2 = pjeVar2.X;
                    j3 = pjeVar2.o;
                    jE2 = j2 + j3;
                    jE22 = jE2;
                }
            } else if (txaVar2.b.a()) {
                jE2 = txaVar2.s;
                jE22 = e2(txaVar2);
            } else {
                j2 = pjeVar2.X;
                j3 = txaVar2.s;
                jE2 = j2 + j3;
                jE22 = jE2;
            }
            long jM = mze.M(jE2);
            long jM2 = mze.M(jE22);
            re8 re8Var4 = txaVar2.b;
            iya iyaVar = new iya(obj, i6, j68Var2, obj2, i7, jM, jM2, re8Var4.b, re8Var4.c);
            int iP0 = p0();
            if (this.o1.a.q()) {
                obj3 = null;
                j68Var3 = null;
                obj4 = null;
                i8 = -1;
            } else {
                txa txaVar3 = this.o1;
                Object obj8 = txaVar3.b.a;
                txaVar3.a.h(obj8, this.D0);
                int iB2 = this.o1.a.b(obj8);
                uje ujeVar3 = this.o1.a;
                sje sjeVar2 = (sje) this.b;
                i8 = iB2;
                obj3 = ujeVar3.n(iP0, sjeVar2, 0L).a;
                j68Var3 = sjeVar2.c;
                obj4 = obj8;
            }
            long jM3 = mze.M(j);
            long jM4 = this.o1.b.a() ? mze.M(e2(this.o1)) : jM3;
            re8 re8Var5 = this.o1.b;
            this.B0.l(11, new ph0(i3, iyaVar, new iya(obj3, iP0, j68Var3, obj4, i8, jM3, jM4, re8Var5.b, re8Var5.c), 5));
        } else {
            z3 = z8;
            z4 = z9;
        }
        if (zBooleanValue) {
            this.B0.l(1, new hc0(iIntValue, 5, j68Var));
        }
        if (txaVar2.f != txaVar.f) {
            final int i14 = 0;
            this.B0.l(10, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj9) {
                    gya gyaVar = (gya) obj9;
                    switch (i14) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
            if (txaVar.f != null) {
                final int i15 = 1;
                this.B0.l(10, new kh7() { // from class: v35
                    @Override // defpackage.kh7
                    public final void invoke(Object obj9) {
                        gya gyaVar = (gya) obj9;
                        switch (i15) {
                            case 0:
                                gyaVar.G(txaVar.f);
                                break;
                            case 1:
                                gyaVar.r(txaVar.f);
                                break;
                            case 2:
                                gyaVar.t((upe) txaVar.i.Y);
                                break;
                            case 3:
                                txa txaVar4 = txaVar;
                                boolean z10 = txaVar4.g;
                                gyaVar.getClass();
                                gyaVar.c(txaVar4.g);
                                break;
                            case 4:
                                txa txaVar5 = txaVar;
                                gyaVar.l(txaVar5.e, txaVar5.l);
                                break;
                            case 5:
                                gyaVar.h(txaVar.e);
                                break;
                            case 6:
                                gyaVar.b(txaVar.m);
                                break;
                            case 7:
                                gyaVar.n(m45.f2(txaVar));
                                break;
                            default:
                                gyaVar.x(txaVar.n);
                                break;
                        }
                    }
                });
            }
        }
        ope opeVar = txaVar2.i;
        ope opeVar2 = txaVar.i;
        if (opeVar != opeVar2) {
            du7 du7Var = this.x0;
            Object obj9 = opeVar2.c;
            du7Var.getClass();
            du7Var.c = (bu7) obj9;
            this.B0.l(2, new e44(txaVar, 10, new epe((f55[]) txaVar.i.X)));
            final int i16 = 2;
            this.B0.l(2, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i16) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (z6) {
            this.B0.l(14, new r34(14, this.Z0));
        }
        if (z4) {
            final int i17 = 3;
            this.B0.l(3, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i17) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (z3 || z7) {
            final int i18 = 4;
            this.B0.l(-1, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i18) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (z3) {
            final int i19 = 5;
            this.B0.l(4, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i19) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (z7) {
            final int i20 = 1;
            this.B0.l(5, new kh7() { // from class: x35
                @Override // defpackage.kh7
                public final void invoke(Object obj72) {
                    gya gyaVar = (gya) obj72;
                    switch (i20) {
                        case 0:
                            uje ujeVar32 = txaVar.a;
                            gyaVar.y(i2);
                            break;
                        default:
                            gyaVar.d(i2, txaVar.l);
                            break;
                    }
                }
            });
        }
        if (txaVar2.m != txaVar.m) {
            final int i21 = 6;
            this.B0.l(6, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i21) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (f2(txaVar2) != f2(txaVar)) {
            final int i22 = 7;
            this.B0.l(7, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i22) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (!txaVar2.n.equals(txaVar.n)) {
            final int i23 = 8;
            this.B0.l(12, new kh7() { // from class: v35
                @Override // defpackage.kh7
                public final void invoke(Object obj92) {
                    gya gyaVar = (gya) obj92;
                    switch (i23) {
                        case 0:
                            gyaVar.G(txaVar.f);
                            break;
                        case 1:
                            gyaVar.r(txaVar.f);
                            break;
                        case 2:
                            gyaVar.t((upe) txaVar.i.Y);
                            break;
                        case 3:
                            txa txaVar4 = txaVar;
                            boolean z10 = txaVar4.g;
                            gyaVar.getClass();
                            gyaVar.c(txaVar4.g);
                            break;
                        case 4:
                            txa txaVar5 = txaVar;
                            gyaVar.l(txaVar5.e, txaVar5.l);
                            break;
                        case 5:
                            gyaVar.h(txaVar.e);
                            break;
                        case 6:
                            gyaVar.b(txaVar.m);
                            break;
                        case 7:
                            gyaVar.n(m45.f2(txaVar));
                            break;
                        default:
                            gyaVar.x(txaVar.n);
                            break;
                    }
                }
            });
        }
        if (z) {
            this.B0.l(-1, new i74(19));
        }
        o2();
        this.B0.h();
        if (txaVar2.o != txaVar.o) {
            Iterator it = this.C0.iterator();
            while (it.hasNext()) {
                ((g45) it.next()).getClass();
            }
        }
        if (txaVar2.p != txaVar.p) {
            Iterator it2 = this.C0.iterator();
            while (it2.hasNext()) {
                ((g45) it2.next()).a.r2();
            }
        }
    }

    @Override // defpackage.u2, defpackage.kya
    public final void r(int i, long j) {
        s2();
        f44 f44Var = this.G0;
        if (!f44Var.w0) {
            fd fdVarA = f44Var.a();
            f44Var.w0 = true;
            f44Var.Q(fdVarA, -1, new no3(22));
        }
        uje ujeVar = this.o1.a;
        if (i < 0 || (!ujeVar.q() && i >= ujeVar.p())) {
            throw new IllegalSeekPositionException();
        }
        this.S0++;
        if (n()) {
            t45 t45Var = new t45(this.o1);
            t45Var.a(1);
            m45 m45Var = this.z0.a;
            m45Var.y0.a.post(new ii4(m45Var, 19, t45Var));
            return;
        }
        s2();
        int i2 = this.o1.e != 1 ? 2 : 1;
        int iP0 = p0();
        txa txaVarG2 = g2(this.o1.f(i2), ujeVar, h2(ujeVar, i, j));
        this.A0.w0.a(3, new w45(ujeVar, i, mze.D(j))).b();
        q2(txaVarG2, 0, 1, true, true, 1, c2(txaVarG2), iP0);
    }

    public final void r2() {
        s2();
        int i = this.o1.e;
        gk9 gk9Var = this.P0;
        om3 om3Var = this.O0;
        if (i != 1) {
            if (i == 2 || i == 3) {
                s2();
                boolean z = this.o1.p;
                u();
                om3Var.getClass();
                u();
                gk9Var.getClass();
                return;
            }
            if (i != 4) {
                throw new IllegalStateException();
            }
        }
        om3Var.getClass();
        gk9Var.getClass();
    }

    public final void s2() {
        this.X.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.H0;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i = mze.a;
            Locale locale = Locale.US;
            String strI = c3d.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            if (this.k1) {
                throw new IllegalStateException(strI);
            }
            oyb.b(strI, this.l1 ? null : new IllegalStateException());
            this.l1 = true;
        }
    }

    @Override // defpackage.kya
    public final boolean u() {
        s2();
        return this.o1.l;
    }
}
