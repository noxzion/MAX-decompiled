package one.me.inviteactions.invitebyphone;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.a24;
import defpackage.ae1;
import defpackage.ak3;
import defpackage.b07;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.e44;
import defpackage.eu5;
import defpackage.ez3;
import defpackage.fea;
import defpackage.fs5;
import defpackage.g17;
import defpackage.gw2;
import defpackage.gz3;
import defpackage.h17;
import defpackage.h9a;
import defpackage.hc9;
import defpackage.i17;
import defpackage.j17;
import defpackage.jj7;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.kv3;
import defpackage.l05;
import defpackage.lc3;
import defpackage.loa;
import defpackage.lu7;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mhe;
import defpackage.n0c;
import defpackage.nea;
import defpackage.nte;
import defpackage.ob7;
import defpackage.pc7;
import defpackage.r17;
import defpackage.r7e;
import defpackage.re3;
import defpackage.rnc;
import defpackage.s0a;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.u0a;
import defpackage.u3a;
import defpackage.u5a;
import defpackage.v0a;
import defpackage.v3a;
import defpackage.v5a;
import defpackage.vda;
import defpackage.vp6;
import defpackage.wx3;
import defpackage.x07;
import defpackage.y7a;
import defpackage.yq4;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lone/me/inviteactions/invitebyphone/InviteByPhoneScreen;", "Lone/me/sdk/arch/Widget;", "Lkv3;", "", "Llc3;", "<init>", "()V", "invite-actions_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class InviteByPhoneScreen extends Widget implements kv3, lc3 {
    public static final /* synthetic */ k77[] F0 = {new hc9(InviteByPhoneScreen.class, "phone", "getPhone()Ljava/lang/String;"), m4b.g(m7c.a, InviteByPhoneScreen.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0), new khb(InviteByPhoneScreen.class, "descriptionView", "getDescriptionView()Landroid/widget/TextView;", 0), new khb(InviteByPhoneScreen.class, "continueButton", "getContinueButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0), new khb(InviteByPhoneScreen.class, "phoneNumberInput", "getPhoneNumberInput()Lone/me/sdk/phoneutils/OneMePhoneNumberInput;", 0), new khb(InviteByPhoneScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new hc9(InviteByPhoneScreen.class, "selectedCountry", "getSelectedCountry()Lone/me/sdk/phoneutils/OneMeCountryModel;")};
    public final r7e A0;
    public final t97 B0;
    public b07 C0;
    public final jr D0;
    public final ae1 E0;
    public final jr X;
    public final n0c Y;
    public final n0c Z;
    public final /* synthetic */ lu7 a;
    public final jj7 b;
    public final sy6 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public AppCompatTextView z0;

    public InviteByPhoneScreen() {
        super(null, 0, 3, null);
        this.a = new lu7();
        this.b = new jj7(new fs5(21), (s16) null, 6);
        this.c = sy6.d;
        this.o = createViewModelLazy(r17.class, new js5(5, new fs5(22)));
        this.X = new jr(String.class, "", "screen:input_phone:phone");
        this.Y = viewBinding(u5a.i);
        this.Z = viewBinding(u5a.g);
        this.w0 = viewBinding(u5a.f);
        this.x0 = viewBinding(u5a.h);
        this.y0 = viewBinding(u5a.j);
        this.A0 = new r7e(new fs5(23));
        this.B0 = x07.a.getAccessor().d(loa.class);
        this.D0 = new jr(v3a.class, u3a.b, "screen:input_phone:country_model");
        this.E0 = new ae1(this, 5);
    }

    public static final void l0(InviteByPhoneScreen inviteByPhoneScreen, CharSequence charSequence) {
        if (inviteByPhoneScreen.z0 == null && charSequence != null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(inviteByPhoneScreen.getContext(), null);
            nte.o.b(appCompatTextView, yq4.b);
            appCompatTextView.setTextColor(km4.y0.r(appCompatTextView).getText().b);
            re3 re3Var = new re3(0, -2);
            float f = 24;
            re3Var.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), 0);
            re3Var.j = u5a.h;
            re3Var.t = 0;
            re3Var.v = 0;
            appCompatTextView.setGravity(8388611);
            appCompatTextView.setLayoutParams(re3Var);
            View view = inviteByPhoneScreen.getView();
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.addView(appCompatTextView);
            }
            inviteByPhoneScreen.z0 = appCompatTextView;
        }
        AppCompatTextView appCompatTextView2 = inviteByPhoneScreen.z0;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(charSequence);
        }
        AppCompatTextView appCompatTextView3 = inviteByPhoneScreen.z0;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setVisibility((charSequence == null || charSequence.length() == 0) ^ true ? 0 : 8);
        }
    }

    @Override // defpackage.kv3
    public final void K(v3a v3aVar) {
        o0().y0.m(null, v3aVar);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.b;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == h9a.d) {
            getRouter().C();
        } else if (i == u5a.b) {
            ((ak3) this.A0.getValue()).a(getContext());
        }
    }

    public final OneMeButton m0() {
        return (OneMeButton) this.w0.T0(this, F0[3]);
    }

    public final y7a n0() {
        return (y7a) this.x0.T0(this, F0[4]);
    }

    public final r17 o0() {
        return (r17) this.o.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        n0().postDelayed(new vp6(2, this), 200L);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        i17 i17Var = new i17(this, getContext());
        nea neaVar = new nea(i17Var.getContext(), 6);
        int i = u5a.j;
        neaVar.setId(i);
        re3 re3Var = new re3(-1, -2);
        re3Var.i = 0;
        re3Var.t = 0;
        re3Var.v = 0;
        neaVar.setLayoutParams(re3Var);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new gw2(19, this)));
        i17Var.addView(neaVar);
        AppCompatTextView appCompatTextView = new AppCompatTextView(i17Var.getContext(), null);
        int i2 = u5a.i;
        appCompatTextView.setId(i2);
        nte.c.b(appCompatTextView, yq4.b);
        appCompatTextView.setText(v5a.k);
        re3 re3Var2 = new re3(0, -2);
        float f = 28;
        float f2 = 24;
        re3Var2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        re3Var2.j = i;
        re3Var2.t = 0;
        re3Var2.v = 0;
        appCompatTextView.setGravity(17);
        appCompatTextView.setLayoutParams(re3Var2);
        i17Var.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(i17Var.getContext(), null);
        int i3 = u5a.g;
        appCompatTextView2.setId(i3);
        nte.l.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setText(v5a.i);
        re3 re3Var3 = new re3(0, -2);
        float f3 = 12;
        re3Var3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f * dh4.c().getDisplayMetrics().density), 0);
        re3Var3.j = i2;
        re3Var3.t = 0;
        re3Var3.v = 0;
        appCompatTextView2.setGravity(17);
        appCompatTextView2.setLayoutParams(re3Var3);
        i17Var.addView(appCompatTextView2);
        y7a y7aVar = new y7a(i17Var.getContext());
        y7aVar.setId(u5a.h);
        re3 re3Var4 = new re3(0, -2);
        re3Var4.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f3), 0);
        re3Var4.j = i3;
        re3Var4.t = 0;
        re3Var4.v = 0;
        y7aVar.setLayoutParams(re3Var4);
        y7aVar.setPhoneFormatterProvider(new e44(this, 16, y7aVar));
        y7aVar.setOnCountryViewClickListener(new gz3(22, this));
        i17Var.addView(y7aVar);
        OneMeButton oneMeButton = new OneMeButton(i17Var.getContext(), null);
        oneMeButton.setId(u5a.f);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setAppearance(s0a.o);
        re3 re3Var5 = new re3(0, -2);
        re3Var5.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), 0, a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        re3Var5.l = 0;
        re3Var5.t = 0;
        re3Var5.v = 0;
        oneMeButton.setLayoutParams(re3Var5);
        oneMeButton.setText(v5a.h);
        i17Var.addView(oneMeButton);
        return i17Var;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.z0 = null;
        y7a y7aVarN0 = n0();
        y7aVarN0.A0.removeTextChangedListener(this.C0);
        this.C0 = null;
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        super.onDetach(view);
        bm3.r(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        mhe mheVar = view instanceof mhe ? (mhe) view : null;
        if (mheVar != null) {
            mheVar.onThemeChanged(km4.y0.r(view));
        }
        y7a y7aVarN0 = n0();
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[0];
        jr jrVar = this.X;
        y7aVarN0.setText((String) jrVar.a(this));
        OneMeButton oneMeButtonM0 = m0();
        k77 k77Var2 = k77VarArr[0];
        oneMeButtonM0.setEnabled(((String) jrVar.a(this)).length() > 0);
        a24.Z(m0(), 300L, new eu5(5, this));
        k77 k77Var3 = k77VarArr[6];
        K((v3a) this.D0.a(this));
        n0().A0.addTextChangedListener(this.E0);
        l05 l05Var = o0().Z;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, pc7VarR, ob7Var), new h17(null, this), 5), getLifecycleScope());
        ez3.N(new ck5(wx3.e(o0().x0, this.lifecycleOwner.R(), ob7Var), new j17(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(o0().z0, getViewLifecycleOwner().R(), ob7Var), new g17(null, this), 5), getViewLifecycleScope());
    }
}
