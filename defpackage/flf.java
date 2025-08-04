package defpackage;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Collections;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.webapp.rootscreen.WebAppRootScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class flf implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebAppRootScreen b;

    public /* synthetic */ flf(WebAppRootScreen webAppRootScreen, int i) {
        this.a = i;
        this.b = webAppRootScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        WebAppRootScreen webAppRootScreen = this.b;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = WebAppRootScreen.K0;
                pfa.a(1).j((View) obj).e(Collections.singletonList(new pq3(1, new hge(vub.web_app_root_dots_menu_refresh), Integer.valueOf(zhc.Z), (Integer) null, 20))).build().q(webAppRootScreen);
                break;
            case 1:
                LinearLayout linearLayout = (LinearLayout) obj;
                k77[] k77VarArr2 = WebAppRootScreen.K0;
                nea neaVar = new nea(linearLayout.getContext(), 6);
                neaVar.setId(vea.i);
                neaVar.setForm(fea.a);
                WebAppRootScreen webAppRootScreen2 = this.b;
                neaVar.setRightActions(new cea(new flf(webAppRootScreen2, 0)));
                linearLayout.addView(neaVar);
                FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
                frameLayout.setId(vea.a);
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                Context context = frameLayout.getContext();
                lpc lpcVar = new lpc(context, null, R.attr.webViewStyle, 8);
                lpcVar.setId(vea.j);
                lpcVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                lpcVar.getSettings().setJavaScriptEnabled(true);
                lpcVar.getSettings().setDomStorageEnabled(true);
                lpcVar.getSettings().setSupportMultipleWindows(true);
                lpcVar.setWebViewClient(new uea(webAppRootScreen2.y0(), new ch5(context)));
                lpcVar.setWebChromeClient(new rea(webAppRootScreen2.y0()));
                lpcVar.addJavascriptInterface(new wpf(webAppRootScreen2.y0()), "WebViewHandler");
                a9a a9aVar = new a9a(frameLayout.getContext());
                a9aVar.setId(vea.d);
                a9aVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                a9aVar.setAppearance(p8a.a);
                Context context2 = frameLayout.getContext();
                LinearLayout linearLayout2 = new LinearLayout(context2);
                linearLayout2.setId(vea.b);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 17);
                float f = 20;
                layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
                layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
                linearLayout2.setLayoutParams(layoutParams);
                linearLayout2.setOrientation(1);
                Drawable drawableB = gq3.b(linearLayout2.getContext(), phc.v0);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawableB);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 1;
                imageView.setLayoutParams(layoutParams2);
                TextView textView = new TextView(context2);
                textView.setText(vub.web_app_root_error_title);
                textView.setSingleLine();
                nte.d.b(textView, yq4.b);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 1;
                layoutParams3.topMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                textView.setLayoutParams(layoutParams3);
                TextView textView2 = new TextView(context2);
                textView2.setText(vub.web_app_root_error_subtitle);
                textView2.setSingleLine();
                nte.m.b(textView2, yq4.b);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.topMargin = a24.X(2 * dh4.c().getDisplayMetrics().density);
                layoutParams4.bottomMargin = a24.X(24 * dh4.c().getDisplayMetrics().density);
                layoutParams4.gravity = 1;
                textView2.setLayoutParams(layoutParams4);
                OneMeButton oneMeButton = new OneMeButton(context2, null);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 1;
                oneMeButton.setLayoutParams(layoutParams5);
                oneMeButton.setText(vub.web_app_root_error_retry_button);
                oneMeButton.setMode(u0a.b);
                oneMeButton.setAppearance(s0a.o);
                a24.Z(oneMeButton, 300L, new wfc(13, webAppRootScreen2));
                urd.B(new od1(textView, textView2, drawableB, null, 8), linearLayout2);
                linearLayout2.addView(imageView);
                linearLayout2.addView(textView);
                linearLayout2.addView(textView2);
                linearLayout2.addView(oneMeButton);
                frameLayout.addView(lpcVar);
                e07.B(new ck5(webAppRootScreen2.y0().N0, new glf(webAppRootScreen2, lpcVar, frameLayout, linearLayout2, a9aVar, null), 5), webAppRootScreen2.getViewLifecycleScope());
                linearLayout.addView(frameLayout);
                break;
            case 2:
                k77[] k77VarArr3 = WebAppRootScreen.K0;
                b0d b0dVar = webAppRootScreen.y0().G0;
                b0dVar.getClass();
                xs7.E((ou3) b0dVar.b, null, null, new l57(b0dVar, null), 3);
                break;
            default:
                k77[] k77VarArr4 = WebAppRootScreen.K0;
                kmf kmfVarY0 = webAppRootScreen.y0();
                kmfVarY0.getClass();
                taf.n(kmfVarY0, null, null, new bmf(kmfVarY0, null), 3);
                break;
        }
        return jueVar;
    }
}
