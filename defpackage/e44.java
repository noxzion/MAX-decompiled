package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.Task;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.inviteactions.invitebyphone.InviteByPhoneScreen;
import one.me.login.inputphone.InputPhoneScreen;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.fragments.FrgAttachView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class e44 implements lh7, k75, bid, x4e, tb4, ub4, j26, hx9, kh7, of3, x1b, x7a, uw9, fa7, i83, m48, y48 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e44(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        return (nsf) ((k26) this.b).invoke(view, nsfVar, (Rect) this.c);
    }

    @Override // defpackage.k75
    /* renamed from: a */
    public e75[] mo0a() {
        n94 n94Var = (n94) this.b;
        s1e s1eVar = n94Var.c;
        xu5 xu5Var = (xu5) this.c;
        return new e75[]{s1eVar.b(xu5Var) ? new m1e(n94Var.c.d(xu5Var), xu5Var) : new l94(xu5Var)};
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Object obj2 = this.c;
        int i = 0;
        Object obj3 = this.b;
        switch (this.a) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                FrgAttachView frgAttachView = (FrgAttachView) obj3;
                frgAttachView.G1 = (xm8) obj;
                while (true) {
                    if (i < frgAttachView.G1.a.D0.v()) {
                        o10 o10VarU = frgAttachView.G1.a.D0.u(i);
                        if (o10VarU.q.equals(frgAttachView.H1.q)) {
                            frgAttachView.H1 = o10VarU;
                        } else {
                            if (o10VarU.g()) {
                                f10 f10Var = o10VarU.g;
                                if (f10Var.g.q.equals(frgAttachView.H1.q)) {
                                    frgAttachView.H1 = f10Var.g;
                                }
                            }
                            i++;
                        }
                    }
                }
                if (frgAttachView.s1() != null) {
                    ((ActAttachesView) frgAttachView.s1()).m0(frgAttachView.G1);
                }
                ((j6) obj2).run();
                break;
            default:
                cl7 cl7Var = (cl7) obj3;
                cl7Var.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    pwc pwcVar = cl7Var.b;
                    tk7 tk7Var = cl7Var.X;
                    kpa kpaVarE = pwcVar.e(tk7Var);
                    Uri uri = kpaVarE != null ? kpaVarE.X : null;
                    pl7 pl7Var = cl7Var.a;
                    pl7Var.O(tk7Var, null, 0, uri);
                    udd.n("cl7", "requestThumbnail " + tk7Var);
                    long j = tk7Var.b;
                    if (j == j) {
                        Uri uriX = at7.x(tk7Var.c);
                        if (uriX != null) {
                            cl7Var.d(0, uriX.toString());
                            break;
                        } else {
                            pl7Var.O(tk7Var, null, 0, null);
                            break;
                        }
                    }
                } else {
                    cl7Var.d(0, (String) obj2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.x1b
    /* renamed from: apply, reason: collision with other method in class */
    public boolean mo2apply(Object obj) {
        ((fq6) this.b).getClass();
        String strC = ((ov0) obj).c();
        int i = 0;
        while (true) {
            List list = (List) this.c;
            if (i >= list.size()) {
                return true;
            }
            if (!TextUtils.isEmpty(strC) && strC.startsWith((String) list.get(i))) {
                return false;
            }
            i++;
        }
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        dza dzaVar;
        if (o48Var.isConnected()) {
            fza fzaVar = o48Var.z;
            fza fzaVar2 = (fza) this.b;
            dza dzaVar2 = (dza) this.c;
            if (fzaVar != null && (dzaVar = o48Var.A) != null) {
                Pair pairW = am7.w(fzaVar, dzaVar, fzaVar2, dzaVar2, o48Var.t);
                fzaVar2 = (fza) pairW.first;
                dzaVar2 = (dza) pairW.second;
            }
            o48Var.z = null;
            o48Var.A = null;
            if (!o48Var.j.isEmpty()) {
                o48Var.z = fzaVar2;
                o48Var.A = dzaVar2;
                return;
            }
            fza fzaVar3 = o48Var.n;
            fza fzaVar4 = (fza) am7.w(fzaVar3, dza.c, fzaVar2, dzaVar2, o48Var.t).first;
            o48Var.n = fzaVar4;
            Integer numValueOf = (fzaVar3.d.equals(fzaVar2.d) && fzaVar3.e.equals(fzaVar2.e)) ? null : Integer.valueOf(fzaVar4.f);
            Integer numValueOf2 = !oze.a(fzaVar3.s(), fzaVar4.s()) ? Integer.valueOf(fzaVar4.b) : null;
            Integer numValueOf3 = !fzaVar3.j.equals(fzaVar4.j) ? Integer.valueOf(fzaVar4.k) : null;
            int i = fzaVar3.u;
            int i2 = fzaVar4.u;
            o48Var.W0(fzaVar3, fzaVar4, numValueOf3, (i == i2 && fzaVar3.t == fzaVar4.t) ? null : Integer.valueOf(i2), numValueOf, numValueOf2);
        }
    }

    @Override // defpackage.x7a
    public String e(String str, String str2) {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr = InputPhoneScreen.I0;
                InputPhoneScreen inputPhoneScreen = (InputPhoneScreen) obj2;
                return gt0.u((loa) inputPhoneScreen.C0.getValue(), ((y7a) obj).getCode(), str2, str, ((iv3) inputPhoneScreen.p0().B0.a.getValue()).b);
            default:
                k77[] k77VarArr2 = InviteByPhoneScreen.F0;
                InviteByPhoneScreen inviteByPhoneScreen = (InviteByPhoneScreen) obj2;
                return gt0.u((loa) inviteByPhoneScreen.B0.getValue(), ((y7a) obj).getCode(), str2, str, ((iv3) inviteByPhoneScreen.o0().z0.a.getValue()).b);
        }
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 21:
                o48 o48Var = (o48) this.b;
                o48Var.getClass();
                nn6Var.u0(o48Var.c, i, ((z78) this.c).c());
                break;
            case 22:
                nn6Var.i0(((o48) this.b).c, i, (Surface) this.c);
                break;
            case 23:
                nn6Var.B(((o48) this.b).c, i, ((mpe) this.c).c());
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                o48 o48Var2 = (o48) this.b;
                o48Var2.getClass();
                nn6Var.d0(o48Var2.c, i, ((l68) this.c).d(true));
                break;
            case 25:
                o48 o48Var3 = (o48) this.b;
                o48Var3.getClass();
                wxa wxaVar = (wxa) this.c;
                wxaVar.getClass();
                Bundle bundle = new Bundle();
                bundle.putFloat(wxa.e, wxaVar.a);
                bundle.putFloat(wxa.f, wxaVar.b);
                nn6Var.o0(o48Var3.c, i, bundle);
                break;
            default:
                o48 o48Var4 = (o48) this.b;
                o48Var4.getClass();
                ts6 ts6VarI = ws6.i();
                int i2 = 0;
                while (true) {
                    List list = (List) this.c;
                    if (i2 >= list.size()) {
                        nn6Var.Q(o48Var4.c, i, new it0(ts6VarI.j()));
                        break;
                    } else {
                        ts6VarI.a(((l68) list.get(i2)).d(true));
                        i2++;
                    }
                }
        }
    }

    @Override // defpackage.x4e
    public void g(cb0 cb0Var) {
        bb4 bb4Var = (bb4) this.b;
        bb4Var.getClass();
        t36 t36Var = t36.b;
        if (((y4e) this.c).c.a() && cb0Var.d) {
            t36Var = t36.c;
        }
        vj4 vj4Var = bb4Var.a;
        w36.d((AtomicBoolean) vj4Var.c, true);
        w36.c((Thread) vj4Var.e);
        if (((t36) vj4Var.n) != t36Var) {
            vj4Var.n = t36Var;
            vj4Var.v(vj4Var.b);
        }
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return new u90((String) this.b, ((yc5) this.c).g((Context) uwbVar.a(Context.class)));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    @Override // defpackage.tb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.e8c i(int r17, defpackage.toe r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.i(int, toe, int[]):e8c");
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((hd) obj).B0((gd) this.b, (Exception) this.c);
                break;
            case 10:
                ((gya) obj).I(((txa) this.b).h, (epe) this.c);
                break;
            case 26:
                ((hya) obj).H(((Integer) this.c).intValue(), (l68) this.b);
                break;
            default:
                ((hya) obj).H(((Integer) this.c).intValue(), ((fza) ((yd3) this.b).a).s());
                break;
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Exception {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 2:
                pib pibVar = (pib) obj;
                ((aa4) obj2).getClass();
                try {
                    if (ihdVar.h()) {
                        return;
                    }
                    udd.p("aa4", "start connect to host: %s", pibVar.f.toString());
                    try {
                        pibVar.e = ihdVar;
                        pibVar.connect();
                        ihdVar.a(pibVar);
                        return;
                    } catch (Exception e) {
                        udd.p("aa4", "close socket for host: %s", pibVar.f.toString());
                        Socket socket = pibVar.d;
                        if (socket != null) {
                            try {
                                socket.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw e;
                    }
                } catch (Exception e2) {
                    if (ihdVar.h()) {
                        return;
                    }
                    ihdVar.onError(e2);
                    return;
                }
            default:
                st7 st7Var = (st7) obj2;
                st7Var.getClass();
                st7.a();
                cbe cbeVar = st7Var.f;
                cbeVar.getClass();
                int i = zhc.D;
                cbeVar.b();
                Context context = (Context) obj;
                Bitmap bitmapU = at7.U(context, i);
                Bitmap bitmapP = at7.P((int) (bitmapU.getWidth() * 1.5d), (int) (bitmapU.getHeight() * 1.5d), bitmapU);
                ConcurrentHashMap concurrentHashMap = st7Var.e;
                rt7 rt7Var = rt7.a;
                st7Var.g.getClass();
                concurrentHashMap.put(rt7Var, qr4.p(bitmapU));
                boolean z = st7Var.h;
                if (z) {
                    bitmapU.recycle();
                }
                concurrentHashMap.put(rt7.b, qr4.p(bitmapP));
                if (z) {
                    bitmapP.recycle();
                }
                int i2 = zhc.E;
                cbeVar.b();
                Bitmap bitmapU2 = at7.U(context, i2);
                Bitmap bitmapP2 = at7.P((int) (bitmapU2.getWidth() * 1.5d), (int) (bitmapU2.getHeight() * 1.5d), bitmapU2);
                concurrentHashMap.put(rt7.c, qr4.p(bitmapU2));
                if (z) {
                    bitmapU2.recycle();
                }
                concurrentHashMap.put(rt7.o, qr4.p(bitmapP2));
                if (z) {
                    bitmapP2.recycle();
                }
                ihdVar.a(concurrentHashMap);
                return;
        }
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        ((zy4) this.b).a((Intent) this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    @Override // defpackage.ub4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.e8c m(int r17, defpackage.uoe r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.m(int, uoe, int[]):e8c");
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 8:
                List list = (List) obj;
                mu4 mu4Var = (mu4) this.b;
                mu4Var.getClass();
                gt4 gt4Var = (gt4) this.c;
                return new gt4(gt4Var.a, gt4Var.b, mu4Var.c.e(gt4Var.c), list, gt4Var.e, gt4Var.f, gt4Var.g);
            default:
                ad5 ad5Var = (ad5) this.b;
                ad5Var.getClass();
                for (xm8 xm8Var : (List) obj) {
                    vo8 vo8Var = xm8Var.a;
                    j10 j10Var = j10.y0;
                    if (vo8Var.l(j10Var)) {
                        vo8 vo8Var2 = xm8Var.a;
                        o10 o10VarX = vo8Var2.D0.x(j10Var);
                        if (o10VarX != null) {
                            if (((String) this.c).equals(o10VarX.q)) {
                                sk7 sk7VarM = ((nqc) ad5Var.b).m();
                                sk7VarM.getClass();
                                return sk7.b(sk7VarM, vo8Var2.b, false, 26);
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return dhd.f(new IllegalStateException("no message found on screen"));
        }
    }
}
