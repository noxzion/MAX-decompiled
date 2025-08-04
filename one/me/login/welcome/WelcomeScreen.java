package one.me.login.welcome;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a24;
import defpackage.arf;
import defpackage.bad;
import defpackage.cic;
import defpackage.d8;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.gq3;
import defpackage.h0e;
import defpackage.hba;
import defpackage.hnb;
import defpackage.hp7;
import defpackage.jj7;
import defpackage.jpb;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mqc;
import defpackage.n0c;
import defpackage.nte;
import defpackage.q0a;
import defpackage.q6e;
import defpackage.qda;
import defpackage.re3;
import defpackage.rnc;
import defpackage.s0a;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t96;
import defpackage.t97;
import defpackage.u0a;
import defpackage.udd;
import defpackage.up0;
import defpackage.utb;
import defpackage.v0a;
import defpackage.vif;
import defpackage.wfc;
import defpackage.wn6;
import defpackage.yq4;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/login/welcome/WelcomeScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "login_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class WelcomeScreen extends Widget {
    public static final /* synthetic */ k77[] w0 = {new khb(WelcomeScreen.class, "imageView", "getImageView()Landroid/widget/ImageView;", 0), wn6.e(m7c.a, WelcomeScreen.class, "termsTextView", "getTermsTextView()Landroid/widget/TextView;", 0)};
    public final t97 X;
    public final t97 Y;
    public final qda Z;
    public final sy6 a;
    public final jj7 b;
    public final t97 c;
    public final n0c o;

    public WelcomeScreen() {
        super(null, 0, 3, null);
        this.a = new sy6(0, new up0(3, 1, false), 1);
        this.b = new jj7(new vif(8), (s16) null, 6);
        m40getSharedViewModelcp94BC8("LoginScope", hp7.class, null);
        this.c = mqc.m;
        viewBinding(jpb.oneme_login_welcome_placeholder);
        this.o = viewBinding(jpb.oneme_login_welcome_terms);
        this.X = ez3.O(3, new q6e(12, this));
        this.Y = ez3.O(3, new vif(9));
        this.Z = qda.a;
    }

    public static final void l0(WelcomeScreen welcomeScreen, String str) {
        welcomeScreen.getClass();
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        try {
            welcomeScreen.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            udd.s("WelcomeScreen", "open web link with tamtam terms is failed, no activity found", null);
            hba hbaVar = new hba(welcomeScreen);
            hbaVar.i(welcomeScreen.getContext().getString(cic.D1));
            hbaVar.j();
        }
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.b;
    }

    public final void m0(String str, String str2, SpannableString spannableString, ClickableSpan clickableSpan) {
        int iA0 = h0e.a0(str, str2, 0, false, 6);
        int length = str2.length() + iA0;
        spannableString.setSpan(clickableSpan, iA0, length, 33);
        this.Z.getClass();
        spannableString.setSpan(new ForegroundColorSpan(-855638017), iA0, length, 33);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        View badVar = new bad(constraintLayout.getContext());
        re3 re3Var = new re3(-1, -1);
        re3Var.i = 0;
        re3Var.t = 0;
        re3Var.v = 0;
        re3Var.l = 0;
        badVar.setLayoutParams(re3Var);
        constraintLayout.addView(badVar);
        View view = new View(constraintLayout.getContext());
        view.setId(jpb.oneme_login_welcome_toolbar);
        re3 re3Var2 = new re3(0, a24.X(52 * dh4.c().getDisplayMetrics().density));
        re3Var2.i = 0;
        re3Var2.t = 0;
        re3Var2.v = 0;
        view.setLayoutParams(re3Var2);
        ek8.h(view);
        constraintLayout.addView(view);
        TextView textView = new TextView(constraintLayout.getContext());
        textView.setId(jpb.oneme_login_welcome_title);
        re3 re3Var3 = new re3(-2, -2);
        float f = 16;
        re3Var3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        re3Var3.j = jpb.oneme_login_welcome_toolbar;
        re3Var3.t = 0;
        re3Var3.v = 0;
        re3Var3.k = jpb.oneme_login_welcome_description;
        re3Var3.K = 2;
        textView.setLayoutParams(re3Var3);
        textView.setGravity(17);
        qda qdaVar = this.Z;
        qdaVar.getClass();
        textView.setTextColor(-855638017);
        nte.w.b(textView, yq4.b);
        textView.setText(utb.oneme_login_welcome_title);
        t97 t97Var = this.Y;
        ((q0a) t97Var.getValue()).getClass();
        constraintLayout.addView(textView);
        TextView textView2 = new TextView(constraintLayout.getContext());
        textView2.setId(jpb.oneme_login_welcome_description);
        re3 re3Var4 = new re3(-2, -2);
        float f2 = 12;
        re3Var4.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        re3Var4.j = jpb.oneme_login_welcome_title;
        re3Var4.t = 0;
        re3Var4.v = 0;
        re3Var4.k = jpb.oneme_login_welcome_placeholder;
        textView2.setLayoutParams(re3Var4);
        textView2.setTextColor(-1107296257);
        nte.l.b(textView2, yq4.b);
        textView2.setText(utb.oneme_login_welcome_description);
        ((q0a) t97Var.getValue()).getClass();
        constraintLayout.addView(textView2);
        t96 t96Var = new t96(constraintLayout.getContext());
        t96Var.setId(jpb.oneme_login_welcome_placeholder);
        float f3 = 234;
        re3 re3Var5 = new re3(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
        re3Var5.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        re3Var5.j = jpb.oneme_login_welcome_title;
        re3Var5.k = jpb.oneme_login_welcome_continue_btn;
        re3Var5.t = 0;
        re3Var5.v = 0;
        t96Var.setLayoutParams(re3Var5);
        t96Var.setImageDrawable(gq3.b(getContext(), hnb.welcome_logo));
        ((q0a) t97Var.getValue()).getClass();
        constraintLayout.addView(t96Var);
        OneMeButton oneMeButton = new OneMeButton(constraintLayout.getContext(), null);
        oneMeButton.setId(jpb.oneme_login_welcome_continue_btn);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(utb.oneme_login_welcome_continue_btn);
        re3 re3Var6 = new re3(0, -2);
        re3Var6.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var6.k = jpb.oneme_login_welcome_terms;
        re3Var6.t = 0;
        re3Var6.v = 0;
        oneMeButton.setLayoutParams(re3Var6);
        a24.Z(oneMeButton, 300L, new wfc(14, this));
        oneMeButton.setCustomTheme(qdaVar);
        constraintLayout.addView(oneMeButton);
        TextView textView3 = new TextView(constraintLayout.getContext());
        textView3.setId(jpb.oneme_login_welcome_terms);
        textView3.setGravity(1);
        re3 re3Var7 = new re3(-1, -2);
        re3Var7.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        re3Var7.l = 0;
        re3Var7.t = 0;
        re3Var7.v = 0;
        textView3.setLayoutParams(re3Var7);
        nte.o.b(textView3, yq4.b);
        textView3.setTextColor(1895825407);
        constraintLayout.addView(textView3);
        return constraintLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        k77[] k77VarArr = w0;
        k77 k77Var = k77VarArr[1];
        n0c n0cVar = this.o;
        TextView textView = (TextView) n0cVar.T0(this, k77Var);
        String strU = d8.u(getContext(), utb.oneme_login_welcome_terms);
        String strU2 = d8.u(getContext(), utb.oneme_login_welcome_privacy_policy_clickable_part);
        String strU3 = d8.u(getContext(), utb.oneme_login_welcome_user_agreement_clickable_part);
        SpannableString spannableString = new SpannableString(strU);
        m0(strU, strU2, spannableString, new arf(this, 0));
        m0(strU, strU3, spannableString, new arf(this, 1));
        textView.setText(spannableString);
        ((TextView) n0cVar.T0(this, k77VarArr[1])).setMovementMethod(LinkMovementMethod.getInstance());
    }
}
