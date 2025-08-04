package one.me.main;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.az1;
import defpackage.bs7;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.fn6;
import defpackage.fs7;
import defpackage.gs7;
import defpackage.gz3;
import defpackage.hcd;
import defpackage.hhd;
import defpackage.hs7;
import defpackage.icd;
import defpackage.is7;
import defpackage.j06;
import defpackage.j0a;
import defpackage.jj7;
import defpackage.js;
import defpackage.js5;
import defpackage.k0a;
import defpackage.k26;
import defpackage.k34;
import defpackage.k6a;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.l0a;
import defpackage.ls7;
import defpackage.m0a;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.n0a;
import defpackage.n0c;
import defpackage.o63;
import defpackage.qr3;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.sgc;
import defpackage.sp0;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tn7;
import defpackage.udd;
import defpackage.up0;
import defpackage.vgc;
import defpackage.vz0;
import defpackage.wqb;
import defpackage.x87;
import defpackage.xv5;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.calllist.ui.CallHistoryScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.contactlist.ContactListWidget;
import one.me.sdk.arch.Widget;
import one.me.settings.SettingsListScreen;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\b¨\u0006\u000b"}, d2 = {"Lone/me/main/MainScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "", "route", "Landroid/os/Bundle;", "routeArgs", "(Ljava/lang/String;Landroid/os/Bundle;)V", "fs7", "j06", "main-screen_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class MainScreen extends Widget {
    public final n0c X;
    public final String Y;
    public final t97 a;
    public final jj7 b;
    public final LinkedHashMap c;
    public final n0c o;
    public static final /* synthetic */ k77[] w0 = {new khb(MainScreen.class, "rootView", "getRootView()Landroid/widget/FrameLayout;", 0), m4b.g(m7c.a, MainScreen.class, "bottomBarView", "getBottomBarView()Lone/me/common/bottombar/OneMeBottomBarView;", 0)};
    public static final j06 Z = new j06();
    public static final hcd x0 = icd.b(0, 1, 0, 4);

    public MainScreen() {
        super(null, 0, 3, null);
        this.a = createViewModelLazy(ls7.class, new js5(13, new gz3(28, this)));
        this.b = new jj7(new vz0(0, this, MainScreen.class, "getCurrentScreen", "getCurrentScreen()Lone/me/sdk/statistics/screen/Screen;", 0, 27), new vz0(0, this, MainScreen.class, "getCurrentParams", "getCurrentParams()Lone/me/sdk/statistics/params/Params;", 0, 28), 4);
        this.c = new LinkedHashMap();
        this.o = viewBinding(k6a.h);
        this.X = viewBinding(k6a.a);
        this.Y = MainScreen.class.getName();
        setRetainViewMode(qr3.b);
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.b;
    }

    public final void l0(m0a m0aVar) {
        mnc mncVar;
        rr3 chatsTabWidget;
        rr3 rr3Var;
        LinkedHashMap linkedHashMap = this.c;
        Object obj = linkedHashMap.get(m0aVar);
        Object obj2 = obj;
        if (obj == null) {
            az1 az1VarB = x87.b(getContext());
            az1VarB.setId(m0aVar.c);
            linkedHashMap.put(m0aVar, az1VarB);
            obj2 = az1VarB;
        }
        ViewGroup viewGroup = (ViewGroup) obj2;
        ((FrameLayout) this.o.T0(this, w0[0])).addView(viewGroup, 0, new FrameLayout.LayoutParams(-1, -1));
        String str = m0aVar.d;
        Bundle bundle = null;
        boolean z = false;
        if (str.length() <= 0) {
            str = null;
        }
        sgc childRouter = getChildRouter(viewGroup, str);
        int i = 1;
        childRouter.e = 1;
        if (!childRouter.n()) {
            bs7.b.getClass();
            String strA = k34.a(bs7.c.a);
            String str2 = m0aVar.d;
            if (hhd.f(str2, strA)) {
                rr3 contactListWidget = new ContactListWidget(bundle, i, z ? 1 : 0);
                mncVar = mnc.CONTACTS_TAB;
                rr3Var = contactListWidget;
            } else if (hhd.f(str2, k34.a(bs7.d.a))) {
                rr3 callHistoryScreen = new CallHistoryScreen();
                mncVar = mnc.CALL_HISTORY_TAB;
                rr3Var = callHistoryScreen;
            } else if (hhd.f(str2, k34.a(bs7.e.a))) {
                chatsTabWidget = new ChatsTabWidget(getArgs().getString("folder_id"));
                mncVar = mnc.CHATS_LIST_TAB;
                chatsTabWidget.addLifecycleListener(new o63(3, mncVar));
                chatsTabWidget.setRetainViewMode(qr3.b);
                vgc vgcVar = new vgc(chatsTabWidget, null, null, null, false, -1);
                vgcVar.d(str);
                childRouter.R(vgcVar);
            } else {
                if (!hhd.f(str2, k34.a(bs7.f.a))) {
                    throw new IllegalStateException(("invalid screen! " + str2).toString());
                }
                rr3 settingsListScreen = new SettingsListScreen();
                mncVar = mnc.SETTINGS_TAB;
                rr3Var = settingsListScreen;
            }
            chatsTabWidget = rr3Var;
            chatsTabWidget.addLifecycleListener(new o63(3, mncVar));
            chatsTabWidget.setRetainViewMode(qr3.b);
            vgc vgcVar2 = new vgc(chatsTabWidget, null, null, null, false, -1);
            vgcVar2.d(str);
            childRouter.R(vgcVar2);
        }
        childRouter.I();
    }

    public final void m0(m0a m0aVar) {
        ViewGroup viewGroup = (ViewGroup) this.c.get(m0aVar);
        if (viewGroup == null) {
            return;
        }
        sgc childRouter = getChildRouter(viewGroup, m0aVar.d, false);
        if (childRouter != null) {
            childRouter.F();
        }
        ((FrameLayout) this.o.T0(this, w0[0])).removeView(viewGroup);
    }

    public final n0a n0() {
        return (n0a) this.X.T0(this, w0[1]);
    }

    public final sgc o0() {
        m0a m0aVar = q0().o;
        ViewGroup viewGroup = (ViewGroup) this.c.get(m0aVar);
        if (viewGroup == null) {
            return null;
        }
        return getChildRouter(viewGroup, m0aVar.d);
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        x0.g(Boolean.TRUE);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        fs7 fs7Var = new fs7(this, getContext());
        fs7Var.setId(k6a.h);
        fs7Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        n0a n0aVar = new n0a(fs7Var.getContext());
        n0aVar.setId(k6a.a);
        n0aVar.setElevation(dh4.c().getDisplayMetrics().density * 8.0f);
        js.u(n0aVar.getContext().getApplicationContext());
        n0aVar.setBlurEnabled(Boolean.FALSE);
        ek8.g(n0aVar, new sy6(0, new up0(3, 1, false), 1), null);
        km4 km4VarN = km4.y0.n(fs7Var.getContext());
        ez3.N(new ck5((t0c) km4VarN.x0, new gs7(this, fs7Var, km4VarN, null), 5), getViewLifecycleScope());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        fs7Var.addView(n0aVar, layoutParams);
        return fs7Var;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        LinkedHashMap linkedHashMap = this.c;
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            m0((m0a) it.next());
        }
        linkedHashMap.clear();
    }

    @Override // defpackage.rr3
    public final void onRestoreInstanceState(Bundle bundle) {
        Object next;
        String string = bundle.getString("main:selected_tag");
        if (string == null) {
            return;
        }
        ls7 ls7VarQ0 = q0();
        Iterator it = ls7VarQ0.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (hhd.f(((m0a) next).d, string)) {
                    break;
                }
            }
        }
        m0a m0aVar = (m0a) next;
        if (m0aVar == null) {
            return;
        }
        ls7VarQ0.o = m0aVar;
    }

    @Override // defpackage.rr3
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putString("main:selected_tag", q0().o.d);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onUpdateArgs(Bundle bundle, Bundle bundle2) {
        super.onUpdateArgs(bundle, bundle2);
        m0a m0aVar = q0().o;
        sgc sgcVarO0 = o0();
        rr3 rr3VarG = sgcVarO0 != null ? sgcVarO0.g(m0aVar.d) : null;
        Widget widget = rr3VarG instanceof Widget ? (Widget) rr3VarG : null;
        if (widget != null) {
            widget.onUpdateArgs(bundle, bundle2);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        for (m0a m0aVar : q0().c) {
            n0a n0aVarN0 = n0();
            boolean zF = hhd.f(m0aVar, q0().o);
            xv5 xv5Var = new xv5(this, 9, m0aVar);
            sp0 sp0Var = new sp0(n0aVarN0.getContext(), null);
            sp0Var.setId(m0aVar.e);
            hhd.P(wqb.tag_tab_item, sp0Var, m0aVar);
            sp0Var.setText(m0aVar.a);
            l0a l0aVar = m0aVar.b;
            if (l0aVar instanceof j0a) {
                j0a j0aVar = (j0a) l0aVar;
                sp0Var.L0.setImageDrawable((Drawable) j0aVar.a.invoke(sp0Var.getContext()));
                k26 k26Var = j0aVar.b;
                if (k26Var == null) {
                    k26Var = sp0Var.O0;
                }
                sp0Var.P0 = k26Var;
                sp0Var.w();
            } else {
                if (!(l0aVar instanceof k0a)) {
                    throw new NoWhenBranchMatchedException();
                }
                sp0Var.setIcon(((k0a) l0aVar).a);
            }
            sp0Var.setSelected(zF);
            a24.Z(sp0Var, 300L, xv5Var);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
            layoutParams.weight = 1.0f;
            float f = 4;
            layoutParams.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
            layoutParams.rightMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
            n0aVarN0.addView(sp0Var, layoutParams);
            n0aVarN0.setWeightSum(n0aVarN0.getChildCount());
        }
        ez3.N(new ck5(q0().Y, new hs7(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(q0().w0, new is7(this, null), 5), getViewLifecycleScope());
        l0(q0().o);
    }

    public final mnc p0() {
        int i = q0().o.c;
        return i == k6a.g ? mnc.CONTACTS_TAB : i == k6a.c ? mnc.CALL_HISTORY_TAB : i == k6a.j ? mnc.SETTINGS_TAB : mnc.CHATS_LIST_TAB;
    }

    public final ls7 q0() {
        return (ls7) this.a.getValue();
    }

    public final void r0(m0a m0aVar) {
        String str = this.Y;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "handleClick, selected item=" + m0aVar, null);
        }
        if (hhd.f(q0().o, m0aVar)) {
            return;
        }
        m0(q0().o);
        q0().o = m0aVar;
        n0a n0aVarN0 = n0();
        n0aVarN0.getClass();
        int i = 0;
        while (i < n0aVarN0.getChildCount()) {
            int i2 = i + 1;
            View childAt = n0aVarN0.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ((sp0) childAt).setSelected(hhd.E(childAt, wqb.tag_tab_item) == m0aVar);
            i = i2;
        }
        l0(m0aVar);
        this.b.l();
    }

    public MainScreen(String str, Bundle bundle) {
        this();
        getArgs().putString("main:arg:deep_link", str);
        getArgs().putAll(bundle);
    }
}
