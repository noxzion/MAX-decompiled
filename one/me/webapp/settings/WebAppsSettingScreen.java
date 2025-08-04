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
import defpackage.ck5;
import defpackage.cpf;
import defpackage.dh4;
import defpackage.dpf;
import defpackage.epf;
import defpackage.ez3;
import defpackage.fea;
import defpackage.fpf;
import defpackage.ipf;
import defpackage.jj7;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n51;
import defpackage.nea;
import defpackage.o;
import defpackage.ob7;
import defpackage.qtc;
import defpackage.rnc;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.uif;
import defpackage.urd;
import defpackage.vda;
import defpackage.vea;
import defpackage.vif;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xea;
import defpackage.xle;
import defpackage.ypd;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/webapp/settings/WebAppsSettingScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "web-app_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class WebAppsSettingScreen extends Widget {
    public static final /* synthetic */ k77[] X;
    public final jj7 a;
    public final t97 b;
    public final n0c c;
    public final cpf o;

    static {
        khb khbVar = new khb(WebAppsSettingScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        X = new k77[]{khbVar};
    }

    public WebAppsSettingScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(new vif(6), (s16) null, 6);
        t97 t97VarCreateViewModelLazy = createViewModelLazy(ipf.class, new ypd(11, new vif(7)));
        this.b = t97VarCreateViewModelLazy;
        this.c = viewBinding(vea.f);
        this.o = new cpf(((x4a) uif.a.getAccessor().c(x4a.class)).a(), new fpf(this), 0);
        ez3.N(new ck5(((ipf) t97VarCreateViewModelLazy.getValue()).Y, new dpf(null, this), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getB() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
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
        neaVar.setTitle(xea.l);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(14, this)));
        linearLayout.addView(neaVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(vea.f);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        float f = 12;
        recyclerView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        recyclerView.setAdapter(this.o);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new xle(16, this), null, 12));
        recyclerView.j(new n51());
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 16), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.c.T0(this, X[0])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((ipf) this.b.getValue()).Z, getViewLifecycleOwner().R(), ob7.o), new epf(null, this), 5), getViewLifecycleScope());
    }
}
