package defpackage;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class kd8 implements h36, hc8, pg6, j2e {
    public Object X;
    public Object a;
    public Object b;
    public Object c;
    public long o;

    public static final List l(kd8 kd8Var, dh2 dh2Var, String str) {
        kd8Var.getClass();
        return myc.U(myc.L(new vqe(myc.L(new es(2, dh2Var.c), new ljc(10, kd8Var)), new lxc(kd8Var, str, 5)), new u1c(17)));
    }

    public static void n(ArrayList arrayList, List list) {
        String str = (String) myc.O(new vqe(myc.L(new es(2, list), new ljc()), new u1c(16)));
        if (str != null) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = hhd.o(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str.subSequence(i, length + 1).toString().length() > 0) {
                arrayList.add(str);
            }
        }
    }

    public void A() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void B(int i) {
        vc8 vc8Var = ((md8) this.X).j;
        int iN = qa7.n(i);
        qc8 qc8Var = vc8Var.a;
        if (qc8Var.j != iN) {
            qc8Var.j = iN;
            synchronized (qc8Var.d) {
                for (int iBeginBroadcast = qc8Var.f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((jn6) qc8Var.f.getBroadcastItem(iBeginBroadcast)).onRepeatModeChanged(iN);
                    } catch (RemoteException unused) {
                    }
                }
                qc8Var.f.finishBroadcast();
            }
        }
    }

    public void C(boolean z) {
        vc8 vc8Var = ((md8) this.X).j;
        gt6 gt6Var = qa7.a;
        qc8 qc8Var = vc8Var.a;
        if (qc8Var.k != z) {
            qc8Var.k = z ? 1 : 0;
            synchronized (qc8Var.d) {
                for (int iBeginBroadcast = qc8Var.f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((jn6) qc8Var.f.getBroadcastItem(iBeginBroadcast)).onShuffleModeChanged(z ? 1 : 0);
                    } catch (RemoteException unused) {
                    }
                }
                qc8Var.f.finishBroadcast();
            }
        }
    }

    public void D(vje vjeVar) {
        F(vjeVar);
        E();
    }

    public void E() {
        Bitmap bitmap;
        a68 a68Var;
        md8 md8Var = (md8) this.X;
        qza qzaVar = md8Var.f.s;
        l68 l68VarW = qzaVar.W();
        z78 z78VarI0 = qzaVar.i0();
        long jC = -9223372036854775807L;
        if ((!qzaVar.t1(16) || !qzaVar.K1()) && qzaVar.t1(16)) {
            jC = qzaVar.c();
        }
        String str = l68VarW != null ? l68VarW.a : "";
        Uri uri = (l68VarW == null || (a68Var = l68VarW.b) == null) ? null : a68Var.a;
        if (Objects.equals((z78) this.a, z78VarI0) && Objects.equals((String) this.b, str) && Objects.equals((Uri) this.c, uri) && this.o == jC) {
            return;
        }
        this.b = str;
        this.c = uri;
        this.a = z78VarI0;
        this.o = jC;
        cd8 cd8Var = md8Var.f;
        ch7 ch7VarH = cd8Var.m.h(z78VarI0);
        if (ch7VarH != null) {
            md8Var.o = null;
            if (ch7VarH.isDone()) {
                try {
                    bitmap = (Bitmap) swb.u(ch7VarH);
                } catch (CancellationException | ExecutionException e) {
                    ez3.j0("Failed to load bitmap: " + e.getMessage());
                }
            } else {
                kd8 kd8Var = new kd8();
                kd8Var.X = this;
                kd8Var.a = z78VarI0;
                kd8Var.b = str;
                kd8Var.c = uri;
                kd8Var.o = jC;
                md8Var.o = kd8Var;
                Handler handler = cd8Var.l;
                Objects.requireNonNull(handler);
                ch7VarH.c(new p36(ch7VarH, 0, kd8Var), new y44(handler, 0));
            }
            bitmap = null;
        } else {
            bitmap = null;
        }
        md8.J(md8Var.j, qa7.l(z78VarI0, str, uri, jC, bitmap));
    }

    public void F(vje vjeVar) {
        md8 md8Var = (md8) this.X;
        qza qzaVar = md8Var.f.s;
        if (!(qzaVar.X.a(17) && qzaVar.s().a(17)) || vjeVar.q()) {
            md8.L(md8Var.j, null);
            return;
        }
        gt6 gt6Var = qa7.a;
        ArrayList arrayList = new ArrayList();
        tje tjeVar = new tje();
        for (int i = 0; i < vjeVar.p(); i++) {
            arrayList.add(vjeVar.n(i, tjeVar, 0L).c);
        }
        ArrayList arrayList2 = new ArrayList();
        co1 co1Var = new co1(this, new AtomicInteger(0), arrayList, arrayList2, vjeVar, 5);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            byte[] bArr = ((l68) arrayList.get(i2)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                co1Var.run();
            } else {
                cd8 cd8Var = md8Var.f;
                ch7 ch7VarN = cd8Var.m.n(bArr);
                arrayList2.add(ch7VarN);
                Handler handler = cd8Var.l;
                Objects.requireNonNull(handler);
                ch7VarN.c(co1Var, new y44(handler, 0));
            }
        }
    }

    @Override // defpackage.h36
    public void a(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        kd8 kd8Var = (kd8) this.X;
        md8 md8Var = (md8) kd8Var.X;
        if (this != md8Var.o) {
            return;
        }
        md8.J(md8Var.j, qa7.l((z78) this.a, (String) this.b, (Uri) this.c, this.o, bitmap));
        cd8 cd8Var = ((md8) kd8Var.X).f;
        oze.W(cd8Var.o, new wc8(cd8Var, 1));
    }

    @Override // defpackage.j2e
    public List c() {
        return (List) ((gy9) ((pk) this.a)).L(new dt(this.o, "MEMBER", 0L, 100, (String) null), (qmc) this.c).h(new mb1(22, this)).e();
    }

    @Override // defpackage.h36
    public void e(Throwable th) {
        if (this != ((md8) ((kd8) this.X).X).o) {
            return;
        }
        ez3.j0("Failed to load bitmap: " + th.getMessage());
    }

    @Override // defpackage.j2e
    public List g(String str) {
        return (List) new aid(((gy9) ((pk) this.a)).L(new dt(this.o, "MEMBER", 0L, 100, str == null ? null : (str.length() <= 1 || str.charAt(0) != '@') ? str : str.substring(1)), (qmc) this.c).h(new s5c(this, str, false, 5)), null, hw4.a).e();
    }

    @Override // defpackage.hc8
    public void h(int i, eya eyaVar) {
        md8 md8Var = (md8) this.X;
        qza qzaVar = md8Var.f.s;
        md8.K(md8Var, qzaVar);
        md8Var.S(qzaVar);
    }

    @Override // defpackage.hc8
    public void j(int i, n2d n2dVar, boolean z, boolean z2, int i2) {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    @Override // defpackage.pg6
    public og6 k() {
        int iOrdinal = ((md4) this.a).ordinal();
        if (iOrdinal == 0) {
            return (x1a) ((r7e) this.c).getValue();
        }
        if (iOrdinal == 1) {
            return (v1a) ((r7e) this.X).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.j2e
    public List m(LinkedHashSet linkedHashSet) {
        if (Looper.getMainLooper().isCurrentThread()) {
            udd.S("SuggestContactsNetworkRepository", "Load contacts was called from the main thread.", new IllegalStateException("Load contacts was called from the main thread."));
        }
        return (List) xs7.M(bw4.a, new i2e(this, linkedHashSet, null));
    }

    public void o(k20 k20Var) {
        md8 md8Var = (md8) this.X;
        if (md8Var.f.s.I().a == 0) {
            int iW = qa7.w(k20Var);
            qc8 qc8Var = md8Var.j.a;
            qc8Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(iW);
            qc8Var.a.setPlaybackToLocal(builder.build());
        }
    }

    @Override // defpackage.hc8
    public void onDisconnected() {
    }

    public void p() {
        int i;
        oza ozaVar;
        md8 md8Var = (md8) this.X;
        qza qzaVar = md8Var.f.s;
        if (qzaVar.I().a == 0) {
            ozaVar = null;
        } else {
            eya eyaVarS = qzaVar.s();
            if (eyaVarS.a.a(26, 34)) {
                i = eyaVarS.a.a(25, 33) ? 2 : 1;
            } else {
                i = 0;
            }
            Handler handler = new Handler(qzaVar.a.z1());
            int iL = qzaVar.t1(23) ? qzaVar.l() : 0;
            uf4 uf4VarI = qzaVar.I();
            ozaVar = new oza(qzaVar, i, uf4VarI.c, iL, uf4VarI.d, handler);
        }
        md8Var.m = ozaVar;
        vc8 vc8Var = md8Var.j;
        if (ozaVar != null) {
            qc8 qc8Var = vc8Var.a;
            qc8Var.getClass();
            qc8Var.a.setPlaybackToRemote(ozaVar.a());
        } else {
            int iW = qa7.w(qzaVar.t1(21) ? qzaVar.F() : k20.g);
            qc8 qc8Var2 = vc8Var.a;
            qc8Var2.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(iW);
            qc8Var2.a.setPlaybackToLocal(builder.build());
        }
    }

    public void q(int i, boolean z) {
        oza ozaVar = ((md8) this.X).m;
        if (ozaVar != null) {
            if (z) {
                i = 0;
            }
            ozaVar.d = i;
            rdf.a(ozaVar.a(), i);
        }
    }

    public void r() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void s(l68 l68Var) {
        E();
        md8 md8Var = (md8) this.X;
        if (l68Var == null) {
            md8Var.j.a.a.setRatingType(0);
        } else {
            vc8 vc8Var = md8Var.j;
            vc8Var.a.a.setRatingType(qa7.x(l68Var.d.i));
        }
        md8Var.S(md8Var.f.s);
    }

    public void t() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void u() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void v() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void w() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void x(int i, qza qzaVar) {
        D(qzaVar.c0());
        z(qzaVar.t1(18) ? qzaVar.k0() : z78.J);
        qzaVar.i0();
        E();
        C(qzaVar.E0());
        B(qzaVar.getRepeatMode());
        qzaVar.I();
        p();
        md8.K((md8) this.X, qzaVar);
        s(qzaVar.W());
    }

    public void y() {
        md8 md8Var = (md8) this.X;
        md8Var.S(md8Var.f.s);
    }

    public void z(z78 z78Var) {
        md8 md8Var = (md8) this.X;
        CharSequence queueTitle = ((v38) md8Var.j.b.b).a.getQueueTitle();
        CharSequence charSequence = z78Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        qza qzaVar = md8Var.f.s;
        if (!qzaVar.X.a(17) || !qzaVar.s().a(17)) {
            charSequence = null;
        }
        md8Var.j.a.a.setQueueTitle(charSequence);
    }
}
