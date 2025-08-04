package one.me.profileedit.screens.changelink;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.afa;
import defpackage.bea;
import defpackage.bm3;
import defpackage.c3;
import defpackage.c8b;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.d8b;
import defpackage.dh4;
import defpackage.e12;
import defpackage.e98;
import defpackage.eu5;
import defpackage.ez3;
import defpackage.f8a;
import defpackage.fea;
import defpackage.i8a;
import defpackage.ik5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ku7;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nya;
import defpackage.ob7;
import defpackage.pz1;
import defpackage.q36;
import defpackage.qtc;
import defpackage.rnc;
import defpackage.s0a;
import defpackage.s16;
import defpackage.s59;
import defpackage.ss8;
import defpackage.sy6;
import defpackage.t5b;
import defpackage.t97;
import defpackage.tq3;
import defpackage.u0a;
import defpackage.u5b;
import defpackage.urd;
import defpackage.v0a;
import defpackage.v5b;
import defpackage.vda;
import defpackage.w5b;
import defpackage.wda;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.x5b;
import defpackage.y5b;
import defpackage.yda;
import defpackage.z7b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB!\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lone/me/profileedit/screens/changelink/ProfileChangeLinkScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Lt5b;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "Ld8b;", "type", "Lc8b;", "flow", "(JLd8b;Lc8b;)V", "profile-edit_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ProfileChangeLinkScreen extends Widget implements lc3, t5b, tq3 {
    public static final /* synthetic */ k77[] z0;
    public final t97 X;
    public final cpf Y;
    public final n0c Z;
    public final jr a;
    public final jr b;
    public final jj7 c;
    public final sy6 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;

    static {
        khb khbVar = new khb(ProfileChangeLinkScreen.class, "flowType", "getFlowType()Lone/me/profileedit/deeplink/ProfileEditDeepLinkRoutes$FlowType;", 0);
        n7c n7cVar = m7c.a;
        z0 = new k77[]{khbVar, wn6.e(n7cVar, ProfileChangeLinkScreen.class, "idType", "getIdType()Lone/me/profileedit/deeplink/ProfileEditDeepLinkRoutes$Type;", 0), wn6.f(ProfileChangeLinkScreen.class, "shortLinkMoreButton", "getShortLinkMoreButton()Landroid/widget/ImageView;", 0, n7cVar), wn6.f(ProfileChangeLinkScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(ProfileChangeLinkScreen.class, "button", "getButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(ProfileChangeLinkScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0, n7cVar)};
    }

    public ProfileChangeLinkScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(c8b.class, "entity:flow_type");
        this.b = new jr(d8b.class, "entity:id_type");
        this.c = new jj7(new u5b(0, this), (s16) null, 6);
        this.o = sy6.d;
        this.X = createViewModelLazy(pz1.class, new wq9(13, new nya(bundle, 2, this)));
        this.Y = new cpf(((x4a) z7b.a.getAccessor().c(x4a.class)).a(), this, 10);
        this.Z = viewBinding(f8a.w0);
        this.w0 = viewBinding(f8a.y0);
        this.x0 = viewBinding(f8a.D0);
        this.y0 = viewBinding(f8a.x0);
        ez3.N(new ck5(new ik5(o0().o, 2), new v5b(null, this), 5), getLifecycleScope());
        ez3.N(new ck5(o0().w0, new w5b(null, this), 5), getLifecycleScope());
    }

    public static final OneMeButton l0(ProfileChangeLinkScreen profileChangeLinkScreen) {
        profileChangeLinkScreen.getClass();
        return (OneMeButton) profileChangeLinkScreen.x0.T0(profileChangeLinkScreen, z0[4]);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.o;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.c;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        View view = getView();
        if (view != null) {
            view.clearFocus();
        }
        bm3.p(this);
        return super.handleBack();
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        o0().b.h(i);
    }

    public final c8b m0() {
        k77 k77Var = z0[0];
        return (c8b) this.a.a(this);
    }

    public final nea n0() {
        return (nea) this.w0.T0(this, z0[3]);
    }

    public final pz1 o0() {
        return (pz1) this.X.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        bea vdaVar;
        int i;
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        Continuation continuation = null;
        RecyclerView recyclerView = new RecyclerView(frameLayout.getContext(), null);
        recyclerView.setId(f8a.x0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1, 48);
        float f = 16;
        layoutParams2.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        recyclerView.setLayoutParams(layoutParams2);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.Y);
        recyclerView.setItemAnimator(null);
        recyclerView.setClipChildren(false);
        ss8 ss8Var = new ss8(21, this);
        s59 s59Var = km4.y0;
        recyclerView.j(new qtc(s59Var.r(recyclerView), ss8Var, null, 12));
        recyclerView.j(new ku7(0));
        frameLayout.addView(recyclerView);
        nea neaVar = new nea(frameLayout.getContext(), 6);
        neaVar.setId(f8a.y0);
        e98 e98Var = new e98(22, this);
        int iOrdinal = m0().ordinal();
        if (iOrdinal == 0) {
            vdaVar = new vda(new e12(5, e98Var));
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            vdaVar = new wda(new e12(6, e98Var));
        }
        neaVar.setLeftActions(vdaVar);
        neaVar.setRightActions(yda.a);
        neaVar.setForm(fea.a);
        neaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 48));
        neaVar.setBackgroundColor(s59Var.r(neaVar).b().h);
        frameLayout.addView(neaVar);
        OneMeButton oneMeButton = new OneMeButton(frameLayout.getContext(), null);
        oneMeButton.setId(f8a.D0);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.c);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(12 * dh4.c().getDisplayMetrics().density));
        oneMeButton.setLayoutParams(layoutParams3);
        int iOrdinal2 = m0().ordinal();
        if (iOrdinal2 == 0) {
            i = i8a.R1;
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = i8a.S1;
        }
        oneMeButton.setText(i);
        a24.Z(oneMeButton, 300L, new eu5(26, this));
        frameLayout.addView(oneMeButton);
        urd.B(new c3(this, continuation, 25), frameLayout);
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        nea neaVarN0 = n0();
        afa.a(neaVarN0, new q36(neaVarN0, 14, this));
        ez3.N(new ck5(new ik5(o0().Y, 2), new y5b(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(o0().Z, getViewLifecycleOwner().R(), ob7.o), new x5b(null, this), 5), getViewLifecycleScope());
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        o0().b.i(i);
    }

    public ProfileChangeLinkScreen(long j, d8b d8bVar, c8b c8bVar) {
        this(jjd.j(new wia("entity:id", Long.valueOf(j)), new wia("entity:id_type", d8bVar), new wia("entity:flow_type", c8bVar)));
    }
}
