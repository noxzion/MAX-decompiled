package one.me.stickerssearch;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import defpackage.a24;
import defpackage.afa;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.cwd;
import defpackage.d78;
import defpackage.dh4;
import defpackage.er7;
import defpackage.ez3;
import defpackage.fr7;
import defpackage.gp0;
import defpackage.i87;
import defpackage.ix0;
import defpackage.jr;
import defpackage.k77;
import defpackage.kbb;
import defpackage.khb;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.oca;
import defpackage.pc7;
import defpackage.pca;
import defpackage.q36;
import defpackage.qvd;
import defpackage.raa;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t61;
import defpackage.t97;
import defpackage.tvd;
import defpackage.u5g;
import defpackage.urd;
import defpackage.wn6;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xr3;
import defpackage.ypd;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.stickerssearch.StickersSearchScreen;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/stickerssearch/StickersSearchScreen;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "stickers-search_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class StickersSearchScreen extends Widget {
    public static final /* synthetic */ k77[] y0;
    public final n0c X;
    public final n0c Y;
    public final nl0 Z;
    public final jr a;
    public final t97 b;
    public final t97 c;
    public final er7 o;
    public final nl0 w0;
    public final cpf x0;

    static {
        khb khbVar = new khb(StickersSearchScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        y0 = new k77[]{khbVar, wn6.e(n7cVar, StickersSearchScreen.class, "stickersRecycler", "getStickersRecycler()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), wn6.f(StickersSearchScreen.class, "searchView", "getSearchView()Lone/me/sdk/uikit/common/search/OneMeSearchView;", 0, n7cVar)};
    }

    public StickersSearchScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, "chat_id");
        final int i = 0;
        this.b = createViewModelLazy(cwd.class, new ypd(5, new s16(this) { // from class: svd
            public final /* synthetic */ StickersSearchScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickersSearchScreen stickersSearchScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = StickersSearchScreen.y0;
                        stickersSearchScreen.getClass();
                        k77 k77Var = StickersSearchScreen.y0[0];
                        long jLongValue = ((Number) stickersSearchScreen.a.a(stickersSearchScreen)).longValue();
                        qvd qvdVar = qvd.a;
                        return new cwd(jLongValue, qvdVar.getAccessor().d(kvd.class), new wed(qvdVar.getAccessor().d(zsd.class), qvdVar.getAccessor().d(lwd.class)), qvdVar.getAccessor().d(luf.class), qvdVar.getAccessor().d(jb5.class), (pae) qvdVar.getAccessor().c(pae.class));
                    case 1:
                        k77[] k77VarArr2 = StickersSearchScreen.y0;
                        a9a a9aVar = new a9a(stickersSearchScreen.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        a9aVar.setLayoutParams(layoutParams);
                        a9aVar.setAppearance(s8a.a);
                        a9aVar.setSize(u8a.a);
                        return a9aVar;
                    default:
                        k77[] k77VarArr3 = StickersSearchScreen.y0;
                        p4a p4aVar = new p4a(stickersSearchScreen.getContext(), null);
                        p4aVar.setIcon(phc.O0);
                        p4aVar.setTitle(new hge(rhc.d));
                        p4aVar.setSubtitle(new hge(rhc.c));
                        return p4aVar;
                }
            }
        }));
        qvd qvdVar = qvd.a;
        this.c = qvdVar.getAccessor().d(fr7.class);
        this.o = new er7();
        this.X = viewBinding(oca.a);
        this.Y = viewBinding(oca.b);
        final int i2 = 1;
        this.Z = binding(new s16(this) { // from class: svd
            public final /* synthetic */ StickersSearchScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickersSearchScreen stickersSearchScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = StickersSearchScreen.y0;
                        stickersSearchScreen.getClass();
                        k77 k77Var = StickersSearchScreen.y0[0];
                        long jLongValue = ((Number) stickersSearchScreen.a.a(stickersSearchScreen)).longValue();
                        qvd qvdVar2 = qvd.a;
                        return new cwd(jLongValue, qvdVar2.getAccessor().d(kvd.class), new wed(qvdVar2.getAccessor().d(zsd.class), qvdVar2.getAccessor().d(lwd.class)), qvdVar2.getAccessor().d(luf.class), qvdVar2.getAccessor().d(jb5.class), (pae) qvdVar2.getAccessor().c(pae.class));
                    case 1:
                        k77[] k77VarArr2 = StickersSearchScreen.y0;
                        a9a a9aVar = new a9a(stickersSearchScreen.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        a9aVar.setLayoutParams(layoutParams);
                        a9aVar.setAppearance(s8a.a);
                        a9aVar.setSize(u8a.a);
                        return a9aVar;
                    default:
                        k77[] k77VarArr3 = StickersSearchScreen.y0;
                        p4a p4aVar = new p4a(stickersSearchScreen.getContext(), null);
                        p4aVar.setIcon(phc.O0);
                        p4aVar.setTitle(new hge(rhc.d));
                        p4aVar.setSubtitle(new hge(rhc.c));
                        return p4aVar;
                }
            }
        });
        final int i3 = 2;
        this.w0 = binding(new s16(this) { // from class: svd
            public final /* synthetic */ StickersSearchScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickersSearchScreen stickersSearchScreen = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = StickersSearchScreen.y0;
                        stickersSearchScreen.getClass();
                        k77 k77Var = StickersSearchScreen.y0[0];
                        long jLongValue = ((Number) stickersSearchScreen.a.a(stickersSearchScreen)).longValue();
                        qvd qvdVar2 = qvd.a;
                        return new cwd(jLongValue, qvdVar2.getAccessor().d(kvd.class), new wed(qvdVar2.getAccessor().d(zsd.class), qvdVar2.getAccessor().d(lwd.class)), qvdVar2.getAccessor().d(luf.class), qvdVar2.getAccessor().d(jb5.class), (pae) qvdVar2.getAccessor().c(pae.class));
                    case 1:
                        k77[] k77VarArr2 = StickersSearchScreen.y0;
                        a9a a9aVar = new a9a(stickersSearchScreen.getContext());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        a9aVar.setLayoutParams(layoutParams);
                        a9aVar.setAppearance(s8a.a);
                        a9aVar.setSize(u8a.a);
                        return a9aVar;
                    default:
                        k77[] k77VarArr3 = StickersSearchScreen.y0;
                        p4a p4aVar = new p4a(stickersSearchScreen.getContext(), null);
                        p4aVar.setIcon(phc.O0);
                        p4aVar.setTitle(new hge(rhc.d));
                        p4aVar.setSubtitle(new hge(rhc.c));
                        return p4aVar;
                }
            }
        });
        this.x0 = new cpf(((x4a) qvdVar.getAccessor().c(x4a.class)).a(), new u5g(28, this));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getB() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    public final EndlessRecyclerView2 l0() {
        return (EndlessRecyclerView2) this.X.T0(this, y0[1]);
    }

    public final cwd m0() {
        return (cwd) this.b.getValue();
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
        urd.B(new d78(3, null, 3), frameLayout);
        raa raaVar = new raa(frameLayout.getContext());
        raaVar.setId(oca.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        float f = 12;
        layoutParams.rightMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        raaVar.setLayoutParams(layoutParams);
        raaVar.setSearchHint(raaVar.getContext().getString(pca.a));
        raaVar.c(true);
        raaVar.setListener(new tvd(this));
        frameLayout.addView(raaVar);
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(frameLayout.getContext(), null, 6);
        endlessRecyclerView2.setId(oca.a);
        endlessRecyclerView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        endlessRecyclerView2.setClipToPadding(false);
        endlessRecyclerView2.setClipChildren(false);
        int iX = a24.X(f * dh4.c().getDisplayMetrics().density);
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
        raa raaVar = (raa) this.Y.T0(this, y0[2]);
        afa.a(raaVar, new q36(raaVar, endlessRecyclerView2L0, this, 21));
        int iT = gp0.t(endlessRecyclerView2L0.getContext());
        endlessRecyclerView2L0.getContext();
        endlessRecyclerView2L0.setLayoutManager(new GridLayoutManager(iT));
        endlessRecyclerView2L0.setItemAnimator(null);
        endlessRecyclerView2L0.j(new ix0(iT, a24.X(4 * dh4.c().getDisplayMetrics().density), 7));
        endlessRecyclerView2L0.k(new i87(4, this));
        endlessRecyclerView2L0.setPager(new t61(this, 9));
        endlessRecyclerView2L0.setIgnoreRefreshingFlagsForScrollEvent(true);
        endlessRecyclerView2L0.setAdapter(this.x0);
        t0c t0cVar = m0().w0;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, pc7VarR, ob7Var), new kbb(2, this, StickersSearchScreen.class, "handleNewState", "handleNewState(Lone/me/stickerssearch/model/SearchState;)V", 4, 10), 5), getLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().x0, this.lifecycleOwner.R(), ob7Var), new kbb(2, this, StickersSearchScreen.class, "handleNavEvents", "handleNavEvents(Lone/me/sdk/arch/event/NavigationEvent;)V", 4, 11), 5), getLifecycleScope());
    }
}
