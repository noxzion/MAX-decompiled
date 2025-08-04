package one.me.settings.privacy.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.b9e;
import defpackage.ck5;
import defpackage.d9d;
import defpackage.dz4;
import defpackage.e3;
import defpackage.e9d;
import defpackage.ez3;
import defpackage.f9d;
import defpackage.fea;
import defpackage.g9d;
import defpackage.gy9;
import defpackage.h0e;
import defpackage.hw4;
import defpackage.ix0;
import defpackage.j2b;
import defpackage.jj7;
import defpackage.k77;
import defpackage.kbb;
import defpackage.khb;
import defpackage.km4;
import defpackage.kp;
import defpackage.l9d;
import defpackage.lc3;
import defpackage.lhd;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.m92;
import defpackage.mnc;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n9d;
import defpackage.nea;
import defpackage.o;
import defpackage.ob7;
import defpackage.q9d;
import defpackage.qtc;
import defpackage.r9d;
import defpackage.rnc;
import defpackage.s0c;
import defpackage.s9d;
import defpackage.sic;
import defpackage.sy6;
import defpackage.t97;
import defpackage.t9d;
import defpackage.taf;
import defpackage.urd;
import defpackage.v5d;
import defpackage.v8d;
import defpackage.vaa;
import defpackage.vda;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xaa;
import defpackage.y8d;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/settings/privacy/ui/SettingsPrivacyScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Ldz4;", "<init>", "()V", "settings-privacy_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SettingsPrivacyScreen extends Widget implements lc3, dz4 {
    public static final /* synthetic */ k77[] Z;
    public static final String w0;
    public final n0c X;
    public final v8d Y;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final String o;

    static {
        khb khbVar = new khb(SettingsPrivacyScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        Z = new k77[]{khbVar};
        w0 = "settings-privacy";
    }

    public SettingsPrivacyScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(mnc.SETTINGS_PRIVACY);
        this.b = sy6.d;
        this.c = createViewModelLazy(t9d.class, new wq9(27, new d9d(this, 0)));
        this.o = w0;
        this.X = viewBinding(vaa.r);
        v8d v8dVar = new v8d(new lhd(27, this), ((x4a) y8d.a.getAccessor().c(x4a.class)).a());
        this.Y = v8dVar;
        ez3.N(new ck5(l0().D0, new kbb(2, v8dVar, v8d.class, "submitList", "submitList(Ljava/util/List;)V", 4, 3), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getX0() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getX() {
        return this.o;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        t9d t9dVarL0 = l0();
        t9dVarL0.getClass();
        int i2 = vaa.l;
        e3 e3Var = t9dVarL0.E0;
        if (i == i2) {
            e3Var.o1(t9dVarL0, t9d.Q0[0], taf.n(t9dVarL0, null, null, new n9d(t9dVarL0, true, null), 3));
            return;
        }
        if (i == vaa.m) {
            if (((kp) t9dVarL0.s()).g.getBoolean("app.privacy.online.show", true)) {
                t9dVarL0.w(v5d.g);
                return;
            }
            return;
        }
        if (i != vaa.o) {
            if (i == vaa.n) {
                e3Var.o1(t9dVarL0, t9d.Q0[0], taf.n(t9dVarL0, null, null, new n9d(t9dVarL0, false, null), 3));
                return;
            }
            int i3 = vaa.h;
            e3 e3Var2 = t9dVarL0.F0;
            if (i == i3) {
                e3Var2.o1(t9dVarL0, t9d.Q0[1], taf.n(t9dVarL0, null, null, new r9d(t9dVarL0, 1, null), 3));
                return;
            }
            if (i == vaa.i) {
                e3Var2.o1(t9dVarL0, t9d.Q0[1], taf.n(t9dVarL0, null, null, new r9d(t9dVarL0, 3, null), 3));
                return;
            }
            int i4 = vaa.f;
            e3 e3Var3 = t9dVarL0.G0;
            if (i == i4) {
                e3Var3.o1(t9dVarL0, t9d.Q0[2], taf.n(t9dVarL0, null, null, new q9d(t9dVarL0, 1, null), 3));
                return;
            }
            if (i == vaa.g) {
                e3Var3.o1(t9dVarL0, t9d.Q0[2], taf.n(t9dVarL0, null, null, new q9d(t9dVarL0, 3, null), 3));
                return;
            }
            int i5 = vaa.p;
            e3 e3Var4 = t9dVarL0.H0;
            if (i == i5) {
                e3Var4.o1(t9dVarL0, t9d.Q0[3], taf.n(t9dVarL0, null, null, new s9d(t9dVarL0, 1, null), 3));
                return;
            }
            if (i == vaa.q) {
                e3Var4.o1(t9dVarL0, t9d.Q0[3], taf.n(t9dVarL0, null, null, new s9d(t9dVarL0, 3, null), 3));
                return;
            }
            if (i == vaa.k && t9dVarL0.J0 == null) {
                String strD = ((b9e) t9dVarL0.Z.getValue()).d();
                List listSingletonList = (strD == null || h0e.c0(strD)) ? hw4.a : Collections.singletonList(strD);
                gy9 gy9Var = (gy9) t9dVarL0.r();
                t9dVarL0.J0 = Long.valueOf(gy9.v(gy9Var, new m92(1, ((j2b) gy9Var.z()).a.n(), listSingletonList)));
            }
        }
    }

    public final t9d l0() {
        return (t9d) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(vaa.u);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setTitle(xaa.E);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(4, this)));
        linearLayout.addView(neaVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(vaa.r);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.Y);
        recyclerView.setItemAnimator(null);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new sic(9, this), null, 12));
        recyclerView.j(new ix0(5));
        recyclerView.j(new g9d(recyclerView.getContext()));
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 13), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.X.T0(this, Z[0])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t9d t9dVarL0 = l0();
        taf.n(t9dVarL0, ((n3a) t9dVarL0.o).a(), null, new l9d(t9dVarL0, null), 2);
        s0c s0cVar = l0().O0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(s0cVar, getViewLifecycleOwner().R(), ob7Var), new e9d(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().P0, getViewLifecycleOwner().R(), ob7Var), new f9d(null, this), 5), getViewLifecycleScope());
    }
}
