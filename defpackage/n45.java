package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class n45 extends u2 {
    public final z45 A0;
    public final qh7 B0;
    public final CopyOnWriteArraySet C0;
    public final qje D0;
    public final ArrayList E0;
    public final boolean F0;
    public final qe8 G0;
    public final g44 H0;
    public final Looper I0;
    public final cf0 J0;
    public final long K0;
    public final long L0;
    public final long M0;
    public final z7e N0;
    public final h45 O0;
    public final j45 P0;
    public final ud Q0;
    public final p30 R0;
    public final m54 S0;
    public final ga3 T0;
    public final long U0;
    public int V0;
    public boolean W0;
    public final ga3 X;
    public int X0;
    public final Context Y;
    public int Y0;
    public final kya Z;
    public boolean Z0;
    public yed a1;
    public eya b1;
    public final ope c;
    public z78 c1;
    public z78 d1;
    public AudioTrack e1;
    public Object f1;
    public Surface g1;
    public final int h1;
    public gjd i1;
    public final int j1;
    public k20 k1;
    public float l1;
    public boolean m1;
    public vw3 n1;
    public final eya o;
    public final boolean o1;
    public boolean p1;
    public final int q1;
    public boolean r1;
    public final uf4 s1;
    public r8f t1;
    public z78 u1;
    public uxa v1;
    public final qi0[] w0;
    public int w1;
    public final eu7 x0;
    public long x1;
    public final h8e y0;
    public final b45 z0;

    static {
        g78.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kya, n45, u2] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5, types: [n45] */
    public n45(q35 q35Var) throws Throwable {
        n45 n45Var;
        int i = 0;
        ?? u2Var = new u2(3);
        u2Var.X = new ga3(false, 1);
        try {
            ez3.M("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + oze.e + "]");
            Context context = q35Var.a;
            Context applicationContext = context.getApplicationContext();
            u2Var.Y = applicationContext;
            g44 g44Var = (g44) q35Var.h.mo45apply(q35Var.b);
            u2Var.H0 = g44Var;
            u2Var.q1 = q35Var.j;
            u2Var.k1 = q35Var.k;
            u2Var.h1 = q35Var.l;
            u2Var.m1 = false;
            u2Var.U0 = q35Var.t;
            h45 h45Var = new h45(u2Var);
            u2Var.O0 = h45Var;
            u2Var.P0 = new j45();
            Handler handler = new Handler(q35Var.i);
            qi0[] qi0VarArrA = ((k9c) q35Var.c.get()).a(handler, h45Var, h45Var, h45Var, h45Var);
            u2Var.w0 = qi0VarArrA;
            oyb.k(qi0VarArrA.length > 0);
            eu7 eu7Var = (eu7) q35Var.e.get();
            u2Var.x0 = eu7Var;
            u2Var.G0 = (qe8) q35Var.d.get();
            cf0 cf0Var = (cf0) q35Var.g.get();
            u2Var.J0 = cf0Var;
            u2Var.F0 = q35Var.m;
            xtc xtcVar = q35Var.n;
            u2Var.K0 = q35Var.o;
            u2Var.L0 = q35Var.p;
            u2Var.M0 = q35Var.q;
            Looper looper = q35Var.i;
            u2Var.I0 = looper;
            z7e z7eVar = q35Var.b;
            u2Var.N0 = z7eVar;
            u2Var.Z = u2Var;
            u2Var.B0 = new qh7(looper, z7eVar, new b45(u2Var, i));
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            u2Var.C0 = copyOnWriteArraySet;
            u2Var.E0 = new ArrayList();
            u2Var.a1 = new yed();
            ope opeVar = new ope(new j9c[qi0VarArrA.length], new g55[qi0VarArrA.length], spe.b, (cu7) null);
            u2Var.c = opeVar;
            u2Var.D0 = new qje();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = length;
                int i4 = iArr[i2];
                oyb.k(!false);
                sparseBooleanArray.append(i4, true);
                i2++;
                length = i3;
                iArr = iArr;
            }
            eu7Var.getClass();
            oyb.k(!false);
            sparseBooleanArray.append(29, true);
            oyb.k(!false);
            wi5 wi5Var = new wi5(sparseBooleanArray);
            u2Var.o = new eya(wi5Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            int i5 = 0;
            while (i5 < wi5Var.a.size()) {
                int iB = wi5Var.b(i5);
                oyb.k(!false);
                sparseBooleanArray2.append(iB, true);
                i5++;
                wi5Var = wi5Var;
            }
            oyb.k(!false);
            sparseBooleanArray2.append(4, true);
            oyb.k(!false);
            sparseBooleanArray2.append(10, true);
            oyb.k(!false);
            u2Var.b1 = new eya(new wi5(sparseBooleanArray2));
            u2Var.y0 = z7eVar.a(looper, null);
            b45 b45Var = new b45(u2Var, 3);
            u2Var.z0 = b45Var;
            u2Var.v1 = uxa.i(opeVar);
            g44Var.K(u2Var, looper);
            int i6 = oze.a;
            String str = q35Var.w;
            cza czaVar = i6 < 31 ? new cza(str) : f45.a(applicationContext, u2Var, q35Var.u, str);
            pi7 pi7Var = (pi7) q35Var.f.get();
            int i7 = u2Var.V0;
            boolean z = u2Var.W0;
            try {
                u2Var = this;
                u2Var.A0 = new z45(qi0VarArrA, eu7Var, opeVar, pi7Var, cf0Var, i7, z, g44Var, xtcVar, q35Var.r, q35Var.s, looper, z7eVar, b45Var, czaVar);
                u2Var.l1 = 1.0f;
                u2Var.V0 = 0;
                z78 z78Var = z78.J;
                u2Var.c1 = z78Var;
                u2Var.d1 = z78Var;
                u2Var.u1 = z78Var;
                u2Var.w1 = -1;
                if (i6 < 21) {
                    AudioTrack audioTrack = u2Var.e1;
                    if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                        u2Var.e1.release();
                        u2Var.e1 = null;
                    }
                    if (u2Var.e1 == null) {
                        u2Var.e1 = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                    }
                    u2Var.j1 = u2Var.e1.getAudioSessionId();
                } else {
                    AudioManager audioManager = (AudioManager) u2Var.Y.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    u2Var.j1 = audioManager == null ? -1 : audioManager.generateAudioSessionId();
                }
                u2Var.n1 = vw3.c;
                u2Var.o1 = true;
                u2Var.z(u2Var.H0);
                Handler handler2 = new Handler(looper);
                g44 g44Var2 = u2Var.H0;
                g54 g54Var = (g54) cf0Var;
                g54Var.getClass();
                g44Var2.getClass();
                ea6 ea6Var = g54Var.b;
                ea6Var.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ea6Var.b;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    af0 af0Var = (af0) it.next();
                    if (af0Var.b == g44Var2) {
                        af0Var.c = true;
                        copyOnWriteArrayList.remove(af0Var);
                    }
                }
                copyOnWriteArrayList.add(new af0(handler2, g44Var2));
                copyOnWriteArraySet.add(u2Var.O0);
                ud udVar = new ud(context, handler, u2Var.O0);
                u2Var.Q0 = udVar;
                udVar.v();
                p30 p30Var = new p30(context, handler, u2Var.O0);
                u2Var.R0 = p30Var;
                p30Var.b(null);
                m54 m54Var = new m54();
                context.getApplicationContext();
                u2Var.S0 = m54Var;
                ga3 ga3Var = new ga3(context);
                u2Var.T0 = ga3Var;
                ga3Var.h();
                mu0 mu0Var = new mu0(0);
                mu0Var.c = 0;
                mu0Var.d = 0;
                u2Var.s1 = mu0Var.b();
                u2Var.t1 = r8f.e;
                u2Var.i1 = gjd.c;
                u2Var.x0.a(u2Var.k1);
                u2Var.n2(1, 10, Integer.valueOf(u2Var.j1));
                u2Var.n2(2, 10, Integer.valueOf(u2Var.j1));
                u2Var.n2(1, 3, u2Var.k1);
                u2Var.n2(2, 4, Integer.valueOf(u2Var.h1));
                u2Var.n2(2, 5, 0);
                u2Var.n2(1, 9, Boolean.valueOf(u2Var.m1));
                u2Var.n2(2, 7, u2Var.P0);
                u2Var.n2(6, 8, u2Var.P0);
                u2Var.n2(-1, 16, Integer.valueOf(u2Var.q1));
                u2Var.X.g();
            } catch (Throwable th) {
                th = th;
                n45Var = this;
                n45Var.X.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            n45Var = u2Var;
        }
    }

    public static long h2(uxa uxaVar) {
        tje tjeVar = new tje();
        qje qjeVar = new qje();
        uxaVar.a.h(uxaVar.b.a, qjeVar);
        long j = uxaVar.c;
        if (j != -9223372036854775807L) {
            return qjeVar.e + j;
        }
        return uxaVar.a.n(qjeVar.c, tjeVar, 0L).l;
    }

    @Override // defpackage.u2, defpackage.kya
    public final int B() {
        w2();
        if (this.v1.a.q()) {
            return 0;
        }
        uxa uxaVar = this.v1;
        return uxaVar.a.b(uxaVar.b.a);
    }

    @Override // defpackage.kya
    public final r8f C() {
        w2();
        return this.t1;
    }

    @Override // defpackage.kya
    public final void D0() {
        w2();
    }

    @Override // defpackage.kya
    public final boolean E0() {
        w2();
        return this.W0;
    }

    @Override // defpackage.kya
    public final k20 F() {
        w2();
        return this.k1;
    }

    @Override // defpackage.kya
    public final mpe F0() {
        w2();
        return ((bc4) this.x0).f();
    }

    @Override // defpackage.kya
    public final long G0() {
        w2();
        if (this.v1.a.q()) {
            return this.x1;
        }
        uxa uxaVar = this.v1;
        if (uxaVar.k.d != uxaVar.b.d) {
            return oze.h0(uxaVar.a.n(p0(), (tje) this.b, 0L).m);
        }
        long j = uxaVar.q;
        if (this.v1.k.b()) {
            uxa uxaVar2 = this.v1;
            qje qjeVarH = uxaVar2.a.h(uxaVar2.k.a, this.D0);
            long jD = qjeVarH.d(this.v1.k.b);
            j = jD == Long.MIN_VALUE ? qjeVarH.d : jD;
        }
        uxa uxaVar3 = this.v1;
        vje vjeVar = uxaVar3.a;
        Object obj = uxaVar3.k.a;
        qje qjeVar = this.D0;
        vjeVar.h(obj, qjeVar);
        return oze.h0(j + qjeVar.e);
    }

    @Override // defpackage.kya
    public final void H(int i, boolean z) {
        w2();
    }

    @Override // defpackage.kya
    public final void H0(int i, long j, List list) {
        w2();
        ArrayList arrayListC2 = c2(list);
        w2();
        o2(arrayListC2, i, j, false);
    }

    @Override // defpackage.kya
    public final uf4 I() {
        w2();
        return this.s1;
    }

    @Override // defpackage.kya
    public final void I0(int i) {
        w2();
    }

    @Override // defpackage.kya
    public final void J() {
        w2();
    }

    @Override // defpackage.kya
    public final void L(int i, int i2) {
        w2();
    }

    @Override // defpackage.kya
    public final void N(int i) {
        w2();
    }

    @Override // defpackage.kya
    public final z78 N0() {
        w2();
        return this.c1;
    }

    @Override // defpackage.u2, defpackage.kya
    public final int O() {
        w2();
        if (n()) {
            return this.v1.b.c;
        }
        return -1;
    }

    @Override // defpackage.kya
    public final void O0(List list) {
        w2();
        ArrayList arrayListC2 = c2(list);
        w2();
        o2(arrayListC2, -1, -9223372036854775807L, true);
    }

    @Override // defpackage.kya
    public final long P0() {
        w2();
        return this.K0;
    }

    @Override // defpackage.kya
    public final void Q(mpe mpeVar) {
        w2();
        eu7 eu7Var = this.x0;
        eu7Var.getClass();
        if (mpeVar.equals(((bc4) eu7Var).f())) {
            return;
        }
        eu7Var.b(mpeVar);
        this.B0.f(19, new d45(mpeVar, 0));
    }

    @Override // defpackage.kya
    public final void U(int i, int i2) {
        w2();
        oyb.d(i >= 0 && i2 >= i);
        int size = this.E0.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        uxa uxaVarL2 = l2(this.v1, i, iMin);
        t2(uxaVarL2, 0, !uxaVarL2.b.a.equals(this.v1.b.a), 4, e2(uxaVarL2), -1, false);
    }

    @Override // defpackage.u2
    public final void V1(int i, long j, boolean z) {
        w2();
        if (i == -1) {
            return;
        }
        oyb.d(i >= 0);
        vje vjeVar = this.v1.a;
        if (vjeVar.q() || i < vjeVar.p()) {
            g44 g44Var = this.H0;
            if (!g44Var.x0) {
                gd gdVarA = g44Var.a();
                g44Var.x0 = true;
                g44Var.J(gdVarA, -1, new t34(14));
            }
            this.X0++;
            if (n()) {
                ez3.j0("seekTo ignored because an ad is playing");
                u45 u45Var = new u45(this.v1);
                u45Var.d(1);
                n45 n45Var = this.z0.b;
                n45Var.y0.d(new ii4(n45Var, 18, u45Var));
                return;
            }
            uxa uxaVarG = this.v1;
            int i2 = uxaVarG.e;
            if (i2 == 3 || (i2 == 4 && !vjeVar.q())) {
                uxaVarG = this.v1.g(2);
            }
            int iP0 = p0();
            uxa uxaVarI2 = i2(uxaVarG, vjeVar, j2(vjeVar, i, j));
            this.A0.w0.a(3, new x45(vjeVar, i, oze.S(j))).b();
            t2(uxaVarI2, 0, true, 1, e2(uxaVarI2), iP0, z);
        }
    }

    @Override // defpackage.kya
    public final PlaybackException X() {
        w2();
        return this.v1.f;
    }

    @Override // defpackage.kya
    public final void Y(boolean z) {
        w2();
        int iD = this.R0.d(getPlaybackState(), z);
        s2(iD, iD == -1 ? 2 : 1, z);
    }

    public final ArrayList Z1(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            nf8 nf8Var = new nf8((zh0) list.get(i2), this.F0);
            arrayList.add(nf8Var);
            this.E0.add(i2 + i, new l45(nf8Var.b, nf8Var.a));
        }
        this.a1 = this.a1.a(i, arrayList.size());
        return arrayList;
    }

    @Override // defpackage.kya
    public final long a0() {
        w2();
        return this.L0;
    }

    public final uxa a2(uxa uxaVar, int i, ArrayList arrayList) {
        vje vjeVar = uxaVar.a;
        this.X0++;
        ArrayList arrayListZ1 = Z1(i, arrayList);
        uza uzaVar = new uza(this.E0, this.a1);
        uxa uxaVarI2 = i2(uxaVar, uzaVar, g2(vjeVar, uzaVar, f2(uxaVar), d2(uxaVar)));
        this.A0.w0.b(new r45(arrayListZ1, this.a1, -1, -9223372036854775807L), 18, i, 0).b();
        return uxaVarI2;
    }

    @Override // defpackage.kya
    public final boolean b() {
        w2();
        return this.v1.g;
    }

    @Override // defpackage.u2, defpackage.kya
    public final long b0() {
        w2();
        return d2(this.v1);
    }

    public final z78 b2() {
        vje vjeVarX0 = x0();
        if (vjeVarX0.q()) {
            return this.u1;
        }
        l68 l68Var = vjeVarX0.n(p0(), (tje) this.b, 0L).c;
        x78 x78VarA = this.u1.a();
        z78 z78Var = l68Var.d;
        if (z78Var != null) {
            CharSequence charSequence = z78Var.a;
            if (charSequence != null) {
                x78VarA.a = charSequence;
            }
            CharSequence charSequence2 = z78Var.b;
            if (charSequence2 != null) {
                x78VarA.b = charSequence2;
            }
            CharSequence charSequence3 = z78Var.c;
            if (charSequence3 != null) {
                x78VarA.c = charSequence3;
            }
            CharSequence charSequence4 = z78Var.d;
            if (charSequence4 != null) {
                x78VarA.d = charSequence4;
            }
            CharSequence charSequence5 = z78Var.e;
            if (charSequence5 != null) {
                x78VarA.e = charSequence5;
            }
            CharSequence charSequence6 = z78Var.f;
            if (charSequence6 != null) {
                x78VarA.f = charSequence6;
            }
            CharSequence charSequence7 = z78Var.g;
            if (charSequence7 != null) {
                x78VarA.g = charSequence7;
            }
            Long l = z78Var.h;
            if (l != null) {
                x78VarA.i(l);
            }
            ayb aybVar = z78Var.i;
            if (aybVar != null) {
                x78VarA.i = aybVar;
            }
            ayb aybVar2 = z78Var.j;
            if (aybVar2 != null) {
                x78VarA.j = aybVar2;
            }
            byte[] bArr = z78Var.k;
            Uri uri = z78Var.m;
            if (uri != null || bArr != null) {
                x78VarA.m = uri;
                x78VarA.f(bArr, z78Var.l);
            }
            Integer num = z78Var.n;
            if (num != null) {
                x78VarA.n = num;
            }
            Integer num2 = z78Var.o;
            if (num2 != null) {
                x78VarA.o = num2;
            }
            Integer num3 = z78Var.p;
            if (num3 != null) {
                x78VarA.p = num3;
            }
            Boolean bool = z78Var.q;
            if (bool != null) {
                x78VarA.q = bool;
            }
            Boolean bool2 = z78Var.r;
            if (bool2 != null) {
                x78VarA.r = bool2;
            }
            Integer num4 = z78Var.s;
            if (num4 != null) {
                x78VarA.s = num4;
            }
            Integer num5 = z78Var.t;
            if (num5 != null) {
                x78VarA.s = num5;
            }
            Integer num6 = z78Var.u;
            if (num6 != null) {
                x78VarA.t = num6;
            }
            Integer num7 = z78Var.v;
            if (num7 != null) {
                x78VarA.u = num7;
            }
            Integer num8 = z78Var.w;
            if (num8 != null) {
                x78VarA.v = num8;
            }
            Integer num9 = z78Var.x;
            if (num9 != null) {
                x78VarA.w = num9;
            }
            Integer num10 = z78Var.y;
            if (num10 != null) {
                x78VarA.x = num10;
            }
            CharSequence charSequence8 = z78Var.z;
            if (charSequence8 != null) {
                x78VarA.y = charSequence8;
            }
            CharSequence charSequence9 = z78Var.A;
            if (charSequence9 != null) {
                x78VarA.z = charSequence9;
            }
            CharSequence charSequence10 = z78Var.B;
            if (charSequence10 != null) {
                x78VarA.A = charSequence10;
            }
            Integer num11 = z78Var.C;
            if (num11 != null) {
                x78VarA.B = num11;
            }
            Integer num12 = z78Var.D;
            if (num12 != null) {
                x78VarA.C = num12;
            }
            CharSequence charSequence11 = z78Var.E;
            if (charSequence11 != null) {
                x78VarA.D = charSequence11;
            }
            CharSequence charSequence12 = z78Var.F;
            if (charSequence12 != null) {
                x78VarA.E = charSequence12;
            }
            CharSequence charSequence13 = z78Var.G;
            if (charSequence13 != null) {
                x78VarA.F = charSequence13;
            }
            Integer num13 = z78Var.H;
            if (num13 != null) {
                x78VarA.G = num13;
            }
            Bundle bundle = z78Var.I;
            if (bundle != null) {
                x78VarA.H = bundle;
            }
        }
        return new z78(x78VarA);
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        w2();
        if (!n()) {
            return A();
        }
        uxa uxaVar = this.v1;
        se8 se8Var = uxaVar.b;
        vje vjeVar = uxaVar.a;
        Object obj = se8Var.a;
        qje qjeVar = this.D0;
        vjeVar.h(obj, qjeVar);
        return oze.h0(qjeVar.a(se8Var.b, se8Var.c));
    }

    public final ArrayList c2(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.G0.e((l68) list.get(i)));
        }
        return arrayList;
    }

    @Override // defpackage.kya
    public final wxa d() {
        w2();
        return this.v1.o;
    }

    @Override // defpackage.kya
    public final void d0(int i, List list) {
        w2();
        ArrayList arrayListC2 = c2(list);
        w2();
        oyb.d(i >= 0);
        ArrayList arrayList = this.E0;
        int iMin = Math.min(i, arrayList.size());
        if (!arrayList.isEmpty()) {
            t2(a2(this.v1, iMin, arrayListC2), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.w1 == -1;
        w2();
        o2(arrayListC2, -1, -9223372036854775807L, z);
    }

    public final long d2(uxa uxaVar) {
        if (!uxaVar.b.b()) {
            return oze.h0(e2(uxaVar));
        }
        Object obj = uxaVar.b.a;
        vje vjeVar = uxaVar.a;
        qje qjeVar = this.D0;
        vjeVar.h(obj, qjeVar);
        long j = uxaVar.c;
        return j == -9223372036854775807L ? oze.h0(vjeVar.n(f2(uxaVar), (tje) this.b, 0L).l) : oze.h0(qjeVar.e) + oze.h0(j);
    }

    @Override // defpackage.kya
    public final float e() {
        w2();
        return this.l1;
    }

    @Override // defpackage.kya
    public final long e0() {
        w2();
        if (!n()) {
            return G0();
        }
        uxa uxaVar = this.v1;
        return uxaVar.k.equals(uxaVar.b) ? oze.h0(this.v1.q) : c();
    }

    public final long e2(uxa uxaVar) {
        if (uxaVar.a.q()) {
            return oze.S(this.x1);
        }
        long j = uxaVar.p ? uxaVar.j() : uxaVar.s;
        if (uxaVar.b.b()) {
            return j;
        }
        vje vjeVar = uxaVar.a;
        Object obj = uxaVar.b.a;
        qje qjeVar = this.D0;
        vjeVar.h(obj, qjeVar);
        return j + qjeVar.e;
    }

    @Override // defpackage.kya
    public final void f(wxa wxaVar) {
        w2();
        if (this.v1.o.equals(wxaVar)) {
            return;
        }
        uxa uxaVarF = this.v1.f(wxaVar);
        this.X0++;
        this.A0.w0.a(4, wxaVar).b();
        t2(uxaVarF, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final int f2(uxa uxaVar) {
        if (uxaVar.a.q()) {
            return this.w1;
        }
        return uxaVar.a.h(uxaVar.b.a, this.D0).c;
    }

    @Override // defpackage.kya
    public final void g(float f) {
        w2();
        float fI = oze.i(f, 0.0f, 1.0f);
        if (this.l1 == fI) {
            return;
        }
        this.l1 = fI;
        n2(1, 2, Float.valueOf(this.R0.e * fI));
        this.B0.f(22, new u35(1, fI));
    }

    @Override // defpackage.kya
    public final void g0(int i) {
        w2();
    }

    public final Pair g2(vje vjeVar, uza uzaVar, int i, long j) {
        if (vjeVar.q() || uzaVar.q()) {
            boolean z = !vjeVar.q() && uzaVar.q();
            return j2(uzaVar, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair pairJ = vjeVar.j((tje) this.b, this.D0, i, oze.S(j));
        Object obj = pairJ.first;
        if (uzaVar.b(obj) != -1) {
            return pairJ;
        }
        int iG = z45.G((tje) this.b, this.D0, this.V0, this.W0, obj, vjeVar, uzaVar);
        if (iG == -1) {
            return j2(uzaVar, -1, -9223372036854775807L);
        }
        tje tjeVar = (tje) this.b;
        uzaVar.n(iG, tjeVar, 0L);
        return j2(uzaVar, iG, oze.h0(tjeVar.l));
    }

    @Override // defpackage.kya
    public final int getPlaybackState() {
        w2();
        return this.v1.e;
    }

    @Override // defpackage.u2, defpackage.kya
    public final int getRepeatMode() {
        w2();
        return this.V0;
    }

    @Override // defpackage.kya
    public final spe h0() {
        w2();
        return (spe) this.v1.i.Y;
    }

    public final uxa i2(uxa uxaVar, vje vjeVar, Pair pair) {
        List list;
        oyb.d(vjeVar.q() || pair != null);
        vje vjeVar2 = uxaVar.a;
        long jD2 = d2(uxaVar);
        uxa uxaVarH = uxaVar.h(vjeVar);
        if (vjeVar.q()) {
            se8 se8Var = uxa.u;
            long jS = oze.S(this.x1);
            uxa uxaVarB = uxaVarH.c(se8Var, jS, jS, jS, 0L, woe.d, this.c, e8c.X).b(se8Var);
            uxaVarB.q = uxaVarB.s;
            return uxaVarB;
        }
        Object obj = uxaVarH.b.a;
        int i = oze.a;
        boolean z = !obj.equals(pair.first);
        se8 se8Var2 = z ? new se8(pair.first) : uxaVarH.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jS2 = oze.S(jD2);
        if (!vjeVar2.q()) {
            jS2 -= vjeVar2.h(obj, this.D0).e;
        }
        if (z || jLongValue < jS2) {
            oyb.k(!se8Var2.b());
            woe woeVar = z ? woe.d : uxaVarH.h;
            ope opeVar = z ? this.c : uxaVarH.i;
            if (z) {
                po5 po5Var = ws6.b;
                list = e8c.X;
            } else {
                list = uxaVarH.j;
            }
            uxa uxaVarB2 = uxaVarH.c(se8Var2, jLongValue, jLongValue, jLongValue, 0L, woeVar, opeVar, list).b(se8Var2);
            uxaVarB2.q = jLongValue;
            return uxaVarB2;
        }
        if (jLongValue != jS2) {
            oyb.k(!se8Var2.b());
            long jMax = Math.max(0L, uxaVarH.r - (jLongValue - jS2));
            long j = uxaVarH.q;
            if (uxaVarH.k.equals(uxaVarH.b)) {
                j = jLongValue + jMax;
            }
            uxa uxaVarC = uxaVarH.c(se8Var2, jLongValue, jLongValue, jLongValue, jMax, uxaVarH.h, uxaVarH.i, uxaVarH.j);
            uxaVarC.q = j;
            return uxaVarC;
        }
        int iB = vjeVar.b(uxaVarH.k.a);
        if (iB != -1 && vjeVar.g(iB, this.D0, false).c == vjeVar.h(se8Var2.a, this.D0).c) {
            return uxaVarH;
        }
        vjeVar.h(se8Var2.a, this.D0);
        long jA = se8Var2.b() ? this.D0.a(se8Var2.b, se8Var2.c) : this.D0.d;
        uxa uxaVarB3 = uxaVarH.c(se8Var2, uxaVarH.s, uxaVarH.s, uxaVarH.d, jA - uxaVarH.s, uxaVarH.h, uxaVarH.i, uxaVarH.j).b(se8Var2);
        uxaVarB3.q = jA;
        return uxaVarB3;
    }

    public final Pair j2(vje vjeVar, int i, long j) {
        if (vjeVar.q()) {
            this.w1 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.x1 = j;
            return null;
        }
        if (i == -1 || i >= vjeVar.p()) {
            i = vjeVar.a(this.W0);
            j = oze.h0(vjeVar.n(i, (tje) this.b, 0L).l);
        }
        return vjeVar.j((tje) this.b, this.D0, i, oze.S(j));
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final long k() {
        w2();
        return oze.h0(e2(this.v1));
    }

    @Override // defpackage.kya
    public final z78 k0() {
        w2();
        return this.d1;
    }

    public final void k2(int i, int i2) {
        gjd gjdVar = this.i1;
        if (i == gjdVar.a && i2 == gjdVar.b) {
            return;
        }
        this.i1 = new gjd(i, i2);
        this.B0.f(24, new a45(i, i2, 0));
        n2(2, 14, new gjd(i, i2));
    }

    @Override // defpackage.kya
    public final int l() {
        w2();
        return 0;
    }

    @Override // defpackage.kya
    public final vw3 l0() {
        w2();
        return this.n1;
    }

    public final uxa l2(uxa uxaVar, int i, int i2) {
        int iF2 = f2(uxaVar);
        long jD2 = d2(uxaVar);
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        this.X0++;
        m2(i, i2);
        uza uzaVar = new uza(arrayList, this.a1);
        uxa uxaVarI2 = i2(uxaVar, uzaVar, g2(uxaVar.a, uzaVar, iF2, jD2));
        int i3 = uxaVarI2.e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && iF2 >= uxaVarI2.a.p()) {
            uxaVarI2 = uxaVarI2.g(4);
        }
        this.A0.w0.b(this.a1, 20, i, i2).b();
        return uxaVarI2;
    }

    @Override // defpackage.kya
    public final void m(Surface surface) {
        w2();
        p2(surface);
        int i = surface == null ? 0 : -1;
        k2(i, i);
    }

    @Override // defpackage.kya
    public final void m0(k20 k20Var, boolean z) {
        w2();
        if (this.r1) {
            return;
        }
        boolean zA = oze.a(this.k1, k20Var);
        qh7 qh7Var = this.B0;
        if (!zA) {
            this.k1 = k20Var;
            n2(1, 3, k20Var);
            qh7Var.c(20, new c45(k20Var, 0));
        }
        k20 k20Var2 = z ? k20Var : null;
        p30 p30Var = this.R0;
        p30Var.b(k20Var2);
        this.x0.a(k20Var);
        boolean zU = u();
        int iD = p30Var.d(getPlaybackState(), zU);
        s2(iD, iD == -1 ? 2 : 1, zU);
        qh7Var.b();
    }

    public final void m2(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.E0.remove(i3);
        }
        yed yedVar = this.a1;
        int i4 = i2 - i;
        int[] iArr = yedVar.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i || i7 >= i2) {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        this.a1 = new yed(iArr2, new Random(yedVar.a.nextLong()));
    }

    @Override // defpackage.u2, defpackage.kya
    public final boolean n() {
        w2();
        return this.v1.b.b();
    }

    @Override // defpackage.kya
    public final void n0(z78 z78Var) {
        w2();
        if (z78Var.equals(this.d1)) {
            return;
        }
        this.d1 = z78Var;
        this.B0.f(15, new b45(this, 1));
    }

    public final void n2(int i, int i2, Object obj) {
        for (qi0 qi0Var : this.w0) {
            if (i == -1 || qi0Var.b == i) {
                int iF2 = f2(this.v1);
                vje vjeVar = this.v1.a;
                int i3 = iF2 == -1 ? 0 : iF2;
                z45 z45Var = this.A0;
                lza lzaVar = new lza(z45Var, qi0Var, vjeVar, i3, this.N0, z45Var.y0);
                oyb.k(!lzaVar.g);
                lzaVar.d = i2;
                oyb.k(!lzaVar.g);
                lzaVar.e = obj;
                lzaVar.c();
            }
        }
    }

    @Override // defpackage.u2, defpackage.kya
    public final int o0() {
        w2();
        if (n()) {
            return this.v1.b.b;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o2(java.util.List r16, int r17, long r18, boolean r20) {
        /*
            r15 = this;
            r0 = r15
            r1 = r17
            uxa r2 = r0.v1
            int r2 = r15.f2(r2)
            long r3 = r15.k()
            int r5 = r0.X0
            r6 = 1
            int r5 = r5 + r6
            r0.X0 = r5
            java.util.ArrayList r5 = r0.E0
            boolean r7 = r5.isEmpty()
            r8 = 0
            if (r7 != 0) goto L23
            int r7 = r5.size()
            r15.m2(r8, r7)
        L23:
            r7 = r16
            java.util.ArrayList r10 = r15.Z1(r8, r7)
            uza r7 = new uza
            yed r9 = r0.a1
            r7.<init>(r5, r9)
            boolean r5 = r7.q()
            int r9 = r7.g
            if (r5 != 0) goto L41
            if (r1 >= r9) goto L3b
            goto L41
        L3b:
            androidx.media3.common.IllegalSeekPositionException r0 = new androidx.media3.common.IllegalSeekPositionException
            r0.<init>()
            throw r0
        L41:
            r5 = -1
            if (r20 == 0) goto L51
            boolean r1 = r0.W0
            int r1 = r7.a(r1)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4f:
            r12 = r1
            goto L59
        L51:
            if (r1 != r5) goto L56
            r12 = r2
            r2 = r3
            goto L59
        L56:
            r2 = r18
            goto L4f
        L59:
            uxa r1 = r0.v1
            android.util.Pair r4 = r15.j2(r7, r12, r2)
            uxa r1 = r15.i2(r1, r7, r4)
            int r4 = r1.e
            if (r12 == r5) goto L75
            if (r4 == r6) goto L75
            boolean r4 = r7.q()
            if (r4 != 0) goto L74
            if (r12 < r9) goto L72
            goto L74
        L72:
            r4 = 2
            goto L75
        L74:
            r4 = 4
        L75:
            uxa r1 = r1.g(r4)
            long r13 = defpackage.oze.S(r2)
            yed r11 = r0.a1
            z45 r2 = r0.A0
            h8e r2 = r2.w0
            r45 r3 = new r45
            r9 = r3
            r9.<init>(r10, r11, r12, r13)
            r4 = 17
            f8e r2 = r2.a(r4, r3)
            r2.b()
            uxa r2 = r0.v1
            se8 r2 = r2.b
            java.lang.Object r2 = r2.a
            se8 r3 = r1.b
            java.lang.Object r3 = r3.a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Lae
            uxa r2 = r0.v1
            vje r2 = r2.a
            boolean r2 = r2.q()
            if (r2 != 0) goto Lae
            r3 = r6
            goto Laf
        Lae:
            r3 = r8
        Laf:
            long r5 = r15.e2(r1)
            r2 = 0
            r4 = 4
            r7 = -1
            r8 = 0
            r0 = r15
            r0.t2(r1, r2, r3, r4, r5, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n45.o2(java.util.List, int, long, boolean):void");
    }

    @Override // defpackage.u2, defpackage.kya
    public final int p0() {
        w2();
        int iF2 = f2(this.v1);
        if (iF2 == -1) {
            return 0;
        }
        return iF2;
    }

    public final void p2(Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (qi0 qi0Var : this.w0) {
            if (qi0Var.b == 2) {
                int iF2 = f2(this.v1);
                vje vjeVar = this.v1.a;
                int i = iF2 == -1 ? 0 : iF2;
                z45 z45Var = this.A0;
                lza lzaVar = new lza(z45Var, qi0Var, vjeVar, i, this.N0, z45Var.y0);
                oyb.k(!lzaVar.g);
                lzaVar.d = 1;
                oyb.k(!lzaVar.g);
                lzaVar.e = obj;
                lzaVar.c();
                arrayList.add(lzaVar);
            }
        }
        Object obj2 = this.f1;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((lza) it.next()).a(this.U0);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            z = false;
            Object obj3 = this.f1;
            Surface surface = this.g1;
            if (obj3 == surface) {
                surface.release();
                this.g1 = null;
            }
        }
        this.f1 = obj;
        if (z) {
            q2(new ExoPlaybackException(2, new ExoTimeoutException("Detaching surface timed out."), 1003));
        }
    }

    @Override // defpackage.kya
    public final void prepare() {
        w2();
        boolean zU = u();
        int iD = this.R0.d(2, zU);
        s2(iD, iD == -1 ? 2 : 1, zU);
        uxa uxaVar = this.v1;
        if (uxaVar.e != 1) {
            return;
        }
        uxa uxaVarE = uxaVar.e(null);
        uxa uxaVarG = uxaVarE.g(uxaVarE.a.q() ? 4 : 2);
        this.X0++;
        h8e h8eVar = this.A0.w0;
        h8eVar.getClass();
        f8e f8eVarC = h8e.c();
        f8eVarC.a = h8eVar.a.obtainMessage(29);
        f8eVarC.b();
        t2(uxaVarG, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.u2, defpackage.kya
    public final long q() {
        w2();
        return oze.h0(this.v1.r);
    }

    @Override // defpackage.kya
    public final void q0(boolean z) {
        w2();
    }

    public final void q2(ExoPlaybackException exoPlaybackException) {
        uxa uxaVar = this.v1;
        uxa uxaVarB = uxaVar.b(uxaVar.b);
        uxaVarB.q = uxaVarB.s;
        uxaVarB.r = 0L;
        uxa uxaVarG = uxaVarB.g(1);
        if (exoPlaybackException != null) {
            uxaVarG = uxaVarG.e(exoPlaybackException);
        }
        uxa uxaVar2 = uxaVarG;
        this.X0++;
        h8e h8eVar = this.A0.w0;
        h8eVar.getClass();
        f8e f8eVarC = h8e.c();
        f8eVarC.a = h8eVar.a.obtainMessage(6);
        f8eVarC.b();
        t2(uxaVar2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.kya
    public final void r0(hya hyaVar) {
        w2();
        hyaVar.getClass();
        this.B0.e(hyaVar);
    }

    public final void r2() {
        eya eyaVar = this.b1;
        int i = oze.a;
        kya kyaVar = this.Z;
        boolean zN = kyaVar.n();
        boolean zN1 = kyaVar.n1();
        boolean zM = kyaVar.M();
        boolean zJ0 = kyaVar.j0();
        boolean zK1 = kyaVar.K1();
        boolean zY1 = kyaVar.y1();
        boolean zQ = kyaVar.x0().q();
        ea6 ea6Var = new ea6(1);
        wi5 wi5Var = this.o.a;
        ui5 ui5Var = (ui5) ea6Var.b;
        ui5Var.b(wi5Var);
        boolean z = !zN;
        ea6Var.z(4, z);
        ea6Var.z(5, zN1 && !zN);
        ea6Var.z(6, zM && !zN);
        ea6Var.z(7, !zQ && (zM || !zK1 || zN1) && !zN);
        ea6Var.z(8, zJ0 && !zN);
        ea6Var.z(9, !zQ && (zJ0 || (zK1 && zY1)) && !zN);
        ea6Var.z(10, z);
        ea6Var.z(11, zN1 && !zN);
        ea6Var.z(12, zN1 && !zN);
        eya eyaVar2 = new eya(ui5Var.e());
        this.b1 = eyaVar2;
        if (eyaVar2.equals(eyaVar)) {
            return;
        }
        this.B0.c(13, new b45(this, 2));
    }

    @Override // defpackage.kya
    public final void release() {
        boolean z;
        qb4 qb4Var;
        AudioTrack audioTrack;
        ez3.M("Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + oze.e + "] [" + g78.b() + "]");
        w2();
        int i = oze.a;
        if (i < 21 && (audioTrack = this.e1) != null) {
            audioTrack.release();
            this.e1 = null;
        }
        this.Q0.v();
        this.S0.getClass();
        ga3 ga3Var = this.T0;
        ga3Var.getClass();
        ga3Var.getClass();
        p30 p30Var = this.R0;
        p30Var.h = null;
        p30Var.a();
        p30Var.c(0);
        z45 z45Var = this.A0;
        synchronized (z45Var) {
            if (z45Var.P0 || !z45Var.y0.getThread().isAlive()) {
                z = true;
            } else {
                z45Var.w0.f(7);
                z45Var.h0(new k94(8, z45Var), z45Var.K0);
                z = z45Var.P0;
            }
        }
        if (!z) {
            this.B0.f(10, new i74(18));
        }
        this.B0.d();
        this.y0.a.removeCallbacksAndMessages(null);
        cf0 cf0Var = this.J0;
        g44 g44Var = this.H0;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((g54) cf0Var).b.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            af0 af0Var = (af0) it.next();
            if (af0Var.b == g44Var) {
                af0Var.c = true;
                copyOnWriteArrayList.remove(af0Var);
            }
        }
        uxa uxaVar = this.v1;
        if (uxaVar.p) {
            this.v1 = uxaVar.a();
        }
        uxa uxaVarG = this.v1.g(1);
        this.v1 = uxaVarG;
        uxa uxaVarB = uxaVarG.b(uxaVarG.b);
        this.v1 = uxaVarB;
        uxaVarB.q = uxaVarB.s;
        this.v1.r = 0L;
        g44 g44Var2 = this.H0;
        h8e h8eVar = g44Var2.w0;
        oyb.l(h8eVar);
        h8eVar.d(new ds1(21, g44Var2));
        bc4 bc4Var = (bc4) this.x0;
        synchronized (bc4Var.c) {
            if (i >= 32) {
                try {
                    e06 e06Var = bc4Var.h;
                    if (e06Var != null && (qb4Var = (qb4) e06Var.o) != null && ((Handler) e06Var.c) != null) {
                        ((Spatializer) e06Var.b).removeOnSpatializerStateChangedListener(qb4Var);
                        ((Handler) e06Var.c).removeCallbacksAndMessages(null);
                        e06Var.c = null;
                        e06Var.o = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bc4Var.a = null;
        bc4Var.b = null;
        Surface surface = this.g1;
        if (surface != null) {
            surface.release();
            this.g1 = null;
        }
        this.n1 = vw3.c;
        this.r1 = true;
    }

    @Override // defpackage.kya
    public final eya s() {
        w2();
        return this.b1;
    }

    @Override // defpackage.kya
    public final void s0(List list, int i, int i2) {
        w2();
        oyb.d(i >= 0 && i2 >= i);
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int iMin = Math.min(i2, size);
        if (iMin - i == list.size()) {
            for (int i3 = i; i3 < iMin; i3++) {
                if (((l45) arrayList.get(i3)).b.k.a((l68) list.get(i3 - i))) {
                }
            }
            this.X0++;
            this.A0.w0.b(list, 27, i, iMin).b();
            for (int i4 = i; i4 < iMin; i4++) {
                l45 l45Var = (l45) arrayList.get(i4);
                l45Var.c = new sza(l45Var.c, (l68) list.get(i4 - i));
            }
            t2(this.v1.h(new uza(arrayList, this.a1)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList arrayListC2 = c2(list);
        if (!arrayList.isEmpty()) {
            uxa uxaVarL2 = l2(a2(this.v1, iMin, arrayListC2), i, iMin);
            t2(uxaVarL2, 0, !uxaVarL2.b.a.equals(this.v1.b.a), 4, e2(uxaVarL2), -1, false);
        } else {
            boolean z = this.w1 == -1;
            w2();
            o2(arrayListC2, -1, -9223372036854775807L, z);
        }
    }

    public final void s2(int i, int i2, boolean z) {
        boolean z2 = z && i != -1;
        int i3 = i == 0 ? 1 : 0;
        uxa uxaVar = this.v1;
        if (uxaVar.l == z2 && uxaVar.n == i3 && uxaVar.m == i2) {
            return;
        }
        u2(i2, i3, z2);
    }

    @Override // defpackage.kya
    public final void setRepeatMode(int i) {
        w2();
        if (this.V0 != i) {
            this.V0 = i;
            h8e h8eVar = this.A0.w0;
            h8eVar.getClass();
            f8e f8eVarC = h8e.c();
            f8eVarC.a = h8eVar.a.obtainMessage(11, i, 0);
            f8eVarC.b();
            x34 x34Var = new x34(i, 2);
            qh7 qh7Var = this.B0;
            qh7Var.c(8, x34Var);
            r2();
            qh7Var.b();
        }
    }

    @Override // defpackage.kya
    public final void stop() {
        w2();
        this.R0.d(1, u());
        q2(null);
        this.n1 = new vw3(this.v1.s, e8c.X);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t2(final defpackage.uxa r41, int r42, boolean r43, int r44, long r45, int r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 965
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n45.t2(uxa, int, boolean, int, long, int, boolean):void");
    }

    @Override // defpackage.kya
    public final boolean u() {
        w2();
        return this.v1.l;
    }

    @Override // defpackage.kya
    public final void u0(int i, int i2, int i3) {
        w2();
        oyb.d(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        int iMin = Math.min(i2, size);
        int iMin2 = Math.min(i3, size - (iMin - i));
        if (i >= size || i == iMin || i == iMin2) {
            return;
        }
        vje vjeVarX0 = x0();
        this.X0++;
        oze.R(arrayList, i, iMin, iMin2);
        uza uzaVar = new uza(arrayList, this.a1);
        uxa uxaVar = this.v1;
        uxa uxaVarI2 = i2(uxaVar, uzaVar, g2(vjeVarX0, uzaVar, f2(uxaVar), d2(this.v1)));
        yed yedVar = this.a1;
        z45 z45Var = this.A0;
        z45Var.getClass();
        z45Var.w0.a(19, new s45(i, iMin, iMin2, yedVar)).b();
        t2(uxaVarI2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void u2(int i, int i2, boolean z) {
        this.X0++;
        uxa uxaVarA = this.v1;
        if (uxaVarA.p) {
            uxaVarA = uxaVarA.a();
        }
        uxa uxaVarD = uxaVarA.d(i, i2, z);
        int i3 = i | (i2 << 4);
        h8e h8eVar = this.A0.w0;
        h8eVar.getClass();
        f8e f8eVarC = h8e.c();
        f8eVarC.a = h8eVar.a.obtainMessage(1, z ? 1 : 0, i3);
        f8eVarC.b();
        t2(uxaVarD, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.kya
    public final int v0() {
        w2();
        return this.v1.n;
    }

    public final void v2() {
        int playbackState = getPlaybackState();
        ga3 ga3Var = this.T0;
        m54 m54Var = this.S0;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                w2();
                boolean z = this.v1.p;
                u();
                m54Var.getClass();
                u();
                ga3Var.getClass();
                ga3Var.getClass();
                return;
            }
            if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        m54Var.getClass();
        ga3Var.getClass();
        ga3Var.getClass();
    }

    @Override // defpackage.kya
    public final void w(boolean z) {
        w2();
        if (this.W0 != z) {
            this.W0 = z;
            h8e h8eVar = this.A0.w0;
            h8eVar.getClass();
            f8e f8eVarC = h8e.c();
            f8eVarC.a = h8eVar.a.obtainMessage(12, z ? 1 : 0, 0);
            f8eVarC.b();
            cz0 cz0Var = new cz0(z, 2);
            qh7 qh7Var = this.B0;
            qh7Var.c(9, cz0Var);
            r2();
            qh7Var.b();
        }
    }

    public final void w2() {
        this.X.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.I0;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i = oze.a;
            Locale locale = Locale.US;
            String strI = c3d.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.o1) {
                throw new IllegalStateException(strI);
            }
            ez3.k0(strI, this.p1 ? null : new IllegalStateException());
            this.p1 = true;
        }
    }

    @Override // defpackage.kya
    public final vje x0() {
        w2();
        return this.v1.a;
    }

    @Override // defpackage.kya
    public final long y() {
        w2();
        return this.M0;
    }

    @Override // defpackage.kya
    public final void z(hya hyaVar) {
        hyaVar.getClass();
        this.B0.a(hyaVar);
    }

    @Override // defpackage.kya
    public final boolean z0() {
        w2();
        return false;
    }

    @Override // defpackage.kya
    public final Looper z1() {
        return this.I0;
    }
}
