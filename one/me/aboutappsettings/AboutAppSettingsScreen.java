package one.me.aboutappsettings;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.ck5;
import defpackage.cy9;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.fea;
import defpackage.h;
import defpackage.km4;
import defpackage.l;
import defpackage.m;
import defpackage.mr5;
import defpackage.n;
import defpackage.nea;
import defpackage.o;
import defpackage.ob7;
import defpackage.p;
import defpackage.pv0;
import defpackage.q;
import defpackage.qtc;
import defpackage.s;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.urd;
import defpackage.v;
import defpackage.vda;
import defpackage.wx3;
import defpackage.x4a;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/aboutappsettings/AboutAppSettingsScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "about-app-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class AboutAppSettingsScreen extends Widget {
    public static final /* synthetic */ int c = 0;
    public final t97 a;
    public final mr5 b;

    public AboutAppSettingsScreen() {
        super(null, 0, 3, 0 == true ? 1 : 0);
        this.a = createViewModelLazy(v.class, new s(0, new m(0)));
        this.b = new mr5(((x4a) h.a.getAccessor().d(x4a.class).getValue()).a(), new n(this), 1);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getB() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        nea neaVar = new nea(getContext(), 6);
        neaVar.setForm(fea.a);
        neaVar.setTitle(cy9.a);
        neaVar.setLeftActions(new vda(new l(0, this)));
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        float f = 12;
        recyclerView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        recyclerView.setLayoutParams(layoutParams);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.b);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new pv0(6), null, 8));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(neaVar);
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 0), linearLayout);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t97 t97Var = this.a;
        t0c t0cVar = ((v) t97Var.getValue()).X;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new p(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((v) t97Var.getValue()).c, getViewLifecycleOwner().R(), ob7Var), new q(null, this), 5), getViewLifecycleScope());
    }
}
