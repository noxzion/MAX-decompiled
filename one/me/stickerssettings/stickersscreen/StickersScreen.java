package one.me.stickerssettings.stickersscreen;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.afa;
import defpackage.ayd;
import defpackage.c9;
import defpackage.ca9;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.dh4;
import defpackage.e3;
import defpackage.er7;
import defpackage.ez3;
import defpackage.fea;
import defpackage.fr7;
import defpackage.gf6;
import defpackage.gp0;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hp0;
import defpackage.i87;
import defpackage.ik5;
import defpackage.ix0;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.kc3;
import defpackage.khb;
import defpackage.kyd;
import defpackage.l05;
import defpackage.lc3;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.mvd;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n6d;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.nvd;
import defpackage.ob7;
import defpackage.ovd;
import defpackage.p23;
import defpackage.p6d;
import defpackage.pae;
import defpackage.phc;
import defpackage.pvd;
import defpackage.q36;
import defpackage.q99;
import defpackage.qod;
import defpackage.rca;
import defpackage.ru3;
import defpackage.s16;
import defpackage.sca;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t7b;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.u1;
import defpackage.urd;
import defpackage.uwd;
import defpackage.vda;
import defpackage.w99;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.wxd;
import defpackage.x4a;
import defpackage.x54;
import defpackage.xr3;
import defpackage.xs7;
import defpackage.xxd;
import defpackage.ypd;
import defpackage.yxd;
import defpackage.zxd;
import java.util.Iterator;
import kotlin.Metadata;
import kotlinx.coroutines.internal.ContextScope;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.stickerssettings.stickersscreen.StickersScreen;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lone/me/stickerssettings/stickersscreen/StickersScreen;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Lmvd;", "mode", "", "setId", "(Lmvd;J)V", "stickers-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class StickersScreen extends Widget implements tq3, lc3 {
    public static final /* synthetic */ k77[] z0;
    public final n0c X;
    public final nl0 Y;
    public final nl0 Z;
    public final mvd a;
    public final jr b;
    public final t97 c;
    public final n0c o;
    public final t97 w0;
    public final er7 x0;
    public final cpf y0;

    static {
        khb khbVar = new khb(StickersScreen.class, "stickersSetId", "getStickersSetId()J", 0);
        n7c n7cVar = m7c.a;
        z0 = new k77[]{khbVar, wn6.e(n7cVar, StickersScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.f(StickersScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0, n7cVar)};
    }

    public StickersScreen(mvd mvdVar, long j) {
        this(jjd.j(new wia("mode", mvdVar.a), new wia("set_id", Long.valueOf(j))));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getA() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        kyd kydVarN0 = n0();
        kydVarN0.getClass();
        int i2 = rca.e;
        ru3 ru3Var = ru3.b;
        e3 e3Var = kydVarN0.y0;
        ContextScope contextScope = kydVarN0.a;
        pae paeVar = kydVarN0.X;
        if (i == i2) {
            e3Var.o1(kydVarN0, kyd.G0[0], xs7.D(contextScope, ((n3a) paeVar).b(), ru3Var, new yxd(kydVarN0, null)));
            return;
        }
        if (i == rca.d) {
            e3Var.o1(kydVarN0, kyd.G0[0], xs7.D(contextScope, ((n3a) paeVar).b(), ru3Var, new xxd(kydVarN0, null)));
            return;
        }
        int i3 = rca.c;
        k77[] k77VarArr = kyd.G0;
        if (i == i3) {
            qod qodVarD = xs7.D(contextScope, ((n3a) paeVar).b(), ru3Var, new ayd(kydVarN0, ((q99) kydVarN0.r().e.a.getValue()).b, null));
            kydVarN0.z0.o1(kydVarN0, k77VarArr[1], qodVarD);
            kydVarN0.r().a();
            return;
        }
        if (i == rca.b) {
            qod qodVarD2 = xs7.D(contextScope, ((n3a) paeVar).b(), ru3Var, new zxd(kydVarN0, kydVarN0.c, null));
            kydVarN0.A0.o1(kydVarN0, k77VarArr[2], qodVarD2);
        }
    }

    public final RecyclerView l0() {
        return (RecyclerView) this.X.T0(this, z0[2]);
    }

    public final nea m0() {
        return (nea) this.o.T0(this, z0[1]);
    }

    public final kyd n0() {
        return (kyd) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        ((fr7) this.w0.getValue()).a(this.x0);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        ((fr7) this.w0.getValue()).b(this.x0);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        xr3 xr3Var2 = xr3.POP_ENTER;
        t97 t97Var = this.w0;
        er7 er7Var = this.x0;
        if (xr3Var == xr3Var2 || xr3Var == xr3.PUSH_ENTER) {
            ((fr7) t97Var.getValue()).b(er7Var);
        } else if (xr3Var == xr3.PUSH_EXIT) {
            ((fr7) t97Var.getValue()).a(er7Var);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        RecyclerView recyclerView = new RecyclerView(frameLayout.getContext(), null);
        recyclerView.setId(rca.f);
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 48));
        float f = 12;
        recyclerView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        recyclerView.setAdapter(this.y0);
        int iT = gp0.t(recyclerView.getContext());
        recyclerView.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(iT));
        recyclerView.j(new ix0(iT, a24.X(4 * dh4.c().getDisplayMetrics().density), 7));
        recyclerView.k(new i87(3, this));
        frameLayout.addView(recyclerView);
        nea neaVar = new nea(frameLayout.getContext(), 6);
        neaVar.setId(rca.x);
        neaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 48));
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(7, this)));
        urd.B(new t7b(3, null, 1), neaVar);
        frameLayout.addView(neaVar);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.x0.b();
        l0().setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nea neaVarM0 = m0();
        afa.a(neaVarM0, new q36(neaVarM0, 20, this));
        t0c t0cVar = n0().C0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new nvd(null, this, view), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(n0().D0, 2), getViewLifecycleOwner().R(), ob7Var), new ovd(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(n0().E0, getViewLifecycleOwner().R(), ob7Var), new pvd(null, this), 5), getViewLifecycleScope());
        RecyclerView recyclerViewL0 = l0();
        w99 w99VarR = n0().r();
        ca9 ca9Var = new ca9(recyclerViewL0, this.y0, w99VarR, m0());
        ez3.N(new ck5(w99VarR.e, new hp0(2, ca9Var, ca9.class, "handleNewSelectedMessages", "handleNewSelectedMessages(Lone/me/stickerssettings/stickersscreen/multiselection/MultiSelectionLogic$Data;)V", 4, 22), 5), getViewLifecycleScope());
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        kyd kydVarN0 = n0();
        kydVarN0.getClass();
        if (i == rca.u) {
            kydVarN0.r().d.m(null, new q99(true, 6));
            return;
        }
        int i2 = rca.w;
        l05 l05Var = kydVarN0.E0;
        if (i == i2) {
            taf.o(l05Var, new n6d(new hge(sca.B), new hge(sca.A), p23.B(new kc3(rca.e, new hge(sca.D), 1, false), new kc3(rca.a, new hge(sca.i), 2, false))));
            return;
        }
        if (i == rca.t) {
            taf.o(l05Var, new n6d(new hge(sca.w), new hge(sca.v), p23.B(new kc3(rca.d, new hge(sca.D), 1, false), new kc3(rca.a, new hge(sca.i), 2, false))));
            return;
        }
        if (i != rca.i) {
            if (i == rca.j) {
                taf.o(l05Var, new n6d(new hge(sca.k), new hge(sca.j), p23.B(new kc3(rca.b, new hge(sca.h), 1, false), new kc3(rca.a, new hge(sca.i), 2, false))));
                return;
            }
            return;
        }
        wxd wxdVar = (wxd) kydVarN0.D0.a.getValue();
        String str = wxdVar != null ? wxdVar.c : null;
        if (str == null || str.length() == 0) {
            return;
        }
        hhd.q(kydVarN0.o, str);
        p6d p6dVar = hhd.y() ? new p6d(phc.u, new hge(sca.g)) : null;
        if (p6dVar != null) {
            taf.o(l05Var, p6dVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickersScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        Object obj = null;
        gf6 gf6Var = mvd.b;
        String string = bundle.getString("mode");
        if (string != null) {
            gf6Var.getClass();
            Iterator it = mvd.Z.iterator();
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    break;
                }
                Object next = u1Var.next();
                if (hhd.f(((mvd) next).a, string)) {
                    obj = next;
                    break;
                }
            }
            if (obj != null) {
                this.a = (mvd) obj;
                this.b = new jr(Long.class, -1L, "set_id");
                final int i = 0;
                this.c = createViewModelLazy(kyd.class, new ypd(4, new s16(this) { // from class: lvd
                    public final /* synthetic */ StickersScreen b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        StickersScreen stickersScreen = this.b;
                        switch (i) {
                            case 0:
                                k77[] k77VarArr = StickersScreen.z0;
                                k77 k77Var = StickersScreen.z0[0];
                                long jLongValue = ((Number) stickersScreen.b.a(stickersScreen)).longValue();
                                uwd uwdVar = uwd.a;
                                return new kyd(stickersScreen.a, jLongValue, (Context) uwdVar.getAccessor().c(Context.class), (pae) uwdVar.getAccessor().c(pae.class), uwdVar.getAccessor().d(zsd.class), uwdVar.getAccessor().d(v2c.class), uwdVar.getAccessor().d(fa5.class), uwdVar.getAccessor().d(l95.class), uwdVar.getAccessor().d(lud.class), uwdVar.getAccessor().d(jb5.class));
                            case 1:
                                k77[] k77VarArr2 = StickersScreen.z0;
                                return new avd(stickersScreen.getContext());
                            default:
                                k77[] k77VarArr3 = StickersScreen.z0;
                                OneMeButton oneMeButton = new OneMeButton(stickersScreen.getContext(), null);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                                int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                                layoutParams.leftMargin = iX;
                                layoutParams.rightMargin = iX;
                                layoutParams.topMargin = iX;
                                layoutParams.bottomMargin = iX;
                                oneMeButton.setLayoutParams(layoutParams);
                                oneMeButton.setSize(v0a.c);
                                oneMeButton.setMode(u0a.b);
                                oneMeButton.setAppearance(s0a.c);
                                oneMeButton.setText(sca.n);
                                a24.Z(oneMeButton, 300L, new wfc(7, stickersScreen));
                                return oneMeButton;
                        }
                    }
                }));
                this.o = viewBinding(rca.x);
                this.X = viewBinding(rca.f);
                final int i2 = 1;
                this.Y = binding(new s16(this) { // from class: lvd
                    public final /* synthetic */ StickersScreen b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        StickersScreen stickersScreen = this.b;
                        switch (i2) {
                            case 0:
                                k77[] k77VarArr = StickersScreen.z0;
                                k77 k77Var = StickersScreen.z0[0];
                                long jLongValue = ((Number) stickersScreen.b.a(stickersScreen)).longValue();
                                uwd uwdVar = uwd.a;
                                return new kyd(stickersScreen.a, jLongValue, (Context) uwdVar.getAccessor().c(Context.class), (pae) uwdVar.getAccessor().c(pae.class), uwdVar.getAccessor().d(zsd.class), uwdVar.getAccessor().d(v2c.class), uwdVar.getAccessor().d(fa5.class), uwdVar.getAccessor().d(l95.class), uwdVar.getAccessor().d(lud.class), uwdVar.getAccessor().d(jb5.class));
                            case 1:
                                k77[] k77VarArr2 = StickersScreen.z0;
                                return new avd(stickersScreen.getContext());
                            default:
                                k77[] k77VarArr3 = StickersScreen.z0;
                                OneMeButton oneMeButton = new OneMeButton(stickersScreen.getContext(), null);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                                int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                                layoutParams.leftMargin = iX;
                                layoutParams.rightMargin = iX;
                                layoutParams.topMargin = iX;
                                layoutParams.bottomMargin = iX;
                                oneMeButton.setLayoutParams(layoutParams);
                                oneMeButton.setSize(v0a.c);
                                oneMeButton.setMode(u0a.b);
                                oneMeButton.setAppearance(s0a.c);
                                oneMeButton.setText(sca.n);
                                a24.Z(oneMeButton, 300L, new wfc(7, stickersScreen));
                                return oneMeButton;
                        }
                    }
                });
                final int i3 = 2;
                this.Z = binding(new s16(this) { // from class: lvd
                    public final /* synthetic */ StickersScreen b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        StickersScreen stickersScreen = this.b;
                        switch (i3) {
                            case 0:
                                k77[] k77VarArr = StickersScreen.z0;
                                k77 k77Var = StickersScreen.z0[0];
                                long jLongValue = ((Number) stickersScreen.b.a(stickersScreen)).longValue();
                                uwd uwdVar = uwd.a;
                                return new kyd(stickersScreen.a, jLongValue, (Context) uwdVar.getAccessor().c(Context.class), (pae) uwdVar.getAccessor().c(pae.class), uwdVar.getAccessor().d(zsd.class), uwdVar.getAccessor().d(v2c.class), uwdVar.getAccessor().d(fa5.class), uwdVar.getAccessor().d(l95.class), uwdVar.getAccessor().d(lud.class), uwdVar.getAccessor().d(jb5.class));
                            case 1:
                                k77[] k77VarArr2 = StickersScreen.z0;
                                return new avd(stickersScreen.getContext());
                            default:
                                k77[] k77VarArr3 = StickersScreen.z0;
                                OneMeButton oneMeButton = new OneMeButton(stickersScreen.getContext(), null);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                                int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                                layoutParams.leftMargin = iX;
                                layoutParams.rightMargin = iX;
                                layoutParams.topMargin = iX;
                                layoutParams.bottomMargin = iX;
                                oneMeButton.setLayoutParams(layoutParams);
                                oneMeButton.setSize(v0a.c);
                                oneMeButton.setMode(u0a.b);
                                oneMeButton.setAppearance(s0a.c);
                                oneMeButton.setText(sca.n);
                                a24.Z(oneMeButton, 300L, new wfc(7, stickersScreen));
                                return oneMeButton;
                        }
                    }
                });
                uwd uwdVar = uwd.a;
                this.w0 = uwdVar.getAccessor().d(fr7.class);
                this.x0 = new er7();
                this.y0 = new cpf(((x4a) uwdVar.getAccessor().c(x4a.class)).a(), new c9(22, this));
                return;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public /* synthetic */ StickersScreen(mvd mvdVar, long j, int i, x54 x54Var) {
        this(mvdVar, (i & 2) != 0 ? -1L : j);
    }
}
