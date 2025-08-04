package one.me.settings.privacy.ui.blacklist;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.ck5;
import defpackage.d6d;
import defpackage.e6d;
import defpackage.ez3;
import defpackage.fea;
import defpackage.hge;
import defpackage.j6d;
import defpackage.jj7;
import defpackage.k6d;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.lc3;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.o;
import defpackage.ob7;
import defpackage.p4a;
import defpackage.pae;
import defpackage.phc;
import defpackage.rnc;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.ty4;
import defpackage.urd;
import defpackage.vaa;
import defpackage.vda;
import defpackage.vfc;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x3a;
import defpackage.x4a;
import defpackage.xaa;
import defpackage.y8d;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/settings/privacy/ui/blacklist/SettingsBlacklistScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "<init>", "()V", "settings-privacy_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class SettingsBlacklistScreen extends Widget implements lc3 {
    public static final /* synthetic */ k77[] Z = {new khb(SettingsBlacklistScreen.class, "recycler", "getRecycler()Lone/me/sdk/lists/widgets/EndlessRecyclerView;", 0), wn6.e(m7c.a, SettingsBlacklistScreen.class, "emptyState", "getEmptyState()Lone/me/sdk/uikit/common/emptyview/OneMeEmptyView;", 0)};
    public final n0c X;
    public final mr5 Y;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final n0c o;

    public SettingsBlacklistScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(mnc.SETTINGS_PRIVACY_BLOCK_LIST);
        this.b = sy6.d;
        this.c = createViewModelLazy(k6d.class, new wq9(25, new vfc(12)));
        this.o = viewBinding(vaa.b);
        this.X = viewBinding(vaa.a);
        this.Y = new mr5(new x3a(23, this), ((x4a) y8d.a.getAccessor().c(x4a.class)).a(), 13);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == vaa.d) {
            k6d k6dVarL0 = l0();
            k6dVarL0.getClass();
            if (bundle != null) {
                taf.n(k6dVarL0, ((n3a) ((pae) k6dVarL0.w0.getValue())).b(), null, new j6d(k6dVarL0, bundle.getLong("user_unblock_id"), null), 2);
            }
        }
    }

    public final k6d l0() {
        return (k6d) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(vaa.c);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setTitle(xaa.e);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(3, this)));
        linearLayout.addView(neaVar);
        p4a p4aVar = new p4a(linearLayout.getContext(), null);
        p4aVar.setId(vaa.a);
        p4aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        p4aVar.setIcon(phc.l0);
        p4aVar.setTitle(new hge(xaa.d));
        p4aVar.onThemeChanged(km4.y0.r(p4aVar));
        linearLayout.addView(p4aVar);
        ty4 ty4Var = new ty4(linearLayout.getContext(), null);
        ty4Var.setId(vaa.b);
        ty4Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        ty4Var.getContext();
        ty4Var.setLayoutManager(new LinearLayoutManager());
        ty4Var.setAdapter(this.Y);
        ty4Var.setHasFixedSize(true);
        ty4Var.setPager(l0());
        linearLayout.addView(ty4Var);
        urd.B(new o(3, null, 12), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((ty4) this.o.T0(this, Z[0])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t0c t0cVar = l0().y0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new d6d(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().C0, getViewLifecycleOwner().R(), ob7Var), new e6d(null, this), 5), getViewLifecycleScope());
    }
}
