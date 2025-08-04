package one.me.stickersshowcase;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.a24;
import defpackage.aea;
import defpackage.afa;
import defpackage.ck5;
import defpackage.d78;
import defpackage.dh4;
import defpackage.er7;
import defpackage.ez3;
import defpackage.fea;
import defpackage.fr7;
import defpackage.gba;
import defpackage.gea;
import defpackage.hxd;
import defpackage.iea;
import defpackage.jr;
import defpackage.k77;
import defpackage.kbb;
import defpackage.khb;
import defpackage.l9a;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.mv4;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.p36;
import defpackage.s16;
import defpackage.sxd;
import defpackage.sy6;
import defpackage.t61;
import defpackage.t97;
import defpackage.tca;
import defpackage.u1c;
import defpackage.uca;
import defpackage.urd;
import defpackage.vda;
import defpackage.vi2;
import defpackage.wn6;
import defpackage.wr3;
import defpackage.x4a;
import defpackage.xr3;
import defpackage.ypd;
import defpackage.z51;
import defpackage.zv5;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.stickersshowcase.StickersShowcaseScreen;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/stickersshowcase/StickersShowcaseScreen;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "stickers-showcase_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class StickersShowcaseScreen extends Widget {
    public static final /* synthetic */ k77[] z0;
    public final n0c X;
    public final n0c Y;
    public final nl0 Z;
    public final jr a;
    public final t97 b;
    public final t97 c;
    public final er7 o;
    public final nl0 w0;
    public gba x0;
    public final z51 y0;

    static {
        khb khbVar = new khb(StickersShowcaseScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        z0 = new k77[]{khbVar, wn6.e(n7cVar, StickersShowcaseScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.f(StickersShowcaseScreen.class, "setsRecycler", "getSetsRecycler()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0, n7cVar)};
    }

    public StickersShowcaseScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, 0L, "chat_id");
        final int i = 0;
        this.b = createViewModelLazy(sxd.class, new ypd(7, new s16(this) { // from class: jxd
            public final /* synthetic */ StickersShowcaseScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickersShowcaseScreen stickersShowcaseScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = StickersShowcaseScreen.z0;
                        stickersShowcaseScreen.getClass();
                        k77 k77Var = StickersShowcaseScreen.z0[0];
                        long jLongValue = ((Number) stickersShowcaseScreen.a.a(stickersShowcaseScreen)).longValue();
                        hxd hxdVar = hxd.a;
                        return new sxd(jLongValue, (lwd) hxdVar.getAccessor().d(lwd.class).getValue(), (pae) hxdVar.getAccessor().c(pae.class), new qwd(hxdVar.getAccessor().d(lud.class), hxdVar.getAccessor().d(kvd.class), (pae) hxdVar.getAccessor().c(pae.class)), hxdVar.getAccessor().d(l95.class), hxdVar.getAccessor().d(luf.class), hxdVar.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickersShowcaseScreen.z0;
                        a9a a9aVar = new a9a(stickersShowcaseScreen.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        a9aVar.setLayoutParams(layoutParams);
                        a9aVar.setAppearance(s8a.a);
                        a9aVar.setSize(v8a.a);
                        return a9aVar;
                    default:
                        k77[] k77VarArr3 = StickersShowcaseScreen.z0;
                        p4a p4aVar = new p4a(stickersShowcaseScreen.getContext(), null);
                        p4aVar.setIcon(phc.O0);
                        p4aVar.setTitle(new hge(rhc.d));
                        p4aVar.setSubtitle(new hge(rhc.c));
                        return p4aVar;
                }
            }
        }));
        hxd hxdVar = hxd.a;
        this.c = hxdVar.getAccessor().d(fr7.class);
        er7 er7Var = new er7();
        this.o = er7Var;
        this.X = viewBinding(tca.b);
        this.Y = viewBinding(tca.a);
        final int i2 = 1;
        this.Z = binding(new s16(this) { // from class: jxd
            public final /* synthetic */ StickersShowcaseScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickersShowcaseScreen stickersShowcaseScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = StickersShowcaseScreen.z0;
                        stickersShowcaseScreen.getClass();
                        k77 k77Var = StickersShowcaseScreen.z0[0];
                        long jLongValue = ((Number) stickersShowcaseScreen.a.a(stickersShowcaseScreen)).longValue();
                        hxd hxdVar2 = hxd.a;
                        return new sxd(jLongValue, (lwd) hxdVar2.getAccessor().d(lwd.class).getValue(), (pae) hxdVar2.getAccessor().c(pae.class), new qwd(hxdVar2.getAccessor().d(lud.class), hxdVar2.getAccessor().d(kvd.class), (pae) hxdVar2.getAccessor().c(pae.class)), hxdVar2.getAccessor().d(l95.class), hxdVar2.getAccessor().d(luf.class), hxdVar2.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickersShowcaseScreen.z0;
                        a9a a9aVar = new a9a(stickersShowcaseScreen.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        a9aVar.setLayoutParams(layoutParams);
                        a9aVar.setAppearance(s8a.a);
                        a9aVar.setSize(v8a.a);
                        return a9aVar;
                    default:
                        k77[] k77VarArr3 = StickersShowcaseScreen.z0;
                        p4a p4aVar = new p4a(stickersShowcaseScreen.getContext(), null);
                        p4aVar.setIcon(phc.O0);
                        p4aVar.setTitle(new hge(rhc.d));
                        p4aVar.setSubtitle(new hge(rhc.c));
                        return p4aVar;
                }
            }
        });
        final int i3 = 2;
        this.w0 = binding(new s16(this) { // from class: jxd
            public final /* synthetic */ StickersShowcaseScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickersShowcaseScreen stickersShowcaseScreen = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = StickersShowcaseScreen.z0;
                        stickersShowcaseScreen.getClass();
                        k77 k77Var = StickersShowcaseScreen.z0[0];
                        long jLongValue = ((Number) stickersShowcaseScreen.a.a(stickersShowcaseScreen)).longValue();
                        hxd hxdVar2 = hxd.a;
                        return new sxd(jLongValue, (lwd) hxdVar2.getAccessor().d(lwd.class).getValue(), (pae) hxdVar2.getAccessor().c(pae.class), new qwd(hxdVar2.getAccessor().d(lud.class), hxdVar2.getAccessor().d(kvd.class), (pae) hxdVar2.getAccessor().c(pae.class)), hxdVar2.getAccessor().d(l95.class), hxdVar2.getAccessor().d(luf.class), hxdVar2.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickersShowcaseScreen.z0;
                        a9a a9aVar = new a9a(stickersShowcaseScreen.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        a9aVar.setLayoutParams(layoutParams);
                        a9aVar.setAppearance(s8a.a);
                        a9aVar.setSize(v8a.a);
                        return a9aVar;
                    default:
                        k77[] k77VarArr3 = StickersShowcaseScreen.z0;
                        p4a p4aVar = new p4a(stickersShowcaseScreen.getContext(), null);
                        p4aVar.setIcon(phc.O0);
                        p4aVar.setTitle(new hge(rhc.d));
                        p4aVar.setSubtitle(new hge(rhc.c));
                        return p4aVar;
                }
            }
        });
        this.y0 = new z51(((x4a) hxdVar.getAccessor().c(x4a.class)).a(), er7Var, new mv4(24, this));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getB() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    public final EndlessRecyclerView2 l0() {
        return (EndlessRecyclerView2) this.Y.T0(this, z0[2]);
    }

    public final sxd m0() {
        return (sxd) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        ((fr7) this.c.getValue()).a(this.o);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        ((fr7) this.c.getValue()).b(this.o);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        xr3 xr3Var2 = xr3.POP_ENTER;
        t97 t97Var = this.c;
        er7 er7Var = this.o;
        if (xr3Var == xr3Var2 || xr3Var == xr3.PUSH_ENTER) {
            ((fr7) t97Var.getValue()).b(er7Var);
        } else if (xr3Var == xr3.PUSH_EXIT) {
            ((fr7) t97Var.getValue()).a(er7Var);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        urd.B(new d78(3, null, 4), frameLayout);
        nea neaVar = new nea(frameLayout.getContext(), 6);
        neaVar.setId(tca.b);
        neaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        neaVar.setTitle(uca.a);
        neaVar.setForm(fea.a);
        neaVar.setRightActions(new aea(new iea(new zv5(this, 1)), new gea(l9a.y, new u1c(10))));
        neaVar.setLeftActions(new vda(new ljc(8, this)));
        frameLayout.addView(neaVar);
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(frameLayout.getContext(), null, 6);
        endlessRecyclerView2.setId(tca.a);
        endlessRecyclerView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        endlessRecyclerView2.setClipToPadding(false);
        endlessRecyclerView2.setClipChildren(false);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        endlessRecyclerView2.setPadding(iX, endlessRecyclerView2.getPaddingTop(), iX, endlessRecyclerView2.getPaddingBottom());
        frameLayout.addView(endlessRecyclerView2);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.o.b();
        EndlessRecyclerView2 endlessRecyclerView2L0 = l0();
        endlessRecyclerView2L0.setAdapter(null);
        endlessRecyclerView2L0.setPager(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        EndlessRecyclerView2 endlessRecyclerView2L0 = l0();
        nea neaVar = (nea) this.X.T0(this, z0[1]);
        afa.a(neaVar, new p36(neaVar, endlessRecyclerView2L0, this, 24));
        endlessRecyclerView2L0.getContext();
        endlessRecyclerView2L0.setLayoutManager(new LinearLayoutManager());
        endlessRecyclerView2L0.setItemAnimator(null);
        endlessRecyclerView2L0.j(new vi2(a24.X(6 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density), 6));
        endlessRecyclerView2L0.setPager(new t61(this, 10));
        endlessRecyclerView2L0.setIgnoreRefreshingFlagsForScrollEvent(true);
        endlessRecyclerView2L0.setAdapter(this.y0);
        ez3.N(new ck5(m0().A0, new kbb(2, this, StickersShowcaseScreen.class, "handleNewState", "handleNewState(Lone/me/stickersshowcase/model/ShowcaseState;)V", 4, 15), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().x0, new kbb(2, this, StickersShowcaseScreen.class, "handleEvents", "handleEvents(Lone/me/stickersshowcase/ShowcaseEvent;)V", 4, 16), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().y0, new kbb(2, this, StickersShowcaseScreen.class, "handleNavEvents", "handleNavEvents(Lone/me/sdk/arch/event/NavigationEvent;)V", 4, 17), 5), getViewLifecycleScope());
    }
}
