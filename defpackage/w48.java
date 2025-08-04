package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.notifications.settings.NotificationsSettingsScreen;
import one.me.profile.ProfileScreen;
import one.me.profile.screens.invite.ProfileInviteScreen;
import one.me.profileedit.ProfileEditScreen;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.profileedit.screens.memberpermissions.ProfileMemberPermissionsScreen;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class w48 implements y48, ld8, nf3, le8, xz2, of3, syb, bid, mr6, otc, uw9, tn1, j26, cr3, ou9, vic {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w48(ck5 ck5Var) {
        this.a = 26;
        this.b = bw4.a;
        this.c = ck5Var;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        boolean z;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = e87.a;
        boolean zB = e87.b(e87.c);
        k40 k40Var = (k40) this.b;
        Context context = (Context) this.c;
        if (zB) {
            int iA = e87.a(context);
            int i2 = marginLayoutParams.bottomMargin;
            marginLayoutParams.bottomMargin = i2 >= iA ? ((fca) k40Var.o).X.c : iA + i2;
            z = true;
        } else {
            if (!k40Var.b || marginLayoutParams.bottomMargin < e87.a(context)) {
                marginLayoutParams.bottomMargin = Math.max(marginLayoutParams.bottomMargin, nsfVar.a.f(7).d);
            } else {
                marginLayoutParams.bottomMargin -= e87.a(context);
            }
            z = false;
        }
        k40Var.b = z;
        view.setLayoutParams(marginLayoutParams);
        return nsfVar;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                qza qzaVar = (qza) obj;
                me8 me8Var = (me8) this.b;
                me8Var.getClass();
                mpe mpeVarB = (mpe) this.c;
                if (!mpeVarB.A.isEmpty()) {
                    kpe kpeVarC = mpeVarB.a().c();
                    rue it = mpeVarB.A.values().iterator();
                    while (it.hasNext()) {
                        fpe fpeVar = (fpe) it.next();
                        uoe uoeVar = (uoe) me8Var.g.x0.get(fpeVar.a.b);
                        if (uoeVar == null || fpeVar.a.a != uoeVar.a) {
                            kpeVarC.a(fpeVar);
                        } else {
                            kpeVarC.a(new fpe(uoeVar, fpeVar.b));
                        }
                    }
                    mpeVarB = kpeVarC.b();
                }
                qzaVar.Q(mpeVarB);
                break;
            case 4:
                cd8 cd8Var = (cd8) ((me8) this.b).c.get();
                if (cd8Var != null && !cd8Var.i()) {
                    cd8Var.g((ic8) this.c, false);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
            default:
                urd.N((p10) obj, (String) this.b, new xp(4, (u16) this.c));
                break;
            case 8:
                urd.N((p10) obj, (String) this.b, (of3) this.c);
                break;
            case 9:
                urd.O((m00) obj, (g10) this.c, ((j2b) ((to8) this.b).c).a.m());
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa A[Catch: all -> 0x0132, TryCatch #0 {all -> 0x0132, blocks: (B:26:0x00a4, B:28:0x00aa, B:30:0x00ba, B:31:0x00c6), top: B:52:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5  */
    @Override // defpackage.j26
    /* renamed from: apply */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo45apply(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w48.mo45apply(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.ld8
    public void b(ic8 ic8Var) {
        switch (this.a) {
            case 1:
                Bundle bundle = (Bundle) this.c;
                md8 md8Var = (md8) this.b;
                if (bundle == null) {
                    md8Var.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                }
                md8Var.f.m(ic8Var);
                break;
            default:
                md8 md8Var2 = (md8) this.b;
                md8Var2.getClass();
                String str = ((c58) this.c).a;
                if (TextUtils.isEmpty(str)) {
                    ez3.j0("onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    qza qzaVar = md8Var2.f.s;
                    if (qzaVar.t1(17)) {
                        vje vjeVarX0 = qzaVar.x0();
                        tje tjeVar = new tje();
                        for (int i = 0; i < vjeVarX0.p(); i++) {
                            if (TextUtils.equals(vjeVarX0.n(i, tjeVar, 0L).c.a, str)) {
                                qzaVar.S(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        ez3.j0("Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        boolean z;
        if (o48Var.isConnected()) {
            eya eyaVar = o48Var.r;
            eya eyaVar2 = (eya) this.c;
            boolean z2 = !oze.a(eyaVar, eyaVar2);
            w1d w1dVar = o48Var.q;
            w1d w1dVar2 = (w1d) this.b;
            boolean z3 = !oze.a(w1dVar, w1dVar2);
            if (z2 || z3) {
                o48Var.q = w1dVar2;
                boolean z4 = false;
                if (z2) {
                    o48Var.r = eyaVar2;
                    eya eyaVar3 = o48Var.t;
                    eya eyaVarI = o48.i(eyaVar2, o48Var.s);
                    o48Var.t = eyaVarI;
                    z = !eyaVarI.equals(eyaVar3);
                } else {
                    z = false;
                }
                if (z3 || z) {
                    e8c e8cVar = o48Var.p;
                    e8c e8cVarA = t33.a(o48Var.o, w1dVar2, o48Var.t);
                    o48Var.p = e8cVarA;
                    z4 = !e8cVarA.equals(e8cVar);
                }
                if (z) {
                    o48Var.h.f(13, new b48(o48Var, 16));
                }
                r38 r38Var = o48Var.a;
                if (z3) {
                    r38Var.o(new b48(o48Var, w1dVar2));
                }
                if (z4) {
                    r38Var.o(new b48(o48Var, 18));
                }
            }
        }
    }

    @Override // defpackage.ou9
    public void d(at9 at9Var) {
        switch (this.a) {
            case 26:
                bj4.d(at9Var, new bw1(new lic(xs7.D(ha6.a, oi4.b.plus((hu3) this.b), ru3.c, new pic((ck5) ((pj5) this.c), at9Var, null)))));
                break;
            default:
                wu3 wu3Var = new wu3((String[]) this.b, at9Var, 2);
                aec aecVar = (aec) this.c;
                aecVar.e.a(wu3Var);
                bj4.d(at9Var, new a7(0, new sz((OneMeRoomDatabase) aecVar, 10, wu3Var)));
                at9Var.c(js.c);
                break;
        }
    }

    @Override // defpackage.xz2
    public boolean e(ClickableSpan clickableSpan, int i, int i2, String str, sf7 sf7Var, MotionEvent motionEvent) {
        int i3;
        g37 g37Var;
        ao8 ao8Var = (ao8) this.c;
        long j = ao8Var.N0;
        k09 k09Var = (k09) ((qn8) this.b);
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = k09Var.a;
        messagesListWidget.getClass();
        k77[] k77VarArr2 = MessagesListWidget.b1;
        k77 k77Var = k77VarArr2[1];
        long[] jArr = (long[]) messagesListWidget.c.a(messagesListWidget);
        e3 e3Var = messagesListWidget.N0;
        if (jArr == null || ((g37Var = (g37) e3Var.T0(messagesListWidget, k77VarArr2[7])) != null && !g37Var.isActive())) {
            if (messagesListWidget.t0().A().d()) {
                messagesListWidget.t0().A().e(j);
            } else {
                sf7 sf7Var2 = sf7.a;
                View view = ao8Var.M0;
                if (sf7Var == sf7Var2 || sf7Var == sf7.Y) {
                    int i4 = bm3.u(str) ? 3 : bm3.v(str) ? 2 : 1;
                    js8 js8VarV = messagesListWidget.t0().v();
                    if (js8VarV != null) {
                        bo8 bo8Var = (bo8) messagesListWidget.A0.getValue();
                        int iT = hr1.t(i4);
                        if (iT == 0) {
                            i3 = 1;
                        } else if (iT == 1) {
                            i3 = 3;
                        } else {
                            if (iT != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i3 = 2;
                        }
                        bo8Var.a(j, i3, js8VarV, 1);
                    }
                    e3Var.o1(messagesListWidget, k77VarArr2[7], xs7.E(messagesListWidget.getViewLifecycleScope(), null, ru3.b, new i09(j, str, motionEvent, messagesListWidget, i4, sf7Var, (ViewGroup) view, null), 1));
                    return true;
                }
                messagesListWidget.v0(j, view);
            }
        }
        return true;
    }

    @Override // defpackage.mr6
    public void f(nr6 nr6Var) {
        switch (this.a) {
            case 13:
                qe4 qe4Var = (qe4) this.b;
                qe4Var.getClass();
                ((mr6) this.c).f(qe4Var);
                break;
            default:
                yic yicVar = (yic) this.b;
                yicVar.getClass();
                ((mr6) this.c).f(yicVar);
                break;
        }
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        switch (this.a) {
            case 5:
                return cd8Var.i() ? swb.A(new p2d(-100)) : oze.g0((ch7) ((le8) this.b).h(cd8Var, ic8Var, i), new xz(cd8Var, ic8Var, (be8) this.c, 18));
            default:
                return cd8Var.i() ? swb.A(new p2d(-100)) : oze.g0((ch7) ((le8) this.b).h(cd8Var, ic8Var, i), new xz(cd8Var, ic8Var, (ke8) this.c, 19));
        }
    }

    @Override // defpackage.otc
    public int i(int i) {
        int i2 = 4;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr = NotificationsSettingsScreen.z0;
                f6c adapter = ((EndlessRecyclerView2) obj2).getAdapter();
                t93 t93Var = adapter instanceof t93 ? (t93) adapter : null;
                if (t93Var != null) {
                    Pair pairE = t93Var.E(i);
                    Integer num = pairE.first instanceof g7d ? (Integer) pairE.second : -1;
                    g7d g7dVar = ((NotificationsSettingsScreen) obj).X;
                    int iJ = g7dVar.j();
                    int iIntValue = num.intValue();
                    if (iIntValue >= 0 && iIntValue < iJ) {
                        e7d e7dVar = (e7d) ((pg7) g7dVar.C(num.intValue()));
                        if (e7dVar.u() != 0) {
                            if (num.intValue() != g7dVar.j() - 1) {
                                i2 = e7dVar.u() != ((e7d) ((pg7) g7dVar.C(num.intValue() - 1))).u() ? 1 : e7dVar.u() != ((e7d) ((pg7) g7dVar.C(num.intValue() + 1))).u() ? 3 : 2;
                            }
                        }
                        break;
                    }
                }
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case LangUtils.HASH_SEED /* 17 */:
            default:
                k77[] k77VarArr2 = ProfileScreen.H0;
                int iL = ((ncb) ((pg7) ((seb) ((EndlessRecyclerView2) obj2).getAdapter()).C(i))).getL0();
                if (!((ub9) obj).c(iL & 536870911)) {
                    if ((iL & 536870912) != 0) {
                        i2 = 1;
                    } else if ((iL & 1073741824) != 0) {
                        i2 = 2;
                    } else if ((iL & Integer.MIN_VALUE) != 0) {
                        i2 = 3;
                    }
                    break;
                }
                break;
            case 18:
                int iL2 = ((q8b) ((pg7) ((ProfileEditAdminPermissionsWidget) obj2).Z.C(i))).getL0();
                if (!((ub9) obj).c(iL2 & 536870911)) {
                    if (jjd.t(iL2)) {
                        i2 = 1;
                    } else if (jjd.v(iL2)) {
                        i2 = 2;
                    } else if (jjd.u(iL2)) {
                        i2 = 3;
                    }
                    break;
                }
                break;
            case 19:
                int iL3 = ((q8b) ((pg7) ((ProfileEditScreen) obj2).X.C(i))).getL0();
                if (!((ub9) obj).c(iL3 & 536870911)) {
                    if (jjd.t(iL3)) {
                        i2 = 1;
                    } else if (jjd.v(iL3)) {
                        i2 = 2;
                    } else if (jjd.u(iL3)) {
                        i2 = 3;
                    }
                    break;
                }
                break;
            case 20:
                int iL4 = ((ncb) ((pg7) ((ProfileInviteScreen) obj2).o.C(i))).getL0();
                if (!((ub9) obj).c(iL4 & 536870911)) {
                    if ((iL4 & 536870912) != 0) {
                        i2 = 1;
                    } else if ((iL4 & 1073741824) != 0) {
                        i2 = 2;
                    } else if ((iL4 & Integer.MIN_VALUE) != 0) {
                        i2 = 3;
                    }
                    break;
                }
                break;
            case 21:
                int iL5 = ((q8b) ((pg7) ((ProfileMemberPermissionsScreen) obj2).c.C(i))).getL0();
                if (!((ub9) obj).c(iL5 & 536870911)) {
                    if (jjd.t(iL5)) {
                        i2 = 1;
                    } else if (jjd.v(iL5)) {
                        i2 = 2;
                    } else if (jjd.u(iL5)) {
                        i2 = 3;
                    }
                    break;
                }
                break;
        }
        return i2;
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Throwable {
        Object y79Var;
        f3f f3fVar;
        xd9 xd9Var = (xd9) this.b;
        pwc pwcVar = xd9Var.X;
        tk7 tk7Var = (tk7) this.c;
        rwc rwcVarH = pwcVar.h(tk7Var);
        hi5 hi5VarV = x87.V(xd9Var.o, Uri.parse(tk7Var.a()));
        Point point = (Point) hi5VarV.f;
        if (rwcVarH == null || (f3fVar = rwcVarH.b) == null) {
            y79Var = new y79(0L, hi5VarV.c, Collections.singletonList(new w79(point.x, tk7Var.a(), point.y, hi5VarV.d)), false);
        } else {
            String strA = tk7Var.a();
            int i = point.x;
            int i2 = point.y;
            f3f f3fVar2 = rwcVarH.b;
            float f = f3fVar2.b;
            float f2 = hi5VarV.c;
            y79Var = new bse(strA, i, i2, hi5VarV.d, (long) (f * f2), (long) (f3fVar2.c * f2), f3fVar.d);
        }
        ihdVar.a(y79Var);
    }

    @Override // defpackage.cr3
    public Object l(Task task) {
        j1c j1cVar = (j1c) this.b;
        String str = (String) this.c;
        synchronized (j1cVar) {
            ((yr) j1cVar.c).remove(str);
        }
        return task;
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                e3 e3Var = (e3) this.b;
                yia yiaVar = (yia) e3Var.a;
                if (yiaVar != null) {
                    sn1 sn1Var2 = (sn1) yiaVar.a;
                    Objects.requireNonNull(sn1Var2);
                    sn1Var2.c();
                }
                Object obj = this.c;
                e3Var.a = new yia(sn1Var, obj);
                return "PendingValue " + obj;
            default:
                e4b e4bVar = (e4b) this.b;
                hv1 hv1Var = (hv1) this.c;
                synchronized (e4bVar.a) {
                    j36 j36VarA = j36.a(as6.c);
                    xp xpVar = new xp(6, new c0(5, hv1Var));
                    mh4 mh4VarJ = pa2.j();
                    j36VarA.getClass();
                    ct0.a(ct0.N(j36VarA, xpVar, mh4VarJ), new d4b(sn1Var, 0, hv1Var), pa2.j());
                }
                return "ProcessCameraProvider-initializeCameraX";
        }
    }

    public /* synthetic */ w48(md8 md8Var, v1d v1dVar, Bundle bundle) {
        this.a = 1;
        this.b = md8Var;
        this.c = bundle;
    }

    public /* synthetic */ w48(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
