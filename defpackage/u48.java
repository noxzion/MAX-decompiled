package defpackage;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class u48 implements q38 {
    public final Context a;
    public final r38 b;
    public final m3d c;
    public final qh7 d;
    public final s48 e;
    public final wm0 f;
    public mn g;
    public j18 h;
    public boolean i;
    public boolean j;
    public t48 k = new t48();
    public t48 l = new t48();
    public yd3 m;
    public long n;
    public long o;

    public u48(Context context, r38 r38Var, m3d m3dVar, Looper looper, mn mnVar) {
        yd3 yd3Var = new yd3();
        yd3Var.a = fza.F.l(bkb.g);
        yd3Var.b = w1d.b;
        yd3Var.c = eya.b;
        yd3Var.d = e8c.X;
        yd3Var.e = Bundle.EMPTY;
        yd3Var.f = null;
        this.m = yd3Var;
        this.d = new qh7(looper, z7e.a, new q48(this));
        this.a = context;
        this.b = r38Var;
        this.e = new s48(this, looper);
        this.c = m3dVar;
        this.f = mnVar;
        this.n = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    public static List i(List list) {
        if (list == null) {
            return Collections.emptyList();
        }
        nu7 nu7Var = am7.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static cya j(cya cyaVar) {
        if (cyaVar == null) {
            return null;
        }
        if (cyaVar.o > 0.0f) {
            return cyaVar;
        }
        ez3.j0("Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = cyaVar.x0;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new cya(cyaVar.a, cyaVar.b, cyaVar.c, 1.0f, cyaVar.X, cyaVar.Y, cyaVar.Z, cyaVar.w0, arrayList, cyaVar.y0, cyaVar.z0);
    }

    public static jya o(int i, l68 l68Var, long j, boolean z) {
        return new jya(null, i, l68Var, null, i, j, j, z ? 0 : -1, z ? 0 : -1);
    }

    @Override // defpackage.q38
    public final long A() {
        return c();
    }

    @Override // defpackage.q38
    public final void A0(int i, l68 l68Var) {
        s0(ws6.n(l68Var), i, i + 1);
    }

    @Override // defpackage.q38
    public final int B() {
        return p0();
    }

    @Override // defpackage.q38
    public final r8f C() {
        ez3.j0("Session doesn't support getting VideoSize");
        return r8f.e;
    }

    @Override // defpackage.q38
    public final void C0(l68 l68Var) {
        U0(l68Var);
    }

    @Override // defpackage.q38
    public final void D() {
        this.g.P().E.skipToPrevious();
    }

    @Override // defpackage.q38
    public final void D0() {
        N(1);
    }

    @Override // defpackage.q38
    public final void E() {
        T(p0(), 0L);
    }

    @Override // defpackage.q38
    public final boolean E0() {
        return ((fza) this.m.a).i;
    }

    @Override // defpackage.q38
    public final k20 F() {
        return ((fza) this.m.a).o;
    }

    @Override // defpackage.q38
    public final mpe F0() {
        return mpe.C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05df  */
    /* JADX WARN: Type inference failed for: r3v54, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v43, types: [java.util.AbstractCollection, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(boolean r86, defpackage.t48 r87) {
        /*
            Method dump skipped, instructions count: 2070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u48.G(boolean, t48):void");
    }

    @Override // defpackage.q38
    public final long G0() {
        return e0();
    }

    @Override // defpackage.q38
    public final void H(int i, boolean z) {
        if (oze.a < 23) {
            ez3.j0("Session doesn't support setting mute state at API level less than 23");
            return;
        }
        if (z != z0()) {
            fza fzaVarC = ((fza) this.m.a).c(l(), z);
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarC, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        ((v38) this.g.b).a.adjustVolume(z ? -100 : 100, i);
    }

    @Override // defpackage.q38
    public final void H0(int i, long j, List list) {
        if (list.isEmpty()) {
            v();
            return;
        }
        fza fzaVarN = ((fza) this.m.a).n(bkb.g.t(0, list), new n2d(o(i, (l68) list.get(i), j == -9223372036854775807L ? 0L : j, false), false, SystemClock.elapsedRealtime(), -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L), 0);
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarN, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        if (P()) {
            K();
        }
    }

    @Override // defpackage.q38
    public final uf4 I() {
        return ((fza) this.m.a).q;
    }

    @Override // defpackage.q38
    public final void I0(int i) {
        L(i, 1);
    }

    @Override // defpackage.q38
    public final void J() {
        g0(1);
    }

    @Override // defpackage.q38
    public final void J0() {
        this.g.P().E.skipToNext();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K() {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u48.K():void");
    }

    @Override // defpackage.q38
    public final void K0() {
        this.g.P().E.fastForward();
    }

    @Override // defpackage.q38
    public final void L(int i, int i2) {
        int i3;
        uf4 uf4VarI = I();
        if (uf4VarI.b <= i && ((i3 = uf4VarI.c) == 0 || i <= i3)) {
            fza fzaVarC = ((fza) this.m.a).c(i, z0());
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarC, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        ((v38) this.g.b).a.setVolumeTo(i, i2);
    }

    @Override // defpackage.q38
    public final void L0() {
        this.g.P().E.rewind();
    }

    @Override // defpackage.q38
    public final boolean M() {
        return this.j;
    }

    @Override // defpackage.q38
    public final void N(int i) {
        int iL = l();
        int i2 = I().c;
        if (i2 == 0 || iL + 1 <= i2) {
            fza fzaVarC = ((fza) this.m.a).c(iL + 1, z0());
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarC, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        ((v38) this.g.b).a.adjustVolume(1, i);
    }

    @Override // defpackage.q38
    public final z78 N0() {
        l68 l68VarS = ((fza) this.m.a).s();
        return l68VarS == null ? z78.J : l68VarS.d;
    }

    @Override // defpackage.q38
    public final int O() {
        return -1;
    }

    @Override // defpackage.q38
    public final void O0(List list) {
        W(list);
    }

    public final boolean P() {
        return ((fza) this.m.a).y != 1;
    }

    @Override // defpackage.q38
    public final long P0() {
        return ((fza) this.m.a).A;
    }

    @Override // defpackage.q38
    public final void Q(mpe mpeVar) {
    }

    @Override // defpackage.q38
    public final w1d Q0() {
        return (w1d) this.m.b;
    }

    public final void R() {
        a88 a88VarCreateFromParcel;
        int repeatMode;
        int shuffleMode;
        if (this.i || this.j) {
            return;
        }
        this.j = true;
        w38 w38VarN = this.g.N();
        cya cyaVarJ = j(this.g.O());
        MediaMetadata metadata = ((v38) this.g.b).a.getMetadata();
        if (metadata != null) {
            yr yrVar = a88.c;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            a88VarCreateFromParcel = a88.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            a88VarCreateFromParcel.b = metadata;
        } else {
            a88VarCreateFromParcel = null;
        }
        List<MediaSession.QueueItem> queue = ((v38) this.g.b).a.getQueue();
        List listI = i(queue != null ? sc8.a(queue) : null);
        CharSequence queueTitle = ((v38) this.g.b).a.getQueueTitle();
        mn6 mn6VarA = ((v38) this.g.b).e.a();
        if (mn6VarA != null) {
            try {
                repeatMode = mn6VarA.getRepeatMode();
            } catch (RemoteException unused) {
            }
        } else {
            repeatMode = -1;
        }
        mn6 mn6VarA2 = ((v38) this.g.b).e.a();
        if (mn6VarA2 != null) {
            try {
                shuffleMode = mn6VarA2.getShuffleMode();
            } catch (RemoteException unused2) {
            }
        } else {
            shuffleMode = -1;
        }
        G(true, new t48(w38VarN, cyaVarJ, a88VarCreateFromParcel, listI, queueTitle, repeatMode, shuffleMode, ((v38) this.g.b).a.getExtras()));
    }

    @Override // defpackage.q38
    public final int R0() {
        return -1;
    }

    @Override // defpackage.q38
    public final void S(int i) {
        U(i, i + 1);
    }

    @Override // defpackage.q38
    public final ch7 S0(v1d v1dVar, Bundle bundle) {
        w1d w1dVar = (w1d) this.m.b;
        w1dVar.getClass();
        boolean zContains = w1dVar.a.contains(v1dVar);
        String str = v1dVar.b;
        if (zContains) {
            this.g.P().V(str, bundle);
            return swb.A(new p2d(0));
        }
        a4d a4dVar = new a4d();
        t38 t38Var = new t38(1, this.b.X, a4dVar);
        mn mnVar = this.g;
        mnVar.getClass();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command must neither be null nor empty");
        }
        ((v38) mnVar.b).a.sendCommand(str, bundle, t38Var);
        return a4dVar;
    }

    public final void T(int i, long j) {
        Integer num;
        Integer num2;
        long j2;
        long j3;
        long j4;
        int i2;
        int i3 = i;
        long j5 = j;
        oyb.d(i3 >= 0);
        int iP0 = p0();
        vje vjeVar = ((fza) this.m.a).j;
        if ((vjeVar.q() || i3 < vjeVar.p()) && !n()) {
            if (i3 != iP0) {
                long jU = ((bkb) ((fza) this.m.a).j).u(i3);
                if (jU != -1) {
                    this.g.P().E.skipToQueueItem(jU);
                    num = 2;
                } else {
                    us8.l(i3, "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=");
                    i3 = iP0;
                    num = null;
                }
            } else {
                i3 = iP0;
                num = null;
            }
            long jK = k();
            if (j5 == -9223372036854775807L) {
                j5 = jK;
                num2 = null;
            } else {
                this.g.P().E.seekTo(j5);
                num2 = 1;
            }
            if (num == null) {
                long jE0 = e0();
                long jC = c();
                long jMax = j5 < jK ? j5 : Math.max(j5, jE0);
                j3 = jMax;
                i2 = jC == -9223372036854775807L ? 0 : (int) ((100 * jMax) / jC);
                j2 = jMax - j5;
                j4 = jC;
            } else {
                j2 = 0;
                j3 = 0;
                j4 = -9223372036854775807L;
                i2 = 0;
            }
            fza fzaVarJ = ((fza) this.m.a).j(new n2d(o(i3, !vjeVar.q() ? vjeVar.n(i3, new tje(), 0L).c : null, j5, false), false, SystemClock.elapsedRealtime(), j4, j3, i2, j2, -9223372036854775807L, j4, j3));
            if (fzaVarJ.y != 1) {
                fzaVarJ = fzaVarJ.f(2, null);
            }
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarJ, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), num2, num);
        }
    }

    @Override // defpackage.q38
    public final int T0() {
        return -1;
    }

    @Override // defpackage.q38
    public final void U(int i, int i2) {
        oyb.d(i >= 0 && i2 >= i);
        int iP = x0().p();
        int iMin = Math.min(i2, iP);
        if (i >= iP || i == iMin) {
            return;
        }
        bkb bkbVar = (bkb) ((fza) this.m.a).j;
        bkbVar.getClass();
        ts6 ts6Var = new ts6(4);
        ws6 ws6Var = bkbVar.e;
        ts6Var.e(ws6Var.subList(0, i));
        ts6Var.e(ws6Var.subList(iMin, ws6Var.size()));
        bkb bkbVar2 = new bkb(ts6Var.j(), bkbVar.f);
        int iP0 = p0();
        int i3 = iMin - i;
        if (iP0 >= i) {
            iP0 = iP0 < iMin ? -1 : iP0 - i3;
        }
        if (iP0 == -1) {
            iP0 = oze.j(i, 0, bkbVar2.p() - 1);
            ez3.j0("Currently playing item is removed. Assumes item at " + iP0 + " is the new current item");
        }
        fza fzaVarM = ((fza) this.m.a).m(bkbVar2, iP0);
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarM, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        if (P()) {
            while (i < iMin && i < this.k.d.size()) {
                this.g.U(((sc8) this.k.d.get(i)).a);
                i++;
            }
        }
    }

    @Override // defpackage.q38
    public final void U0(l68 l68Var) {
        t(l68Var, -9223372036854775807L);
    }

    @Override // defpackage.q38
    public final void V() {
        this.g.P().E.skipToPrevious();
    }

    @Override // defpackage.q38
    public final ws6 V0() {
        return (ws6) this.m.d;
    }

    public final void W(List list) {
        H0(0, -9223372036854775807L, list);
    }

    @Override // defpackage.q38
    public final PlaybackException X() {
        return ((fza) this.m.a).a;
    }

    @Override // defpackage.q38
    public final void Y(boolean z) {
        fza fzaVar = (fza) this.m.a;
        if (fzaVar.t == z) {
            return;
        }
        this.n = am7.p(fzaVar, this.n, this.o, this.b.Y);
        this.o = SystemClock.elapsedRealtime();
        fza fzaVarD = ((fza) this.m.a).d(1, 0, z);
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarD, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        if (P() && (!((fza) this.m.a).j.q())) {
            if (z) {
                this.g.P().E.play();
            } else {
                this.g.P().E.pause();
            }
        }
    }

    @Override // defpackage.q38
    public final void Z(int i) {
        T(i, 0L);
    }

    @Override // defpackage.q38
    public final boolean a() {
        return ((fza) this.m.a).v;
    }

    @Override // defpackage.q38
    public final long a0() {
        return ((fza) this.m.a).B;
    }

    @Override // defpackage.q38
    public final boolean b() {
        return false;
    }

    @Override // defpackage.q38
    public final long b0() {
        return k();
    }

    @Override // defpackage.q38
    public final long c() {
        return ((fza) this.m.a).c.d;
    }

    public final void c0(boolean z, t48 t48Var, final yd3 yd3Var, Integer num, Integer num2) {
        t48 t48Var2 = this.k;
        yd3 yd3Var2 = this.m;
        if (t48Var2 != t48Var) {
            this.k = new t48(t48Var);
        }
        this.l = this.k;
        this.m = yd3Var;
        r38 r38Var = this.b;
        ws6 ws6Var = (ws6) yd3Var.d;
        if (z) {
            r38Var.j();
            if (((ws6) yd3Var2.d).equals(ws6Var)) {
                return;
            }
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            p38 p38Var = r38Var.o;
            p38Var.getClass();
            p38.r();
            p38Var.g();
            return;
        }
        vje vjeVar = ((fza) yd3Var2.a).j;
        fza fzaVar = (fza) yd3Var.a;
        boolean zEquals = vjeVar.equals(fzaVar.j);
        qh7 qh7Var = this.d;
        if (!zEquals) {
            final int i = 4;
            qh7Var.c(0, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar2 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar2.r, fzaVar2.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (!oze.a(t48Var2.e, t48Var.e)) {
            final int i2 = 5;
            qh7Var.c(15, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i2) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar2 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar2.r, fzaVar2.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (num != null) {
            qh7Var.c(11, new xz(yd3Var2, yd3Var, num, 16));
        }
        if (num2 != null) {
            qh7Var.c(1, new e44(yd3Var, 28, num2));
        }
        cya cyaVar = t48Var2.b;
        boolean z2 = cyaVar != null && cyaVar.a == 7;
        cya cyaVar2 = t48Var.b;
        boolean z3 = cyaVar2 != null && cyaVar2.a == 7;
        if (!z2 || !z3 ? z2 != z3 : cyaVar.Y != cyaVar2.Y || !TextUtils.equals(cyaVar.Z, cyaVar2.Z)) {
            PlaybackException playbackExceptionM = qa7.m(cyaVar2);
            qh7Var.c(10, new k48(2, playbackExceptionM));
            if (playbackExceptionM != null) {
                qh7Var.c(10, new k48(3, playbackExceptionM));
            }
        }
        if (t48Var2.c != t48Var.c) {
            qh7Var.c(14, new q48(this));
        }
        fza fzaVar2 = (fza) yd3Var2.a;
        if (fzaVar2.y != fzaVar.y) {
            final int i3 = 6;
            qh7Var.c(4, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i3) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (fzaVar2.t != fzaVar.t) {
            final int i4 = 7;
            qh7Var.c(5, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i4) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (fzaVar2.v != fzaVar.v) {
            final int i5 = 8;
            qh7Var.c(7, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i5) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (!fzaVar2.g.equals(fzaVar.g)) {
            final int i6 = 9;
            qh7Var.c(12, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i6) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (fzaVar2.h != fzaVar.h) {
            final int i7 = 10;
            qh7Var.c(8, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i7) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (fzaVar2.i != fzaVar.i) {
            final int i8 = 11;
            qh7Var.c(9, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i8) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (!fzaVar2.o.equals(fzaVar.o)) {
            final int i9 = 0;
            qh7Var.c(20, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i9) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (!fzaVar2.q.equals(fzaVar.q)) {
            final int i10 = 1;
            qh7Var.c(29, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i10) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (fzaVar2.r != fzaVar.r || fzaVar2.s != fzaVar.s) {
            final int i11 = 2;
            qh7Var.c(30, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i11) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (!((eya) yd3Var2.c).equals((eya) yd3Var.c)) {
            final int i12 = 3;
            qh7Var.c(13, new lh7() { // from class: p48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i12) {
                        case 0:
                            hyaVar.v(((fza) yd3Var.a).o);
                            break;
                        case 1:
                            hyaVar.t0(((fza) yd3Var.a).q);
                            break;
                        case 2:
                            fza fzaVar22 = (fza) yd3Var.a;
                            hyaVar.i(fzaVar22.r, fzaVar22.s);
                            break;
                        case 3:
                            hyaVar.q0((eya) yd3Var.c);
                            break;
                        case 4:
                            fza fzaVar3 = (fza) yd3Var.a;
                            hyaVar.f0(fzaVar3.j, fzaVar3.k);
                            break;
                        case 5:
                            hyaVar.c0(((fza) yd3Var.a).m);
                            break;
                        case 6:
                            hyaVar.h(((fza) yd3Var.a).y);
                            break;
                        case 7:
                            hyaVar.d(4, ((fza) yd3Var.a).t);
                            break;
                        case 8:
                            hyaVar.n(((fza) yd3Var.a).v);
                            break;
                        case 9:
                            hyaVar.p0(((fza) yd3Var.a).g);
                            break;
                        case 10:
                            hyaVar.onRepeatModeChanged(((fza) yd3Var.a).h);
                            break;
                        default:
                            hyaVar.O(((fza) yd3Var.a).i);
                            break;
                    }
                }
            });
        }
        if (!((w1d) yd3Var2.b).equals((w1d) yd3Var.b)) {
            r38Var.getClass();
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            r38Var.o.e();
        }
        if (!((ws6) yd3Var2.d).equals(ws6Var)) {
            r38Var.getClass();
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            p38 p38Var2 = r38Var.o;
            p38Var2.getClass();
            p38.r();
            p38Var2.g();
        }
        if (((f2d) yd3Var.f) != null) {
            r38Var.getClass();
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            r38Var.o.getClass();
        }
        qh7Var.b();
    }

    @Override // defpackage.q38
    public final void connect() {
        m3d m3dVar = this.c;
        int type = m3dVar.a.getType();
        r38 r38Var = this.b;
        if (type != 0) {
            r38Var.G(new r48(this, 1));
            return;
        }
        Object objC = m3dVar.a.c();
        oyb.l(objC);
        r38Var.G(new zo5(this, 16, (uc8) objC));
        r38Var.X.post(new r48(this, 0));
    }

    @Override // defpackage.q38
    public final wxa d() {
        return ((fza) this.m.a).g;
    }

    @Override // defpackage.q38
    public final void d0(int i, List list) {
        oyb.d(i >= 0);
        if (list.isEmpty()) {
            return;
        }
        bkb bkbVar = (bkb) ((fza) this.m.a).j;
        if (bkbVar.q()) {
            H0(0, -9223372036854775807L, list);
            return;
        }
        int iMin = Math.min(i, x0().p());
        bkb bkbVarT = bkbVar.t(iMin, list);
        int iP0 = p0();
        int size = list.size();
        if (iP0 >= iMin) {
            iP0 += size;
        }
        fza fzaVarM = ((fza) this.m.a).m(bkbVarT, iP0);
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarM, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        if (P()) {
            h(iMin, list);
        }
    }

    @Override // defpackage.q38
    public final float e() {
        return 1.0f;
    }

    @Override // defpackage.q38
    public final long e0() {
        return ((fza) this.m.a).c.e;
    }

    @Override // defpackage.q38
    public final void f(wxa wxaVar) {
        if (!wxaVar.equals(d())) {
            fza fzaVarE = ((fza) this.m.a).e(wxaVar);
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarE, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        y38 y38VarP = this.g.P();
        float f = wxaVar.a;
        if (f == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        y38VarP.E.setPlaybackSpeed(f);
    }

    @Override // defpackage.q38
    public final void f0() {
        this.g.P().E.skipToNext();
    }

    @Override // defpackage.q38
    public final void g(float f) {
        ez3.j0("Session doesn't support setting player volume");
    }

    @Override // defpackage.q38
    public final void g0(int i) {
        int iL = l() - 1;
        if (iL >= I().b) {
            fza fzaVarC = ((fza) this.m.a).c(iL, z0());
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarC, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        ((v38) this.g.b).a.adjustVolume(-1, i);
    }

    @Override // defpackage.q38
    public final int getPlaybackState() {
        return ((fza) this.m.a).y;
    }

    @Override // defpackage.q38
    public final int getRepeatMode() {
        return ((fza) this.m.a).h;
    }

    public final void h(int i, List list) {
        ArrayList arrayList = new ArrayList();
        tw0 tw0Var = new tw0(this, new AtomicInteger(0), list, arrayList, i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = ((l68) list.get(i2)).d.k;
            if (bArr == null) {
                arrayList.add(null);
                tw0Var.run();
            } else {
                ch7 ch7VarN = this.f.n(bArr);
                arrayList.add(ch7VarN);
                Handler handler = this.b.X;
                Objects.requireNonNull(handler);
                ch7VarN.c(tw0Var, new y44(handler, 0));
            }
        }
    }

    @Override // defpackage.q38
    public final spe h0() {
        return spe.b;
    }

    public final void i0(yd3 yd3Var, Integer num, Integer num2) {
        c0(false, this.k, yd3Var, num, num2);
    }

    @Override // defpackage.q38
    public final boolean isConnected() {
        return this.j;
    }

    @Override // defpackage.q38
    public final boolean j0() {
        return this.j;
    }

    @Override // defpackage.q38
    public final long k() {
        long jP = am7.p((fza) this.m.a, this.n, this.o, this.b.Y);
        this.n = jP;
        return jP;
    }

    @Override // defpackage.q38
    public final z78 k0() {
        return ((fza) this.m.a).m;
    }

    @Override // defpackage.q38
    public final int l() {
        fza fzaVar = (fza) this.m.a;
        if (fzaVar.q.a == 1) {
            return fzaVar.r;
        }
        mn mnVar = this.g;
        if (mnVar == null) {
            return 0;
        }
        w38 w38VarN = mnVar.N();
        gt6 gt6Var = qa7.a;
        if (w38VarN == null) {
            return 0;
        }
        return w38VarN.e;
    }

    @Override // defpackage.q38
    public final vw3 l0() {
        ez3.j0("Session doesn't support getting Cue");
        return vw3.c;
    }

    @Override // defpackage.q38
    public final void m(Surface surface) {
        ez3.j0("Session doesn't support setting Surface");
    }

    @Override // defpackage.q38
    public final void m0(k20 k20Var, boolean z) {
        ez3.j0("Legacy session doesn't support setting audio attributes remotely");
    }

    @Override // defpackage.q38
    public final boolean n() {
        return ((fza) this.m.a).c.b;
    }

    @Override // defpackage.q38
    public final void n0(z78 z78Var) {
        ez3.j0("Session doesn't support setting playlist metadata");
    }

    @Override // defpackage.q38
    public final int o0() {
        return -1;
    }

    @Override // defpackage.q38
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // defpackage.q38
    public final int p0() {
        return ((fza) this.m.a).c.a.b;
    }

    @Override // defpackage.q38
    public final void pause() {
        Y(false);
    }

    @Override // defpackage.q38
    public final void play() {
        Y(true);
    }

    @Override // defpackage.q38
    public final void prepare() {
        fza fzaVar = (fza) this.m.a;
        if (fzaVar.y != 1) {
            return;
        }
        fza fzaVarF = fzaVar.f(fzaVar.j.q() ? 4 : 2, null);
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarF, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        if (!((fza) this.m.a).j.q()) {
            K();
        }
    }

    @Override // defpackage.q38
    public final long q() {
        return ((fza) this.m.a).c.g;
    }

    @Override // defpackage.q38
    public final void q0(boolean z) {
        H(1, z);
    }

    @Override // defpackage.q38
    public final void r(int i, long j) {
        T(i, j);
    }

    @Override // defpackage.q38
    public final void r0(hya hyaVar) {
        this.d.e(hyaVar);
    }

    @Override // defpackage.q38
    public final void release() {
        Messenger messenger;
        if (this.i) {
            return;
        }
        this.i = true;
        j18 j18Var = this.h;
        if (j18Var != null) {
            h18 h18Var = j18Var.a;
            qe4 qe4Var = h18Var.f;
            if (qe4Var != null && (messenger = h18Var.g) != null) {
                try {
                    qe4Var.E(7, null, messenger);
                } catch (RemoteException unused) {
                }
            }
            h18Var.b.disconnect();
            this.h = null;
        }
        mn mnVar = this.g;
        if (mnVar != null) {
            s48 s48Var = this.e;
            if (s48Var == null) {
                throw new IllegalArgumentException("callback must not be null");
            }
            if (((Set) mnVar.c).remove(s48Var)) {
                try {
                    ((v38) mnVar.b).b(s48Var);
                } finally {
                    s48Var.j(null);
                }
            }
            s48Var.d.removeCallbacksAndMessages(null);
            this.g = null;
        }
        this.j = false;
        this.d.d();
    }

    @Override // defpackage.q38
    public final eya s() {
        return (eya) this.m.c;
    }

    @Override // defpackage.q38
    public final void s0(List list, int i, int i2) {
        oyb.d(i >= 0 && i <= i2);
        int iP = ((bkb) ((fza) this.m.a).j).p();
        if (i > iP) {
            return;
        }
        int iMin = Math.min(i2, iP);
        d0(iMin, list);
        U(i, iMin);
    }

    @Override // defpackage.q38
    public final void seekTo(long j) {
        T(p0(), j);
    }

    @Override // defpackage.q38
    public final void setPlaybackSpeed(float f) {
        if (f != d().a) {
            fza fzaVarE = ((fza) this.m.a).e(new wxa(f));
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarE, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        y38 y38VarP = this.g.P();
        if (f == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        y38VarP.E.setPlaybackSpeed(f);
    }

    @Override // defpackage.q38
    public final void setRepeatMode(int i) {
        if (i != getRepeatMode()) {
            fza fzaVarI = ((fza) this.m.a).i(i);
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarI, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        y38 y38VarP = this.g.P();
        int iN = qa7.n(i);
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionCompat.ACTION_ARGUMENT_REPEAT_MODE, iN);
        y38VarP.V(MediaSessionCompat.ACTION_SET_REPEAT_MODE, bundle);
    }

    @Override // defpackage.q38
    public final void stop() {
        fza fzaVar = (fza) this.m.a;
        if (fzaVar.y == 1) {
            return;
        }
        n2d n2dVar = fzaVar.c;
        jya jyaVar = n2dVar.a;
        long j = jyaVar.f;
        long j2 = n2dVar.d;
        fza fzaVarJ = fzaVar.j(new n2d(jyaVar, false, SystemClock.elapsedRealtime(), j2, j, am7.e(j, j2), 0L, -9223372036854775807L, j2, j));
        fza fzaVar2 = (fza) this.m.a;
        if (fzaVar2.y != 1) {
            fzaVarJ = fzaVarJ.f(1, fzaVar2.a);
        }
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarJ, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        this.g.P().E.stop();
    }

    @Override // defpackage.q38
    public final void t(l68 l68Var, long j) {
        H0(0, j, ws6.n(l68Var));
    }

    @Override // defpackage.q38
    public final void t0(int i, int i2) {
        u0(i, i + 1, i2);
    }

    @Override // defpackage.q38
    public final boolean u() {
        return ((fza) this.m.a).t;
    }

    @Override // defpackage.q38
    public final void u0(int i, int i2, int i3) {
        oyb.d(i >= 0 && i <= i2 && i3 >= 0);
        bkb bkbVar = (bkb) ((fza) this.m.a).j;
        int iP = bkbVar.p();
        int iMin = Math.min(i2, iP);
        int i4 = iMin - i;
        int i5 = iP - i4;
        int i6 = i5 - 1;
        int iMin2 = Math.min(i3, i5);
        if (i >= iP || i == iMin || i == iMin2) {
            return;
        }
        int iP0 = p0();
        if (iP0 >= i) {
            iP0 = iP0 < iMin ? -1 : iP0 - i4;
        }
        if (iP0 == -1) {
            iP0 = oze.j(i, 0, i6);
            ez3.j0("Currently playing item will be removed and added back to mimic move. Assumes item at " + iP0 + " would be the new current item");
        }
        if (iP0 >= iMin2) {
            iP0 += i4;
        }
        ArrayList arrayList = new ArrayList(bkbVar.e);
        oze.R(arrayList, i, iMin, iMin2);
        fza fzaVarM = ((fza) this.m.a).m(new bkb(ws6.j(arrayList), bkbVar.f), iP0);
        yd3 yd3Var = this.m;
        i0(new yd3(fzaVarM, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        if (P()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < i4; i7++) {
                arrayList2.add((sc8) this.k.d.get(i));
                this.g.U(((sc8) this.k.d.get(i)).a);
            }
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                this.g.t(((sc8) arrayList2.get(i8)).a, i8 + iMin2);
            }
        }
    }

    @Override // defpackage.q38
    public final void v() {
        U(0, Integer.MAX_VALUE);
    }

    @Override // defpackage.q38
    public final int v0() {
        return 0;
    }

    @Override // defpackage.q38
    public final void w(boolean z) {
        if (z != E0()) {
            fza fzaVarK = ((fza) this.m.a).k(z);
            yd3 yd3Var = this.m;
            i0(new yd3(fzaVarK, (w1d) yd3Var.b, (eya) yd3Var.c, (ws6) yd3Var.d, (Bundle) yd3Var.e, null), null, null);
        }
        y38 y38VarP = this.g.P();
        gt6 gt6Var = qa7.a;
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionCompat.ACTION_ARGUMENT_SHUFFLE_MODE, z ? 1 : 0);
        y38VarP.V(MediaSessionCompat.ACTION_SET_SHUFFLE_MODE, bundle);
    }

    @Override // defpackage.q38
    public final void w0(List list) {
        d0(Integer.MAX_VALUE, list);
    }

    @Override // defpackage.q38
    public final int x() {
        return ((fza) this.m.a).c.f;
    }

    @Override // defpackage.q38
    public final vje x0() {
        return ((fza) this.m.a).j;
    }

    @Override // defpackage.q38
    public final long y() {
        return ((fza) this.m.a).C;
    }

    @Override // defpackage.q38
    public final void z(hya hyaVar) {
        this.d.a(hyaVar);
    }

    @Override // defpackage.q38
    public final boolean z0() {
        fza fzaVar = (fza) this.m.a;
        if (fzaVar.q.a == 1) {
            return fzaVar.s;
        }
        mn mnVar = this.g;
        if (mnVar != null) {
            w38 w38VarN = mnVar.N();
            gt6 gt6Var = qa7.a;
            if (w38VarN != null && w38VarN.e == 0) {
                return true;
            }
        }
        return false;
    }
}
