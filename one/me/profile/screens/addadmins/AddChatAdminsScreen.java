package one.me.profile.screens.addadmins;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.aea;
import defpackage.bm3;
import defpackage.c6;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.dm;
import defpackage.ez3;
import defpackage.hda;
import defpackage.i6b;
import defpackage.i9;
import defpackage.iea;
import defpackage.j8a;
import defpackage.j9;
import defpackage.jb5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.k9;
import defpackage.kb5;
import defpackage.khb;
import defpackage.l;
import defpackage.l8a;
import defpackage.l9;
import defpackage.lj8;
import defpackage.m;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.oaa;
import defpackage.ob7;
import defpackage.p23;
import defpackage.r7e;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.swb;
import defpackage.sy6;
import defpackage.t97;
import defpackage.u5g;
import defpackage.ur3;
import defpackage.us8;
import defpackage.wda;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/profile/screens/addadmins/AddChatAdminsScreen;", "Lone/me/sdk/arch/Widget;", "Loaa;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "(J)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class AddChatAdminsScreen extends Widget implements oaa {
    public static final /* synthetic */ k77[] B0;
    public ur3 A0;
    public final t97 X;
    public final n0c Y;
    public final n0c Z;
    public final jj7 a;
    public final sy6 b;
    public final jr c;
    public final String o;
    public final n0c w0;
    public final boolean x0;
    public final u5g y0;
    public final i9 z0;

    static {
        khb khbVar = new khb(AddChatAdminsScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        B0 = new k77[]{khbVar, wn6.e(n7cVar, AddChatAdminsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.f(AddChatAdminsScreen.class, "tabsView", "getTabsView()Lone/me/common/tablayout/OneMeTabLayout;", 0, n7cVar), wn6.f(AddChatAdminsScreen.class, "viewPager", "getViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar)};
    }

    public AddChatAdminsScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new m(1), (s16) null, 6);
        this.b = sy6.d;
        this.c = new jr(Long.class, "profile:add_admins:chat_id");
        String strJ = us8.j(l0(), "profile:add_admins:{", "}");
        this.o = strJ;
        this.X = createViewModelLazy(lj8.class, new s(2, new c6(2, this)));
        this.Y = viewBinding(j8a.f);
        this.Z = viewBinding(j8a.e);
        this.w0 = viewBinding(j8a.g);
        boolean zS = ((kb5) ((jb5) ((r7e) i6b.a.g()).getValue())).s();
        this.x0 = zS;
        List listSingletonList = zS ? Collections.singletonList(new k9(j8a.c, l8a.N, 1)) : p23.B(new k9(j8a.c, l8a.N, 1), new k9(j8a.d, l8a.O, 2));
        this.y0 = new u5g(1, listSingletonList);
        this.z0 = new i9(l0(), strJ, listSingletonList, this);
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        ((lj8) this.X.getValue()).u(String.valueOf(charSequence));
    }

    @Override // defpackage.oaa
    public final void T() {
        ((lj8) this.X.getValue()).u(null);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getA() {
        return this.o;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    public final long l0() {
        k77 k77Var = B0[0];
        return ((Number) this.c.a(this)).longValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(j8a.f);
        neaVar.setTitle(l8a.P);
        neaVar.setLeftActions(new wda(new l(2, this)));
        neaVar.setRightActions(new aea(null, new iea(this)));
        linearLayout.addView(neaVar);
        hda hdaVar = new hda(linearLayout.getContext(), null);
        hdaVar.setId(j8a.e);
        hdaVar.setLayoutParams(new dm(-1, -2));
        hdaVar.setTabMode(1);
        hdaVar.setElevation(dh4.c().getDisplayMetrics().density * 10.0f);
        hdaVar.setVisibility(this.x0 ^ true ? 0 : 8);
        linearLayout.addView(hdaVar);
        ViewPager2 viewPager2 = new ViewPager2(linearLayout.getContext());
        viewPager2.setId(j8a.g);
        viewPager2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        swb.r(viewPager2);
        linearLayout.addView(viewPager2);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        k77[] k77VarArr = B0;
        bm3.r((nea) this.Y.T0(this, k77VarArr[1]));
        if (!requireActivity().isChangingConfigurations()) {
            ((ViewPager2) this.w0.T0(this, k77VarArr[3])).setAdapter(null);
        }
        ur3 ur3Var = this.A0;
        if (ur3Var != null) {
            ur3Var.c();
        }
        this.A0 = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        k77[] k77VarArr = B0;
        k77 k77Var = k77VarArr[3];
        n0c n0cVar = this.w0;
        ViewPager2 viewPager2 = (ViewPager2) n0cVar.T0(this, k77Var);
        viewPager2.setAdapter(this.z0);
        viewPager2.setOffscreenPageLimit(1);
        if (!this.x0) {
            hda hdaVar = (hda) this.Z.T0(this, k77VarArr[2]);
            ViewPager2 viewPager22 = (ViewPager2) n0cVar.T0(this, k77VarArr[3]);
            u5g u5gVar = this.y0;
            u5gVar.getClass();
            ur3 ur3Var = new ur3(hdaVar, viewPager22, new j9(u5gVar, 0, hdaVar));
            ur3Var.a();
            this.A0 = ur3Var;
        }
        ez3.N(new ck5(wx3.e(((lj8) this.X.getValue()).X, getViewLifecycleOwner().R(), ob7.o), new l9(null, this), 5), getViewLifecycleScope());
    }

    @Override // defpackage.oaa
    public final void p() {
        ((lj8) this.X.getValue()).u(null);
    }

    public AddChatAdminsScreen(long j) {
        this(jjd.j(new wia("profile:add_admins:chat_id", Long.valueOf(j))));
    }
}
