package one.me.calls.ui.ui.settings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.bh1;
import defpackage.bz0;
import defpackage.ck5;
import defpackage.dk9;
import defpackage.ea;
import defpackage.ep1;
import defpackage.ez3;
import defpackage.fea;
import defpackage.hp0;
import defpackage.ht7;
import defpackage.iq1;
import defpackage.jb5;
import defpackage.k77;
import defpackage.kb5;
import defpackage.khb;
import defpackage.m;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nea;
import defpackage.o1a;
import defpackage.ob7;
import defpackage.oed;
import defpackage.py0;
import defpackage.qda;
import defpackage.qtc;
import defpackage.qy0;
import defpackage.r1a;
import defpackage.rr3;
import defpackage.s;
import defpackage.s16;
import defpackage.sgc;
import defpackage.so1;
import defpackage.sy0;
import defpackage.sy6;
import defpackage.t97;
import defpackage.ty0;
import defpackage.u5g;
import defpackage.ux0;
import defpackage.uy0;
import defpackage.vda;
import defpackage.vx0;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xg9;
import defpackage.ygc;
import kotlin.Metadata;
import one.me.calls.ui.ui.settings.CallAdminSettingsScreen;
import one.me.sdk.arch.Widget;
import ru.ok.tamtam.android.prefs.PmsKey;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/calls/ui/ui/settings/CallAdminSettingsScreen;", "Lone/me/sdk/arch/Widget;", "Ldk9;", "<init>", "()V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallAdminSettingsScreen extends Widget implements dk9 {
    public static final /* synthetic */ k77[] x0 = {new khb(CallAdminSettingsScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), wn6.e(m7c.a, CallAdminSettingsScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0)};
    public final t97 X;
    public final t97 Y;
    public final n0c Z;
    public final sy6 a;
    public final t97 b;
    public final ux0 c;
    public final t97 o;
    public final t97 w0;

    public CallAdminSettingsScreen() {
        super(null, 0, 3, null);
        this.a = sy6.d;
        this.b = createViewModelLazy(bz0.class, new s(6, new m(22)));
        ux0 ux0Var = new ux0(new u5g(4, this), ((x4a) bh1.a.getAccessor().c(x4a.class)).a());
        this.c = ux0Var;
        final int i = 0;
        this.o = ez3.O(3, new s16(this) { // from class: ry0
            public final /* synthetic */ CallAdminSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                CallAdminSettingsScreen callAdminSettingsScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = CallAdminSettingsScreen.x0;
                        return new qtc(qda.a, new rgc(13, callAdminSettingsScreen), new o8(15), 4);
                    default:
                        k77[] k77VarArr2 = CallAdminSettingsScreen.x0;
                        return new sy0(callAdminSettingsScreen);
                }
            }
        });
        this.X = ez3.O(3, new m(23));
        this.Y = ez3.O(3, new m(24));
        viewBinding(o1a.S);
        this.Z = viewBinding(o1a.R);
        ez3.N(new ck5(l0().w0, new hp0(2, ux0Var, ux0.class, "submitList", "submitList(Ljava/util/List;)V", 4, 2), 5), getLifecycleScope());
        final int i2 = 1;
        this.w0 = ez3.O(3, new s16(this) { // from class: ry0
            public final /* synthetic */ CallAdminSettingsScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                CallAdminSettingsScreen callAdminSettingsScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = CallAdminSettingsScreen.x0;
                        return new qtc(qda.a, new rgc(13, callAdminSettingsScreen), new o8(15), 4);
                    default:
                        k77[] k77VarArr2 = CallAdminSettingsScreen.x0;
                        return new sy0(callAdminSettingsScreen);
                }
            }
        });
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    public final bz0 l0() {
        return (bz0) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(o1a.S);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setTitle(r1a.z);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ty0(0, this)));
        neaVar.setCustomTheme(qda.a);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(o1a.R);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.c);
        recyclerView.setItemAnimator(null);
        recyclerView.j((qtc) this.o.getValue());
        recyclerView.j((qy0) this.X.getValue());
        linearLayout.addView(neaVar);
        linearLayout.addView(recyclerView);
        linearLayout.setBackgroundColor(-14803164);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        if (((oed) this.Y.getValue()) != null) {
            oed.a();
        }
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        if (sgcVarS != null) {
            sgcVarS.K((sy0) this.w0.getValue());
        }
        k77[] k77VarArr = x0;
        k77 k77Var = k77VarArr[1];
        n0c n0cVar = this.Z;
        ((RecyclerView) n0cVar.T0(this, k77Var)).setAdapter(null);
        ((RecyclerView) n0cVar.T0(this, k77VarArr[1])).p0((qy0) this.X.getValue());
        ((RecyclerView) n0cVar.T0(this, k77VarArr[1])).p0((qtc) this.o.getValue());
        bz0 bz0VarL0 = l0();
        ((ep1) ((so1) bz0VarL0.X.getValue())).G.remove(bz0VarL0);
        vx0 vx0VarQ = bz0VarL0.q();
        vx0VarQ.getClass();
        ea eaVar = (ea) ((py0) vx0VarQ).F0.getValue();
        iq1 iq1Var = (iq1) bz0VarL0.Y.getValue();
        boolean z = eaVar.b;
        kb5 kb5Var = (kb5) ((jb5) bz0VarL0.o.getValue());
        kb5Var.getClass();
        boolean z2 = kb5Var.m(PmsKey.grse, false) ? eaVar.e : false;
        iq1Var.getClass();
        ht7 ht7Var = new ht7();
        Integer numD = ((xg9) iq1Var.c.getValue()).d();
        if (numD != null) {
            ht7Var.put("screen", Integer.valueOf(numD.intValue()));
        }
        ht7Var.put("camera", Boolean.valueOf(z));
        ht7Var.put("microphone", Boolean.valueOf(eaVar.c));
        ht7Var.put("screenshare", Boolean.valueOf(eaVar.d));
        ht7Var.put("recording", Boolean.valueOf(z2));
        iq1Var.b("ADMIN_CALL_SETTINGS", ht7Var.b());
        super.onDestroyView(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        if (sgcVarS != null) {
            sgcVarS.a((sy0) this.w0.getValue());
        }
        ez3.N(new ck5(wx3.e(l0().x0, getViewLifecycleOwner().R(), ob7.o), new uy0(null, this), 5), getViewLifecycleScope());
    }
}
