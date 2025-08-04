package one.me.settings.privacy.ui.onboarding;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import defpackage.a06;
import defpackage.a24;
import defpackage.b20;
import defpackage.bf3;
import defpackage.d8;
import defpackage.dh4;
import defpackage.fea;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.idd;
import defpackage.jj7;
import defpackage.km4;
import defpackage.ljc;
import defpackage.mnc;
import defpackage.mqb;
import defpackage.n7d;
import defpackage.nea;
import defpackage.nte;
import defpackage.oub;
import defpackage.qnb;
import defpackage.re3;
import defpackage.rnc;
import defpackage.s0a;
import defpackage.s59;
import defpackage.sy6;
import defpackage.u0a;
import defpackage.urd;
import defpackage.v0a;
import defpackage.vda;
import defpackage.wua;
import defpackage.yq4;
import defpackage.zhc;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;
import org.apache.http.HttpStatus;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/settings/privacy/ui/onboarding/SafeModeOnboardingScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "settings-privacy_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class SafeModeOnboardingScreen extends Widget {
    public static final /* synthetic */ int c = 0;
    public final sy6 a;
    public final jj7 b;

    public SafeModeOnboardingScreen() {
        super(null, 0, 3, null);
        sy6 sy6Var = sy6.c;
        this.a = sy6.d;
        this.b = new jj7(mnc.SETTINGS_PRIVACY_SAFE_MODE);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.b;
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        requireActivity().getWindow().setStatusBarColor(0);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(viewGroup.getContext());
        constraintLayout.setId(mqb.oneme_settings_privacy_onboarding_root);
        s59 s59Var = km4.y0;
        constraintLayout.setBackgroundColor(s59Var.r(constraintLayout).b().i);
        constraintLayout.setClipChildren(false);
        constraintLayout.setClipToPadding(false);
        constraintLayout.setClipToOutline(false);
        nea neaVar = new nea(constraintLayout.getContext(), 6);
        neaVar.setId(mqb.oneme_settings_privacy_onboarding_toolbar);
        neaVar.setForm(fea.a);
        neaVar.setBackgroundColor(0);
        neaVar.setLayoutParams(new re3(-1, -2));
        neaVar.setTranslationZ(1000.0f);
        neaVar.setLeftActions(new vda(new ljc(0, this)));
        constraintLayout.addView(neaVar);
        ScrollView scrollView = new ScrollView(viewGroup.getContext());
        scrollView.setId(mqb.oneme_settings_privacy_onboarding_scroll_view);
        scrollView.setLayoutParams(new re3(-1, -2));
        Context context = scrollView.getContext();
        ConstraintLayout constraintLayout2 = new ConstraintLayout(context);
        constraintLayout2.setId(mqb.oneme_settings_privacy_onboarding_content);
        constraintLayout2.setClipChildren(false);
        constraintLayout2.setClipToPadding(false);
        constraintLayout2.setClipToOutline(false);
        Guideline guideline = new Guideline(context);
        guideline.setId(mqb.oneme_settings_privacy_onboarding_top_guideline);
        re3 re3Var = new re3(0, 0);
        re3Var.a = a24.X(60 * dh4.c().getDisplayMetrics().density);
        re3Var.V = 0;
        guideline.setLayoutParams(re3Var);
        constraintLayout2.addView(guideline);
        View view = new View(context);
        view.setId(mqb.oneme_settings_privacy_onboarding_lock_background);
        re3 re3Var2 = new re3(0, 0);
        ((ViewGroup.MarginLayoutParams) re3Var2).topMargin = ((re3) guideline.getLayoutParams()).a;
        view.setLayoutParams(re3Var2);
        constraintLayout2.setClipToPadding(false);
        view.setClipToOutline(false);
        idd iddVar = new idd(context);
        iddVar.c(false);
        view.setBackground(iddVar);
        constraintLayout2.addView(view);
        ImageView imageView = new ImageView(context);
        imageView.setId(mqb.oneme_settings_privacy_onboarding_lock);
        imageView.setLayoutParams(new re3(0, 0));
        imageView.setImageResource(qnb.oneme_settings_privacy_big_lock);
        constraintLayout2.addView(imageView);
        TextView textView = new TextView(context);
        textView.setId(mqb.oneme_settings_privacy_onboarding_content_title);
        re3 re3Var3 = new re3(-2, -2);
        float f = 32;
        re3Var3.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var3.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
        textView.setLayoutParams(re3Var3);
        textView.setMaxLines(1);
        textView.setTextAlignment(4);
        nte.c.b(textView, yq4.b);
        textView.setTextColor(s59Var.r(textView).getText().e);
        textView.setText(oub.oneme_settings_privacy_screen_safe_mode);
        constraintLayout2.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setId(mqb.oneme_settings_privacy_onboarding_content_subtitle);
        re3 re3Var4 = new re3(-2, -2);
        re3Var4.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
        re3Var4.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
        textView2.setLayoutParams(re3Var4);
        textView2.setMaxLines(2);
        textView2.setTextAlignment(4);
        nte.m.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().f);
        textView2.setText(oub.oneme_settings_privacy_onboarding_content_subtitle);
        constraintLayout2.addView(textView2);
        n7d n7dVar = new n7d(context, null);
        n7dVar.setId(mqb.oneme_settings_privacy_onboarding_item_1);
        n7dVar.setStartIcon(zhc.k);
        n7dVar.setTitle(d8.u(n7dVar.getContext(), oub.oneme_settings_privacy_onboarding_item_1_title));
        n7dVar.setDescription(d8.u(n7dVar.getContext(), oub.oneme_settings_privacy_onboarding_item_1_subtitle));
        n7dVar.onThemeChanged(s59Var.n(context).g());
        constraintLayout2.addView(n7dVar);
        n7d n7dVar2 = new n7d(context, null);
        n7dVar2.setId(mqb.oneme_settings_privacy_onboarding_item_2);
        n7dVar2.setStartIcon(zhc.h);
        n7dVar2.setTitle(d8.u(n7dVar2.getContext(), oub.oneme_settings_privacy_onboarding_item_2_title));
        n7dVar2.setDescription(d8.u(n7dVar2.getContext(), oub.oneme_settings_privacy_onboarding_item_2_subtitle));
        n7dVar2.onThemeChanged(s59Var.n(context).g());
        constraintLayout2.addView(n7dVar2);
        n7d n7dVar3 = new n7d(context, null);
        n7dVar3.setId(mqb.oneme_settings_privacy_onboarding_item_3);
        n7dVar3.setStartIcon(zhc.Y);
        n7dVar3.setTitle(d8.u(n7dVar3.getContext(), oub.oneme_settings_privacy_onboarding_item_3_title));
        n7dVar3.setDescription(d8.u(n7dVar3.getContext(), oub.oneme_settings_privacy_onboarding_item_3_subtitle));
        n7dVar3.onThemeChanged(s59Var.n(context).g());
        constraintLayout2.addView(n7dVar3);
        bf3 bf3VarP = a06.p(constraintLayout2);
        int id = view.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        float f2 = HttpStatus.SC_MULTIPLE_CHOICES;
        bf3VarP.g(id).d.Z = a24.X(dh4.c().getDisplayMetrics().density * f2);
        bf3VarP.g(id).d.a0 = a24.X(dh4.c().getDisplayMetrics().density * f2);
        bf3VarP.g(id).d.y = "1:1";
        int id2 = imageView.getId();
        bf3VarP.d(id2, 3, guideline.getId(), 3);
        bf3VarP.d(id2, 6, view.getId(), 6);
        bf3VarP.d(id2, 7, view.getId(), 7);
        bf3VarP.d(id2, 4, view.getId(), 4);
        bf3VarP.g(id2).d.Z = a24.X(f2 * dh4.c().getDisplayMetrics().density);
        bf3VarP.g(id2).d.a0 = a24.X(212 * dh4.c().getDisplayMetrics().density);
        int id3 = textView.getId();
        bf3VarP.d(id3, 3, view.getId(), 4);
        bf3VarP.d(id3, 6, 0, 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id3, 4));
        bf3VarP.d(id3, 7, 0, 7);
        new hw9(bf3VarP, 7, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        int id4 = textView2.getId();
        bf3VarP.d(id4, 3, textView.getId(), 4);
        bf3VarP.d(id4, 6, 0, 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id4, 4));
        bf3VarP.d(id4, 7, 0, 7);
        new hw9(bf3VarP, 7, id4, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        int id5 = n7dVar.getId();
        bf3VarP.d(id5, 3, textView2.getId(), 4);
        hr1.q(36, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id5, 4));
        bf3VarP.d(id5, 6, 0, 6);
        float f3 = 12;
        new hw9(bf3VarP, 6, id5, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        bf3VarP.d(id5, 7, 0, 7);
        new hw9(bf3VarP, 7, id5, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        int id6 = n7dVar2.getId();
        bf3VarP.d(id6, 3, n7dVar.getId(), 4);
        float f4 = 4;
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id6, 4));
        bf3VarP.d(id6, 6, 0, 6);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id6, 4));
        bf3VarP.d(id6, 7, 0, 7);
        new hw9(bf3VarP, 7, id6, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        int id7 = n7dVar3.getId();
        bf3VarP.d(id7, 3, n7dVar2.getId(), 4);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id7, 4));
        bf3VarP.d(id7, 6, 0, 6);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id7, 4));
        bf3VarP.d(id7, 7, 0, 7);
        new hw9(bf3VarP, 7, id7, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        bf3VarP.a(constraintLayout2);
        scrollView.addView(constraintLayout2);
        constraintLayout.addView(scrollView);
        OneMeButton oneMeButton = new OneMeButton(constraintLayout.getContext(), null);
        oneMeButton.setId(mqb.oneme_settings_privacy_onboarding_set_pin_code_button);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.c);
        oneMeButton.setText(oub.oneme_settings_privacy_onboarding_set_pin_code);
        oneMeButton.setLayoutParams(new re3(0, -2));
        a24.Z(oneMeButton, 300L, new b20(7));
        constraintLayout.addView(oneMeButton);
        bf3 bf3VarP2 = a06.p(constraintLayout);
        int id8 = neaVar.getId();
        bf3VarP2.d(id8, 3, 0, 3);
        bf3VarP2.d(id8, 6, 0, 6);
        bf3VarP2.d(id8, 7, 0, 7);
        int id9 = scrollView.getId();
        bf3VarP2.d(id9, 3, 0, 3);
        bf3VarP2.d(id9, 6, 0, 6);
        bf3VarP2.d(id9, 7, 0, 7);
        int id10 = oneMeButton.getId();
        bf3VarP2.d(id10, 6, 0, 6);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 6, id10, 4));
        bf3VarP2.d(id10, 7, 0, 7);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 7, id10, 4));
        bf3VarP2.d(id10, 4, 0, 4);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 4, id10, 4));
        bf3VarP2.g(id10).d.Z = a24.X(336 * dh4.c().getDisplayMetrics().density);
        bf3VarP2.a(constraintLayout);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        Window window = requireActivity().getWindow();
        km4.y0.n(view.getContext()).g();
        window.setStatusBarColor(0);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        urd.B(new wua(view, null, 10, false), view);
    }
}
