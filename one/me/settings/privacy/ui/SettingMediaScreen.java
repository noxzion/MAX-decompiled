package one.me.settings.privacy.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ck5;
import defpackage.e3;
import defpackage.e8d;
import defpackage.ez3;
import defpackage.f8d;
import defpackage.fea;
import defpackage.i5d;
import defpackage.ix0;
import defpackage.jj7;
import defpackage.k77;
import defpackage.kbb;
import defpackage.khb;
import defpackage.km4;
import defpackage.lc3;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nea;
import defpackage.o;
import defpackage.ob7;
import defpackage.qtc;
import defpackage.rnc;
import defpackage.s16;
import defpackage.saa;
import defpackage.sic;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taa;
import defpackage.urd;
import defpackage.vda;
import defpackage.vfc;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.x4d;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/settings/privacy/ui/SettingMediaScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "<init>", "()V", "settings-media_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SettingMediaScreen extends Widget implements lc3 {
    public static final /* synthetic */ k77[] Y;
    public final e8d X;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final n0c o;

    static {
        khb khbVar = new khb(SettingMediaScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        Y = new k77[]{khbVar};
    }

    public SettingMediaScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(new vfc(10), (s16) null, 6);
        this.b = sy6.d;
        this.c = createViewModelLazy(i5d.class, new wq9(24, new vfc(11)));
        this.o = viewBinding(saa.B);
        e8d e8dVar = new e8d(new e3(this), ((x4a) f8d.a.getAccessor().c(x4a.class)).a());
        this.X = e8dVar;
        ez3.N(new ck5(l0().Y, new kbb(2, e8dVar, e8d.class, "submitList", "submitList(Ljava/util/List;)V", 4, 2), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getY() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        l0().s(i);
    }

    public final i5d l0() {
        return (i5d) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(saa.E);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setTitle(taa.u);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(2, this)));
        linearLayout.addView(neaVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(saa.B);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.X);
        recyclerView.setItemAnimator(null);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new sic(8, this), null, 12));
        recyclerView.j(new ix0(4));
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 11), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.o.T0(this, Y[0])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(l0().D0, getViewLifecycleOwner().R(), ob7.o), new x4d(null, this), 5), getViewLifecycleScope());
    }
}
