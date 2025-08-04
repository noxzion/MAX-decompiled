package one.me.stickerssettings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.bk;
import defpackage.ck5;
import defpackage.dxd;
import defpackage.ez3;
import defpackage.fea;
import defpackage.fxd;
import defpackage.gxd;
import defpackage.hk3;
import defpackage.i27;
import defpackage.ix0;
import defpackage.jj7;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.l05;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.o;
import defpackage.o27;
import defpackage.ob7;
import defpackage.opd;
import defpackage.qod;
import defpackage.qtc;
import defpackage.rca;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.s16;
import defpackage.s59;
import defpackage.sca;
import defpackage.sic;
import defpackage.sy6;
import defpackage.t97;
import defpackage.tq3;
import defpackage.twd;
import defpackage.urd;
import defpackage.uwd;
import defpackage.vda;
import defpackage.wwd;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xs7;
import defpackage.xwd;
import defpackage.ypd;
import defpackage.ywd;
import defpackage.zwd;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/stickerssettings/StickersSettingsScreen;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Llc3;", "<init>", "()V", "stickers-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class StickersSettingsScreen extends Widget implements tq3, lc3 {
    public static final /* synthetic */ k77[] Y;
    public final twd X;
    public final jj7 a;
    public final t97 b;
    public final n0c c;
    public o27 o;

    static {
        khb khbVar = new khb(StickersSettingsScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        Y = new k77[]{khbVar};
    }

    public StickersSettingsScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(new opd(5), (s16) null, 6);
        this.b = createViewModelLazy(gxd.class, new ypd(6, new opd(6)));
        this.c = viewBinding(rca.f);
        this.X = new twd(((x4a) uwd.a.getAccessor().c(x4a.class)).a(), new wwd(this, 2), new wwd(this, 3), new wwd(this, 4));
        ez3.N(new ck5(l0().Y, new xwd(null, this), 5), getLifecycleScope());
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

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        gxd gxdVarL0 = l0();
        Long l = gxdVarL0.C0;
        if (l != null) {
            long jLongValue = l.longValue();
            gxdVarL0.C0 = null;
            if (i == rca.b) {
                qod qodVarD = xs7.D(gxdVarL0.a, ((n3a) gxdVarL0.c).b(), ru3.b, new dxd(gxdVarL0, jLongValue, null));
                gxdVarL0.E0.o1(gxdVarL0, gxd.F0[2], qodVarD);
            }
        }
    }

    public final gxd l0() {
        return (gxd) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(rca.x);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setTitle(sca.G);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new wwd(this, 0)));
        linearLayout.addView(neaVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(rca.f);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.X);
        sic sicVar = new sic(17, this);
        s59 s59Var = km4.y0;
        recyclerView.j(new qtc(s59Var.r(recyclerView), sicVar, null, 12));
        recyclerView.j(new hk3(s59Var.r(recyclerView)));
        recyclerView.j(new ix0(6));
        o27 o27Var = new o27(new i27(new bk(18, this), new wwd(this, 1)));
        this.o = o27Var;
        o27Var.i(recyclerView);
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 14), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.c.T0(this, Y[0])).setAdapter(null);
        o27 o27Var = this.o;
        if (o27Var != null) {
            o27Var.i(null);
        }
        this.o = null;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        l05 l05Var = l0().Z;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new ywd(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().w0, getViewLifecycleOwner().R(), ob7Var), new zwd(null, this), 5), getViewLifecycleScope());
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        gxd gxdVarL0 = l0();
        Long l = gxdVarL0.B0;
        if (l != null) {
            long jLongValue = l.longValue();
            gxdVarL0.B0 = null;
            qod qodVarD = xs7.D(gxdVarL0.a, ((n3a) gxdVarL0.c).a(), ru3.b, new fxd(gxdVarL0, jLongValue, i, null));
            gxdVarL0.D0.o1(gxdVarL0, gxd.F0[1], qodVarD);
        }
    }
}
