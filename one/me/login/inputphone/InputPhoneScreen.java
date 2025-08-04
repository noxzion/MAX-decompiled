package one.me.login.inputphone;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a24;
import defpackage.ae1;
import defpackage.aea;
import defpackage.b07;
import defpackage.bd;
import defpackage.by6;
import defpackage.c3;
import defpackage.c59;
import defpackage.c70;
import defpackage.cic;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.e44;
import defpackage.ek8;
import defpackage.eu5;
import defpackage.ez3;
import defpackage.f85;
import defpackage.fb7;
import defpackage.fea;
import defpackage.fs5;
import defpackage.h0e;
import defpackage.hba;
import defpackage.hc9;
import defpackage.hea;
import defpackage.j9a;
import defpackage.jj7;
import defpackage.jpb;
import defpackage.jr;
import defpackage.js5;
import defpackage.jue;
import defpackage.k77;
import defpackage.ka;
import defpackage.khb;
import defpackage.km4;
import defpackage.ko7;
import defpackage.kv3;
import defpackage.l9a;
import defpackage.loa;
import defpackage.lu7;
import defpackage.ly6;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nea;
import defpackage.nte;
import defpackage.ob7;
import defpackage.pda;
import defpackage.pj5;
import defpackage.q0a;
import defpackage.re3;
import defpackage.rna;
import defpackage.rnc;
import defpackage.s0a;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.u0a;
import defpackage.udd;
import defpackage.up0;
import defpackage.urd;
import defpackage.utb;
import defpackage.ux6;
import defpackage.v0a;
import defpackage.v3a;
import defpackage.vx6;
import defpackage.wx3;
import defpackage.wx6;
import defpackage.xx6;
import defpackage.y7a;
import defpackage.y9;
import defpackage.yq4;
import defpackage.yx6;
import defpackage.zx6;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/login/inputphone/InputPhoneScreen;", "Lone/me/sdk/arch/Widget;", "", "Lkv3;", "<init>", "()V", "login_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class InputPhoneScreen extends Widget implements kv3 {
    public static final /* synthetic */ k77[] I0 = {new hc9(InputPhoneScreen.class, "phone", "getPhone()Ljava/lang/String;"), m4b.g(m7c.a, InputPhoneScreen.class, "containerView", "getContainerView()Landroidx/constraintlayout/widget/ConstraintLayout;", 0), new khb(InputPhoneScreen.class, "gradientBgView", "getGradientBgView()Landroid/view/View;", 0), new khb(InputPhoneScreen.class, "continueButton", "getContinueButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0), new khb(InputPhoneScreen.class, "phoneNumberInput", "getPhoneNumberInput()Lone/me/sdk/phoneutils/OneMePhoneNumberInput;", 0), new khb(InputPhoneScreen.class, "termsTextView", "getTermsTextView()Landroid/widget/TextView;", 0)};
    public final n0c A0;
    public AppCompatTextView B0;
    public final t97 C0;
    public b07 D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final ae1 H0;
    public final jr X;
    public final String Y;
    public final t97 Z;
    public final /* synthetic */ lu7 a;
    public final sy6 b;
    public final jj7 c;
    public final t97 o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    public InputPhoneScreen() {
        super(null, 0, 3, null);
        this.a = new lu7();
        this.b = new sy6(0, new up0(3, 3, false), 1);
        this.c = new jj7(new fs5(17), (s16) null, 6);
        this.o = createViewModelLazy(ly6.class, new js5(4, new fs5(18)));
        this.X = new jr(String.class, "", "screen:input_phone:phone");
        this.Y = "LoginScope";
        ko7 ko7Var = ko7.a;
        this.Z = ko7Var.getAccessor().d(bd.class);
        this.w0 = viewBinding(jpb.oneme_login_input_constraint_layout);
        this.x0 = viewBinding(jpb.oneme_login_input_gradient_bg);
        this.y0 = viewBinding(jpb.oneme_login_input_continue_button);
        this.z0 = viewBinding(jpb.oneme_login_input_phone_number_input);
        this.A0 = viewBinding(jpb.oneme_login_input_help_button);
        this.C0 = ko7Var.getAccessor().d(loa.class);
        this.E0 = ez3.O(3, new ux6(this, 0));
        rna.a.b();
        this.F0 = ko7Var.getAccessor().d(c70.class);
        this.G0 = ko7Var.getAccessor().d(q0a.class);
        this.H0 = new ae1(this, 4);
    }

    public static final void l0(InputPhoneScreen inputPhoneScreen, String str) {
        inputPhoneScreen.getClass();
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        try {
            inputPhoneScreen.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            udd.s("WelcomeScreen", "open web link with tamtam terms is failed, no activity found", null);
            hba hbaVar = new hba(inputPhoneScreen);
            hbaVar.i(inputPhoneScreen.getContext().getString(cic.D1));
            hbaVar.j();
        }
    }

    public static final void m0(InputPhoneScreen inputPhoneScreen, CharSequence charSequence) {
        if (inputPhoneScreen.B0 == null && charSequence != null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(inputPhoneScreen.getContext(), null);
            nte.o.b(appCompatTextView, yq4.b);
            re3 re3Var = new re3(0, -2);
            float f = 24;
            re3Var.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), 0);
            re3Var.j = jpb.oneme_login_input_phone_number_input;
            re3Var.t = 0;
            re3Var.v = 0;
            appCompatTextView.setGravity(8388611);
            appCompatTextView.setLayoutParams(re3Var);
            urd.B(new f85(3, null, 1), appCompatTextView);
            ((ConstraintLayout) inputPhoneScreen.w0.T0(inputPhoneScreen, I0[1])).addView(appCompatTextView);
            inputPhoneScreen.B0 = appCompatTextView;
        }
        AppCompatTextView appCompatTextView2 = inputPhoneScreen.B0;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(charSequence);
        }
        AppCompatTextView appCompatTextView3 = inputPhoneScreen.B0;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setVisibility((charSequence == null || charSequence.length() == 0) ^ true ? 0 : 8);
        }
    }

    public static void q0(String str, String str2, SpannableString spannableString, ClickableSpan clickableSpan, pda pdaVar) {
        int iA0 = h0e.a0(str, str2, 0, false, 6);
        int length = str2.length() + iA0;
        spannableString.setSpan(clickableSpan, iA0, length, 33);
        spannableString.setSpan(new ForegroundColorSpan(pdaVar.getText().e), iA0, length, 33);
    }

    @Override // defpackage.kv3
    public final void K(v3a v3aVar) {
        p0().A0.m(null, v3aVar);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getB() {
        return this.Y;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.c;
    }

    public final OneMeButton n0() {
        return (OneMeButton) this.y0.T0(this, I0[3]);
    }

    public final y7a o0() {
        return (y7a) this.z0.T0(this, I0[4]);
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        requireActivity().getWindow().setStatusBarColor(0);
        ly6 ly6VarP0 = p0();
        taf.o(ly6VarP0.w0, jue.a);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setFillViewport(true);
        scrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ConstraintLayout constraintLayout = new ConstraintLayout(scrollView.getContext());
        constraintLayout.setId(jpb.oneme_login_input_constraint_layout);
        constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        urd.B(new wx6(this, null, 0), constraintLayout);
        View view = new View(constraintLayout.getContext());
        view.setId(jpb.oneme_login_input_gradient_bg);
        re3 re3Var = new re3(-1, a24.X(283 * dh4.c().getDisplayMetrics().density));
        re3Var.i = 0;
        re3Var.t = 0;
        re3Var.v = 0;
        view.setLayoutParams(re3Var);
        Drawable c59Var = new c59();
        c59Var.setAlpha(127);
        view.setBackground(c59Var);
        urd.B(new wx6(this, null, 1), view);
        constraintLayout.addView(view);
        nea neaVar = new nea(constraintLayout.getContext(), 6);
        neaVar.setId(jpb.oneme_login_input_toolbar);
        re3 re3Var2 = new re3(-1, -2);
        re3Var2.i = 0;
        re3Var2.t = 0;
        re3Var2.v = 0;
        neaVar.setLayoutParams(re3Var2);
        neaVar.setForm(fea.a);
        neaVar.setRightActions(new aea(null, new hea(l9a.A, j9a.G, new ka(neaVar, 17, this), 6)));
        ((q0a) this.G0.getValue()).getClass();
        ek8.g(neaVar, new sy6(3, null, 2), null);
        constraintLayout.addView(neaVar);
        View fb7Var = new fb7(constraintLayout.getContext());
        fb7Var.setId(jpb.oneme_login_input_logo);
        re3 re3Var3 = new re3(-1, 0);
        re3Var3.i = 0;
        re3Var3.t = 0;
        re3Var3.v = 0;
        re3Var3.l = jpb.oneme_login_input_toolbar;
        fb7Var.setLayoutParams(re3Var3);
        ek8.g(fb7Var, new sy6(3, null, 2), null);
        constraintLayout.addView(fb7Var);
        TextView textView = new TextView(constraintLayout.getContext());
        textView.setId(jpb.oneme_login_input_title);
        nte.c.b(textView, yq4.b);
        textView.setText(utb.oneme_login_input_title);
        re3 re3Var4 = new re3(0, -2);
        float f = 28;
        float f2 = 24;
        re3Var4.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        re3Var4.j = jpb.oneme_login_input_toolbar;
        re3Var4.t = 0;
        re3Var4.v = 0;
        textView.setGravity(17);
        textView.setLayoutParams(re3Var4);
        urd.B(new y9(3, null, 15), textView);
        constraintLayout.addView(textView);
        TextView textView2 = new TextView(constraintLayout.getContext());
        textView2.setId(jpb.oneme_login_input_description);
        nte.l.b(textView2, yq4.b);
        textView2.setText(utb.oneme_login_input_description);
        re3 re3Var5 = new re3(0, -2);
        float f3 = 12;
        re3Var5.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f * dh4.c().getDisplayMetrics().density), 0);
        re3Var5.j = jpb.oneme_login_input_title;
        re3Var5.t = 0;
        re3Var5.v = 0;
        textView2.setGravity(17);
        textView2.setLayoutParams(re3Var5);
        urd.B(new y9(3, null, 14), textView2);
        constraintLayout.addView(textView2);
        y7a y7aVar = new y7a(constraintLayout.getContext());
        y7aVar.setId(jpb.oneme_login_input_phone_number_input);
        re3 re3Var6 = new re3(0, -2);
        re3Var6.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(40 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f2));
        re3Var6.j = jpb.oneme_login_input_description;
        re3Var6.t = 0;
        re3Var6.v = 0;
        y7aVar.setLayoutParams(re3Var6);
        y7aVar.setPhoneFormatterProvider(new e44(this, 14, y7aVar));
        y7aVar.setOnCountryViewClickListener(new ux6(this, 1));
        constraintLayout.addView(y7aVar);
        OneMeButton oneMeButton = new OneMeButton(constraintLayout.getContext(), null);
        oneMeButton.setId(jpb.oneme_login_input_continue_button);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setAppearance(s0a.o);
        re3 re3Var7 = new re3(0, -2);
        float f4 = 16;
        re3Var7.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4));
        re3Var7.j = jpb.oneme_login_input_phone_number_input;
        re3Var7.k = jpb.oneme_login_input_help_button;
        re3Var7.t = 0;
        re3Var7.v = 0;
        re3Var7.F = 1.0f;
        oneMeButton.setLayoutParams(re3Var7);
        oneMeButton.setText(utb.oneme_login_input_continue);
        constraintLayout.addView(oneMeButton);
        TextView textView3 = new TextView(constraintLayout.getContext());
        textView3.setId(jpb.oneme_login_input_help_button);
        textView3.setGravity(1);
        re3 re3Var8 = new re3(-1, -2);
        re3Var8.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), 0, a24.X(f4 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        re3Var8.l = 0;
        re3Var8.t = 0;
        re3Var8.v = 0;
        textView3.setLayoutParams(re3Var8);
        nte.o.b(textView3, yq4.b);
        urd.B(new c3(this, null, 13), textView3);
        constraintLayout.addView(textView3);
        scrollView.addView(constraintLayout);
        return scrollView;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.B0 = null;
        y7a y7aVarO0 = o0();
        y7aVarO0.A0.removeTextChangedListener(this.D0);
        this.D0 = null;
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        Window window = requireActivity().getWindow();
        km4.y0.n(view.getContext()).g();
        window.setStatusBarColor(0);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        k77[] k77VarArr = I0;
        Drawable background = ((View) this.x0.T0(this, k77VarArr[2])).getBackground();
        c59 c59Var = background instanceof c59 ? (c59) background : null;
        if (c59Var != null) {
            c59Var.start();
        }
        ((TextView) this.A0.T0(this, k77VarArr[5])).setMovementMethod(LinkMovementMethod.getInstance());
        y7a y7aVarO0 = o0();
        k77 k77Var = k77VarArr[0];
        jr jrVar = this.X;
        y7aVarO0.setText((String) jrVar.a(this));
        OneMeButton oneMeButtonN0 = n0();
        k77 k77Var2 = k77VarArr[0];
        oneMeButtonN0.setEnabled(((String) jrVar.a(this)).length() > 0);
        a24.Z(n0(), 300L, new eu5(4, this));
        o0().A0.addTextChangedListener(this.H0);
        ez3.N(new ck5(p0().Y, new vx6(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(p0().x0, new zx6(null, this), 5), getViewLifecycleScope());
        pj5 pj5Var = p0().D0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(pj5Var, getViewLifecycleOwner().R(), ob7Var), new xx6(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().w0, getViewLifecycleOwner().R(), ob7Var), new yx6(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().B0, getViewLifecycleOwner().R(), ob7Var), new by6(null, this), 5), getViewLifecycleScope());
    }

    public final ly6 p0() {
        return (ly6) this.o.getValue();
    }
}
