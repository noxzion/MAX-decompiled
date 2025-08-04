package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.chats.list.ChatsListWidget;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.contactlist.ContactListWidget;
import one.me.login.inputphone.InputPhoneScreen;
import one.me.members.list.MembersListWidget;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;
import one.me.notifications.settings.screens.chat.ChatNotificationsSettingsScreen;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class ka implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ka(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        String str;
        Context context;
        Set set;
        boolean z = false;
        zContains = false;
        boolean zContains = false;
        z = false;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        boolean z3 = false;
        z = false;
        int i = 1;
        jue jueVar = jue.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                ((ma) obj3).e(((aze) ((pg7) obj2)).o, !((Boolean) obj).booleanValue());
                return jueVar;
            case 1:
                zj zjVar = (zj) obj3;
                udd.s(zjVar.w0, "fail to load static image", (Throwable) obj);
                zjVar.e(uj.a);
                ((gye) obj2).c = null;
                return jueVar;
            case 2:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                k77[] k77VarArr = CallOpponentsListWidget.L0;
                CallOpponentsListWidget callOpponentsListWidget = (CallOpponentsListWidget) obj3;
                vd1 vd1Var = new vd1(callOpponentsListWidget, z ? 1 : 0);
                View viewL0 = callOpponentsListWidget.l0();
                vd1Var.invoke(viewL0);
                coordinatorLayout.addView(viewL0);
                LinearLayout linearLayout = new LinearLayout(((LayoutInflater) obj2).getContext());
                k77[] k77VarArr2 = CallOpponentsListWidget.L0;
                k77 k77Var = k77VarArr2[3];
                linearLayout.addView((RecyclerView) callOpponentsListWidget.z0.getValue());
                k77 k77Var2 = k77VarArr2[9];
                linearLayout.addView((ViewStub) callOpponentsListWidget.F0.getValue());
                nt3 nt3Var = new nt3(-1, -1);
                nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                linearLayout.setLayoutParams(nt3Var);
                coordinatorLayout.addView(linearLayout);
                return jueVar;
            case 3:
                o10 o10Var = (o10) obj;
                j10 j10Var = o10Var.a;
                j10 j10Var2 = j10.o;
                ma2 ma2Var = (ma2) obj3;
                Context context2 = ma2Var.a;
                t97 t97Var = ma2Var.f;
                xm8 xm8Var = (xm8) obj2;
                if (j10Var == j10Var2) {
                    Uri uriA = ((r10) ((wz) t97Var.getValue())).a(o10Var);
                    return new LayerDrawable(new Drawable[]{uriA != null ? new gye(context2, ((r10) ((wz) t97Var.getValue())).c(o10Var, ete.T(o10Var, xm8Var)), uriA.toString()) : null, new InsetDrawable((Drawable) ma2Var.r.getValue(), 0.1f)});
                }
                if (j10Var != j10.Y) {
                    Uri uriA2 = ((r10) ((wz) t97Var.getValue())).a(o10Var);
                    return uriA2 != null ? new gye(context2, ((r10) ((wz) t97Var.getValue())).c(o10Var, ete.T(o10Var, xm8Var)), uriA2.toString()) : null;
                }
                i10 i10VarJ = xm8Var.a.j();
                if (i10VarJ != null) {
                    str = i10VarJ.h;
                    if (r1g.p(str)) {
                        str = i10VarJ.b;
                    }
                } else {
                    str = null;
                }
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                gye gyeVar = new gye(context2);
                gyeVar.c(null, str);
                return gyeVar;
            case 4:
                ((u16) obj3).invoke(((CharSequence) obj).toString());
                ((ri2) obj2).F(null);
                return jueVar;
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue < 0) {
                    k77[] k77VarArr3 = ChatNotificationsSettingsScreen.Y;
                    return null;
                }
                g7d g7dVar = ((ChatNotificationsSettingsScreen) obj3).c;
                if (iIntValue >= g7dVar.j() || ((e7d) ((pg7) g7dVar.C(iIntValue))).getItemId() != q7a.f) {
                    return null;
                }
                return d8.u(((EndlessRecyclerView2) obj2).getContext(), r7a.b).toUpperCase(Locale.ROOT);
            case 6:
                ChatsListSearchScreen chatsListSearchScreen = (ChatsListSearchScreen) obj3;
                int iL = chatsListSearchScreen.J0.l(((Integer) obj).intValue());
                EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) obj2;
                if (iL == p2a.m) {
                    return endlessRecyclerView2.getResources().getString(rhc.y0);
                }
                if (iL == p2a.s) {
                    return endlessRecyclerView2.getResources().getString(rhc.A0);
                }
                if (iL == f2a.m) {
                    if (chatsListSearchScreen.B0.j() == 0) {
                        return endlessRecyclerView2.getResources().getString(h2a.x);
                    }
                    return null;
                }
                if (iL == f2a.p) {
                    return endlessRecyclerView2.getResources().getString(rhc.z0);
                }
                if (iL == f2a.r) {
                    return endlessRecyclerView2.getResources().getString(h2a.z);
                }
                return null;
            case 7:
                if (gt2.$EnumSwitchMapping$0[((jba) obj).ordinal()] == 1) {
                    fu2 fu2Var = (fu2) obj3;
                    fu2Var.V0.o1(fu2Var, fu2.Z0[0], taf.n(fu2Var, ((n3a) fu2Var.Y).b(), null, new eu2(fu2Var, ((tf3) obj2).n(), null), 2));
                }
                return jueVar;
            case 8:
                ChatsListWidget chatsListWidget = (ChatsListWidget) obj3;
                if (((Integer) obj).intValue() != chatsListWidget.D0.j() + chatsListWidget.E0.j() || chatsListWidget.F0.j() <= 0) {
                    return null;
                }
                return ((lk3) obj2).b;
            case 9:
                long jLongValue = ((Long) obj).longValue();
                dk3 dk3Var = (dk3) ((cpf) obj2).Y;
                lk3 lk3Var = (lk3) obj3;
                if (lk3Var.z0) {
                    dk3Var.M();
                } else if (lk3Var.Y != null) {
                    dk3Var.e(jLongValue);
                } else {
                    dk3Var.v(jLongValue);
                }
                return jueVar;
            case 10:
                boa boaVar = (boa) obj;
                if (!((Set) obj3).contains(boaVar) && !x87.k0(boaVar).contains(Long.valueOf(((tf3) obj2).o()))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((i26) obj3).invoke(Long.valueOf(((lk3) obj2).a), bool);
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int iIntValue2 = ((Integer) obj).intValue();
                k77[] k77VarArr4 = ContactListWidget.S0;
                ContactListWidget contactListWidget = (ContactListWidget) obj3;
                CharSequence charSequenceM0 = contactListWidget.m0();
                if (charSequenceM0 == null || charSequenceM0.length() == 0) {
                    return null;
                }
                int iL2 = contactListWidget.y0.l(iIntValue2);
                RecyclerView recyclerView = (RecyclerView) obj2;
                if (iL2 == p2a.m) {
                    return recyclerView.getResources().getString(rhc.x0);
                }
                if (iL2 == p2a.p) {
                    return recyclerView.getResources().getString(rhc.z0);
                }
                return null;
            case 13:
                Double d = (Double) obj;
                ih4 ih4Var = (ih4) obj3;
                pe1 pe1Var = ih4Var.z0;
                Collection collectionI = pe1Var.i();
                HashMap map = new HashMap(collectionI.size());
                Iterator it = collectionI.iterator();
                while (it.hasNext()) {
                    map.put(((ke1) it.next()).a, Float.valueOf(d.floatValue()));
                }
                map.put(pe1Var.a.a, Float.valueOf(d.floatValue()));
                zh9 zh9Var = new zh9(map);
                ((ne0) obj2).b(ih4Var.Y, "DirectCallTopology", "send 'virtual' NetworkStatusNotification: " + zh9Var);
                ih4Var.V0.b(zh9Var);
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                cf1 cf1Var = (cf1) obj2;
                ((Boolean) obj).getClass();
                v75 v75Var = (v75) obj3;
                e3 e3Var = v75Var.h;
                k77[] k77VarArr5 = v75.i;
                g37 g37Var = (g37) e3Var.T0(v75Var, k77VarArr5[0]);
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
                v75Var.h.o1(v75Var, k77VarArr5[0], null);
                v75Var.b().c = null;
                try {
                    cf1 cf1Var2 = v75Var.g;
                    WindowManager windowManagerF = (cf1Var2 == null || (context = cf1Var2.getContext()) == null) ? null : ek8.F(context);
                    if (windowManagerF != null) {
                        windowManagerF.removeView(cf1Var);
                    }
                } catch (IllegalArgumentException e) {
                    udd.s("FakePipController", "can't hide call local pip", e);
                }
                v75Var.g = null;
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((i26) obj3).invoke((z96) obj2, bool2);
                return jueVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((sd6) obj3).a.removeCallbacks((Runnable) obj2);
                return jueVar;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr6 = InputPhoneScreen.I0;
                bm3.r((nea) obj3);
                ly6 ly6VarP0 = ((InputPhoneScreen) obj2).p0();
                ly6VarP0.getClass();
                cp7.c.getClass();
                taf.o(ly6VarP0.Y, new a34(":webview/faq"));
                return jueVar;
            case 18:
                ((Long) obj).getClass();
                zi8 zi8Var = (zi8) ((cpf) obj2).Y;
                ei8 ei8Var = (ei8) obj3;
                if (ei8Var.w0) {
                    taf.o(((MembersListWidget) zi8Var).n0().X, jj8.a);
                } else {
                    boolean z4 = ei8Var.x0;
                    long j = ei8Var.a;
                    if (z4) {
                        lj8 lj8VarN0 = ((MembersListWidget) zi8Var).n0();
                        lj8VarN0.getClass();
                        taf.o(lj8VarN0.X, new ij8(j));
                    } else {
                        ((MembersListWidget) zi8Var).n0().t(j, ei8Var.z0);
                    }
                }
                return jueVar;
            case 19:
                Integer num = (Integer) obj;
                num.getClass();
                k77[] k77VarArr7 = MembersListWidget.H0;
                ei8 ei8Var2 = (ei8) ((u16) obj3).invoke(num);
                if (ei8Var2 != null && (set = (Set) ((MembersListWidget) obj2).n0().Z.getValue()) != null && set.contains(Long.valueOf(ei8Var2.a)) && ei8Var2.z0) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 20:
                bh2 bh2Var = (bh2) obj;
                if (bh2Var.a.a != ((lqc) ((cl8) obj3).Y).s() && ((vo8) obj2).o <= bh2Var.c) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 21:
                pg7 pg7Var = (pg7) ((MessageContextMenuBottomSheet) obj3).a1.C(((Integer) obj).intValue());
                if ((pg7Var instanceof di8) && ((di8) pg7Var).x0) {
                    return ((RecyclerView) obj2).getContext().getString(c7a.l0);
                }
                return null;
            case 22:
                ((tc9) obj3).e(((sc9) obj2).b);
                return jueVar;
            case 23:
                Continuation continuation = (Continuation) obj;
                ur9 ur9Var = (ur9) obj3;
                ur9Var.getClass();
                List<pa5> list = (List) obj2;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                for (pa5 pa5Var : list) {
                    arrayList.add(pa5Var.a + "_" + pa5Var.b);
                }
                return r1g.h(ur9Var.a, new tr9(ur9Var, arrayList, i), continuation);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                x4a x4aVar = (x4a) obj3;
                t4a t4aVar = (t4a) x4aVar.e.getValue();
                t4aVar.getClass();
                s4a s4aVar = new s4a();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                q15 q15Var = (q15) obj2;
                Integer numValueOf = Integer.valueOf(q15Var.g);
                duf dufVar = t4aVar.a;
                String str2 = q15Var.a;
                ThreadFactory threadFactoryT = dufVar.t(str2, numValueOf);
                int i2 = q15Var.b;
                int i3 = q15Var.c;
                long j2 = q15Var.d;
                vg5 vg5Var = new vg5(i2, i3, j2, timeUnit, s4aVar, threadFactoryT);
                if (q15Var.e && j2 > 0) {
                    vg5Var.allowCoreThreadTimeOut(true);
                }
                vg5Var.setRejectedExecutionHandler(new xt1(1));
                if (q15Var.f) {
                    vg5Var.prestartAllCoreThreads();
                }
                return x4aVar.i(vg5Var, str2);
            case 25:
                int iIntValue3 = ((Integer) obj).intValue();
                k77[] k77VarArr8 = PickerMembersListWidget.B0;
                f6c adapter = ((EndlessRecyclerView2) obj3).getAdapter();
                PickerMembersListWidget pickerMembersListWidget = (PickerMembersListWidget) obj2;
                gra graVar = pickerMembersListWidget.Y;
                if (adapter != graVar) {
                    graVar = pickerMembersListWidget.Z;
                }
                if (graVar.j() > iIntValue3 && iIntValue3 >= 0) {
                    zContains = ((Set) pickerMembersListWidget.n0().Z.a.getValue()).contains(Long.valueOf(((ira) ((pg7) graVar.C(iIntValue3))).a));
                }
                return Boolean.valueOf(zContains);
            case 26:
                return ((p1b) ((n1b) obj3).b.getValue()).a(null, (vo8) obj2);
            case 27:
                bmc bmcVar = (bmc) obj;
                if (bmcVar instanceof zlc) {
                    qf3 qf3Var = (qf3) obj3;
                    if (qf3Var != null) {
                        qf3Var.accept(((zlc) bmcVar).a);
                    }
                } else {
                    if (!(bmcVar instanceof amc)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ((qf3) obj2).accept(bmcVar);
                }
                return jueVar;
            case 28:
                ((ChatsListSearchScreen) ((yqc) ((tn3) obj3).Y)).n0((nrc) obj2);
                return jueVar;
            default:
                src srcVar = (src) obj3;
                q1b q1bVarH = srcVar.b.h((String) obj);
                return new q1b(udd.G(km4.y0.n(srcVar.a).g(), q1bVarH, udd.z(q1bVarH.a.toString(), ((prc) obj2).c)), q1bVarH.b);
        }
    }
}
