package one.me.calllist.ui.page;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a01;
import defpackage.c3d;
import defpackage.c71;
import defpackage.ck5;
import defpackage.d71;
import defpackage.dbc;
import defpackage.e07;
import defpackage.e71;
import defpackage.ez3;
import defpackage.g71;
import defpackage.grd;
import defpackage.hhd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.kk9;
import defpackage.kme;
import defpackage.lc3;
import defpackage.lk9;
import defpackage.m7c;
import defpackage.nl0;
import defpackage.p4a;
import defpackage.pp1;
import defpackage.q61;
import defpackage.r61;
import defpackage.r7e;
import defpackage.rp1;
import defpackage.s;
import defpackage.s61;
import defpackage.t97;
import defpackage.tq3;
import defpackage.u1;
import defpackage.udd;
import defpackage.w61;
import defpackage.we1;
import defpackage.wg6;
import defpackage.xs7;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\tB\u0007¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"Lone/me/calllist/ui/page/CallHistoryPageScreen;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Llc3;", "<init>", "()V", "Lg71;", "type", "(Lg71;)V", "kk9", "call-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallHistoryPageScreen extends Widget implements tq3, lc3 {
    public final dbc X;
    public final nl0 Y;
    public final r7e Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public kme o;
    public final t97 w0;
    public final jr x0;
    public static final /* synthetic */ k77[] z0 = {new khb(CallHistoryPageScreen.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), c3d.g(m7c.a, CallHistoryPageScreen.class, "typeArg", "getTypeArg()Ljava/lang/String;")};
    public static final kk9 y0 = new kk9();
    public static final int A0 = 1;

    public CallHistoryPageScreen() {
        super(null, 0, 3, null);
        this.a = m40getSharedViewModelcp94BC8("call_history_scope_id", e71.class, null);
        this.b = createViewModelLazy(w61.class, new s(9, new q61(this, 0)));
        this.c = ez3.O(3, new q61(this, 1));
        this.X = new dbc(new q61(this, 2));
        this.Y = binding(new q61(this, 3));
        this.Z = new r7e(new q61(this, 4));
        this.w0 = ez3.O(3, new a01(9));
        this.x0 = new jr(String.class, "type_arg");
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        ((we1) this.c.getValue()).g(i);
    }

    public final g71 l0() {
        Object next;
        lk9 lk9Var = g71.b;
        k77 k77Var = z0[1];
        String str = (String) this.x0.a(this);
        lk9Var.getClass();
        Iterator it = g71.Y.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (hhd.f(((g71) next).name(), str)) {
                break;
            }
        }
        g71 g71Var = (g71) next;
        return g71Var == null ? g71.c : g71Var;
    }

    public final EndlessRecyclerView2 m0() {
        k77 k77Var = z0[0];
        return (EndlessRecyclerView2) this.Y.getValue();
    }

    public final e71 n0() {
        return (e71) this.a.getValue();
    }

    public final w61 o0() {
        return (w61) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        w61 w61VarO0 = o0();
        udd.q("CallHistoryPageViewModel", "unregister load history callbacks for type=" + w61VarO0.b);
        rp1 rp1Var = w61VarO0.X;
        rp1Var.getClass();
        rp1Var.D0.b(new pp1(rp1Var, 4));
        rp1Var.Y.remove(w61VarO0);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        o0().s();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        p4a p4aVar = (p4a) this.X.getValue();
        if (p4aVar != null) {
            frameLayout.addView(p4aVar, -1, -1);
        }
        frameLayout.addView(m0(), -1, -1);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.X.b();
        kme kmeVar = this.o;
        if (kmeVar != null) {
            kmeVar.B(m0());
        }
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        o0().C0 = null;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ((we1) this.c.getValue()).b(i, strArr, iArr);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        e07.B(new ck5(o0().z0, new r61(this, null), 5), getViewLifecycleScope());
        lk9 lk9Var = g71.b;
        g71 g71Var = o0().b;
        lk9Var.getClass();
        if (g71Var == g71.c) {
            e07.B(new ck5(o0().B0, new s61(this, null), 5), getViewLifecycleScope());
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        long jLongValue;
        wg6 wg6VarQ;
        Object value;
        Map map;
        Long l = o0().C0;
        if (l == null || (wg6VarQ = o0().q((jLongValue = l.longValue()))) == null) {
            return;
        }
        if (i != A0) {
            if (i == 0) {
                e71 e71VarN0 = n0();
                List listSingletonList = Collections.singletonList(wg6VarQ);
                e71VarN0.getClass();
                xs7.E(e71VarN0.a, null, null, new d71(e71VarN0, listSingletonList, null), 3);
                return;
            }
            return;
        }
        grd grdVar = n0().Z;
        do {
            value = grdVar.getValue();
            c71 c71Var = (c71) value;
            map = c71Var.b;
            c71Var.getClass();
        } while (!grdVar.b(value, new c71(map, true)));
        n0().q(jLongValue, wg6VarQ);
    }

    public CallHistoryPageScreen(g71 g71Var) {
        this();
        String strName = g71Var.name();
        k77 k77Var = z0[1];
        this.x0.b(this, strName);
    }
}
