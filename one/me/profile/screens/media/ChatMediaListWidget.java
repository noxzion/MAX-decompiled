package one.me.profile.screens.media;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.a24;
import defpackage.bc2;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.du;
import defpackage.e3;
import defpackage.ek9;
import defpackage.eu;
import defpackage.ez3;
import defpackage.fu;
import defpackage.g37;
import defpackage.gf2;
import defpackage.gu;
import defpackage.hc9;
import defpackage.hwf;
import defpackage.i22;
import defpackage.i6b;
import defpackage.ie2;
import defpackage.iu;
import defpackage.j8a;
import defpackage.je6;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.lc3;
import defpackage.le2;
import defpackage.lp;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mib;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nl0;
import defpackage.nl1;
import defpackage.ob7;
import defpackage.oc2;
import defpackage.pc2;
import defpackage.pn1;
import defpackage.qod;
import defpackage.rc2;
import defpackage.rh8;
import defpackage.ru3;
import defpackage.s;
import defpackage.sc2;
import defpackage.sya;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tc2;
import defpackage.tq3;
import defpackage.uc2;
import defpackage.udd;
import defpackage.v40;
import defpackage.vc2;
import defpackage.vi2;
import defpackage.w63;
import defpackage.we2;
import defpackage.wia;
import defpackage.wx3;
import defpackage.x2;
import defpackage.x4a;
import defpackage.xm8;
import defpackage.xs7;
import defpackage.y63;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"Lone/me/profile/screens/media/ChatMediaListWidget;", "Lone/me/sdk/arch/Widget;", "Loc2;", "Ltq3;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "Lie2;", "type", "(JLie2;)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ChatMediaListWidget extends Widget implements oc2, tq3, lc3 {
    public static final /* synthetic */ k77[] w0 = {new hc9(ChatMediaListWidget.class, "contextMenuJob", "getContextMenuJob()Lkotlinx/coroutines/Job;"), m4b.g(m7c.a, ChatMediaListWidget.class, "mediaType", "getMediaType()Lone/me/profile/screens/media/model/ChatMediaType;", 0), new khb(ChatMediaListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), new khb(ChatMediaListWidget.class, "emptyView", "getEmptyView()Lone/me/profile/screens/media/view/ChatMediaEmptyView;", 0)};
    public final t97 X;
    public final n0c Y;
    public final nl0 Z;
    public rh8 a;
    public final e3 b;
    public final jr c;
    public final t97 o;

    public ChatMediaListWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.b = hwf.t();
        this.c = new jr(ie2.class, "media_type");
        this.o = createViewModelLazy(gf2.class, new s(25, new x2(bundle, this, 19)));
        this.X = i6b.a.getAccessor().d(sya.class);
        this.Y = viewBinding(j8a.j0);
        gf2 gf2VarM0 = m0();
        i22 i22VarV = gf2VarM0.v();
        xm8 xm8Var = i22VarV != null ? i22VarV.c : null;
        Long lValueOf = xm8Var != null ? Long.valueOf(xm8Var.getC()) : null;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            vc2 vc2VarX = gf2VarM0.x();
            if (vc2VarX != null) {
                udd.p(vc2VarX.a, "load: time = %d, loadOperation = %s", Long.valueOf(jLongValue), vc2VarX.w0);
                if (jLongValue != 0) {
                    synchronized (vc2VarX.w0) {
                        try {
                            synchronized (vc2VarX.w0) {
                            }
                            if (vc2VarX.w0.b == jLongValue) {
                                udd.R(vc2VarX.a, null, "load: duplicate invocation", Arrays.copyOf(new Object[0], 0));
                            } else {
                                vc2VarX.y0.a();
                                vc2VarX.x0.a();
                                vc2VarX.w0.a();
                                vc2VarX.w0.b = jLongValue;
                                iu iuVar = vc2VarX.w0;
                                w63 w63Var = new w63(new y63(0, new gu(new du(vc2VarX, jLongValue, 1))).k(vc2VarX.c).h(vc2VarX.o), 1, new eu(vc2VarX, 2));
                                pn1 pn1Var = new pn1(new eu(vc2VarX, 3), 0, new fu(vc2VarX, 1));
                                w63Var.i(pn1Var);
                                iuVar.o = pn1Var;
                            }
                        } finally {
                        }
                    }
                }
            }
        }
        this.Z = binding(new nl1(7, this));
    }

    public static final EndlessRecyclerView2 l0(ChatMediaListWidget chatMediaListWidget) {
        chatMediaListWidget.getClass();
        return (EndlessRecyclerView2) chatMediaListWidget.Y.T0(chatMediaListWidget, w0[2]);
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        Object next;
        if (bundle != null) {
            long j = bundle.getLong("selected_message_id");
            long j2 = bundle.getLong("selected_attach_id");
            gf2 gf2VarM0 = m0();
            Iterator it = ((le2) gf2VarM0.S0.getValue()).a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                rh8 rh8Var = (rh8) next;
                if (rh8Var.j() == j && rh8Var.h() == j2) {
                    break;
                }
            }
            rh8 rh8Var2 = (rh8) next;
            if (rh8Var2 == null) {
                return;
            }
            gf2VarM0.C(i, rh8Var2);
        }
    }

    public final gf2 m0() {
        return (gf2) this.o.getValue();
    }

    public final ie2 n0() {
        k77 k77Var = w0[1];
        return (ie2) this.c.a(this);
    }

    public final void o0(rh8 rh8Var) {
        gf2 gf2VarM0 = m0();
        qod qodVarD = xs7.D(gf2VarM0.a, ((n3a) gf2VarM0.w()).b(), ru3.b, new we2(gf2VarM0, rh8Var, null));
        gf2VarM0.H0.o1(gf2VarM0, gf2.V0[0], qodVarD);
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        if (n0() != ie2.b) {
            return;
        }
        v40 v40Var = ((sya) this.X.getValue()).b;
        v40Var.Y = true;
        v40Var.d();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(layoutInflater.getContext(), null, 6);
        endlessRecyclerView2.setId(j8a.j0);
        endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        endlessRecyclerView2.setPager(m0().R0);
        endlessRecyclerView2.setThreshold(20);
        endlessRecyclerView2.setAdapter(new pc2(((x4a) i6b.a.getAccessor().c(x4a.class)).a(), this));
        endlessRecyclerView2.setIgnoreRefreshingFlagsForScrollEvent(true);
        ek9 ek9Var = new ek9();
        ek9Var.g = false;
        endlessRecyclerView2.setItemAnimator(ek9Var);
        endlessRecyclerView2.setOverScrollMode(2);
        k77[] k77VarArr = w0;
        int i = 3;
        k77 k77Var = k77VarArr[3];
        nl0 nl0Var = this.Z;
        endlessRecyclerView2.setEmptyView((bc2) nl0Var.getValue());
        endlessRecyclerView2.setHasFixedSize(true);
        if (rc2.$EnumSwitchMapping$0[n0().ordinal()] == 1) {
            endlessRecyclerView2.getContext();
            endlessRecyclerView2.setLayoutManager(new GridLayoutManager(3));
            endlessRecyclerView2.j(new vi2(i, a24.X(3 * dh4.c().getDisplayMetrics().density), 3));
        } else {
            endlessRecyclerView2.getContext();
            endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
        }
        frameLayout.addView(endlessRecyclerView2);
        k77 k77Var2 = k77VarArr[3];
        frameLayout.addView((bc2) nl0Var.getValue());
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        if (n0() != ie2.b) {
            return;
        }
        v40 v40Var = ((sya) this.X.getValue()).b;
        v40Var.Y = false;
        if (v40Var.X) {
            v40Var.X = false;
            mib mibVar = v40Var.b;
            mibVar.b();
            mibVar.h.remove(v40Var.Z);
        }
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        g37 g37Var = (g37) this.b.T0(this, w0[0]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        this.a = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t0c t0cVar = m0().T0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new sc2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().O0, getViewLifecycleOwner().R(), ob7Var), new tc2(null, this), 5), getViewLifecycleScope());
    }

    public final void p0(rh8 rh8Var, View view) {
        lp.K(view, je6.LONG_PRESS);
        if (this.a == null) {
            k77[] k77VarArr = w0;
            k77 k77Var = k77VarArr[0];
            e3 e3Var = this.b;
            g37 g37Var = (g37) e3Var.T0(this, k77Var);
            if (g37Var == null || !g37Var.isActive()) {
                e3Var.o1(this, k77VarArr[0], xs7.E(getViewLifecycleScope(), null, ru3.b, new uc2(this, rh8Var, view, null), 1));
            }
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        rh8 rh8Var = this.a;
        if (rh8Var != null) {
            this.a = null;
            m0().C(i, rh8Var);
        }
    }

    public ChatMediaListWidget(long j, ie2 ie2Var) {
        this(jjd.j(new wia("chat_id", Long.valueOf(j)), new wia("media_type", ie2Var)));
    }
}
