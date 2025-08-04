package one.me.webapp.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.anf;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.dh4;
import defpackage.e78;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.fea;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.lc3;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.mif;
import defpackage.n0c;
import defpackage.n51;
import defpackage.n7c;
import defpackage.nea;
import defpackage.o;
import defpackage.ob7;
import defpackage.qmf;
import defpackage.qtc;
import defpackage.rmf;
import defpackage.rnc;
import defpackage.s16;
import defpackage.smf;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tmf;
import defpackage.uif;
import defpackage.urd;
import defpackage.vda;
import defpackage.vea;
import defpackage.vif;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xle;
import defpackage.ypd;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/webapp/settings/WebAppSettingsScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "botId", "(J)V", "web-app_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class WebAppSettingsScreen extends Widget implements lc3 {
    public static final /* synthetic */ k77[] w0;
    public final n0c X;
    public mif Y;
    public final cpf Z;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final n0c o;

    static {
        khb khbVar = new khb(WebAppSettingsScreen.class, "botId", "getBotId()J", 0);
        n7c n7cVar = m7c.a;
        w0 = new k77[]{khbVar, wn6.e(n7cVar, WebAppSettingsScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0), wn6.f(WebAppSettingsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar)};
    }

    public WebAppSettingsScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new vif(5), (s16) null, 6);
        this.b = sy6.d;
        int i = 10;
        this.c = createViewModelLazy(anf.class, new ypd(i, new fe2(bundle, i)));
        this.o = viewBinding(vea.f);
        this.X = viewBinding(vea.i);
        this.Z = new cpf(((x4a) uif.a.getAccessor().c(x4a.class)).a(), new tmf(this), 0);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
    }

    public final anf l0() {
        return (anf) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(vea.i);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(13, this)));
        linearLayout.addView(neaVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(vea.f);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.Z);
        float f = 12;
        recyclerView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new xle(15, this), null, 12));
        recyclerView.j(new n51());
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 15), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.o.T0(this, w0[1])).setAdapter(null);
        this.Y = null;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        this.Y = new mif(requireActivity(), new e78(0, l0(), anf.class, "onBiometrySuccess", "onBiometrySuccess()V", 0, 20), new e78(0, l0(), anf.class, "onBiometryFail", "onBiometryFail()V", 0, 21));
        t0c t0cVar = l0().y0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new qmf(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().z0, getViewLifecycleOwner().R(), ob7Var), new rmf(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().A0, getViewLifecycleOwner().R(), ob7Var), new smf(null, this), 5), getViewLifecycleScope());
    }

    public WebAppSettingsScreen(long j) {
        this(jjd.j(new wia("bot_id_arg", Long.valueOf(j))));
    }
}
