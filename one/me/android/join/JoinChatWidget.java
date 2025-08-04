package one.me.android.join;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.ck5;
import defpackage.d8;
import defpackage.dh4;
import defpackage.eu5;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.gw2;
import defpackage.gz3;
import defpackage.ik5;
import defpackage.jjd;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.m47;
import defpackage.m7c;
import defpackage.me4;
import defpackage.n7c;
import defpackage.nc7;
import defpackage.nte;
import defpackage.ob7;
import defpackage.or3;
import defpackage.s0a;
import defpackage.sm4;
import defpackage.t97;
import defpackage.u0a;
import defpackage.u16;
import defpackage.urd;
import defpackage.v0a;
import defpackage.w47;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.xv5;
import defpackage.y9;
import defpackage.yq4;
import defpackage.ysb;
import kotlin.Metadata;
import one.me.android.deeplink.LinkInterceptorActivity;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\r¨\u0006\u000e"}, d2 = {"Lone/me/android/join/JoinChatWidget;", "Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "", "link", "title", "", "isChannel", "(JLjava/lang/String;Ljava/lang/String;Z)V", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class JoinChatWidget extends BaseBottomSheetWidget {
    public static final /* synthetic */ k77[] B0;
    public static final String C0;
    public static final String D0;
    public static final String E0;
    public static final String F0;
    public final boolean A0;
    public final jr w0;
    public final jr x0;
    public final jr y0;
    public final t97 z0;

    static {
        khb khbVar = new khb(JoinChatWidget.class, "id", "getId()J", 0);
        n7c n7cVar = m7c.a;
        B0 = new k77[]{khbVar, wn6.e(n7cVar, JoinChatWidget.class, "link", "getLink()Ljava/lang/String;", 0), wn6.f(JoinChatWidget.class, "title", "getTitle()Ljava/lang/String;", 0, n7cVar), wn6.f(JoinChatWidget.class, "isChannel", "isChannel()Z", 0, n7cVar)};
        C0 = "join:id";
        D0 = "join:link";
        E0 = "join:title";
        F0 = "join:channel";
    }

    public JoinChatWidget(Bundle bundle) {
        super(bundle);
        this.w0 = new jr(String.class, D0);
        this.x0 = new jr(String.class, null, E0);
        this.y0 = new jr(Boolean.class, F0);
        t97 t97VarCreateViewModelLazy = createViewModelLazy(w47.class, new js5(7, new gz3(24, this)));
        this.z0 = t97VarCreateViewModelLazy;
        this.A0 = true;
        ez3.N(new ck5(new ik5(wx3.e(((w47) t97VarCreateViewModelLazy.getValue()).X, this.lifecycleOwner.R(), ob7.o), 10), new m47(this, null), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, one.me.sdk.arch.Widget
    /* renamed from: isDialog, reason: from getter */
    public final boolean getE0() {
        return this.A0;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ex9 onBackPressedDispatcher = getOnBackPressedDispatcher();
        if (onBackPressedDispatcher != null) {
            nc7 viewLifecycleOwner = getViewLifecycleOwner();
            or3 or3Var = new or3(true, (u16) new gw2(20, this));
            if (viewLifecycleOwner != null) {
                onBackPressedDispatcher.a(viewLifecycleOwner, or3Var);
            } else {
                onBackPressedDispatcher.b(or3Var);
            }
        }
        getRouter().I();
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void s0() {
        super.s0();
        Activity activityD = getRouter().d();
        LinkInterceptorActivity linkInterceptorActivity = activityD instanceof LinkInterceptorActivity ? (LinkInterceptorActivity) activityD : null;
        if (linkInterceptorActivity != null) {
            linkInterceptorActivity.finish();
        }
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle) {
        String string;
        float f = 12;
        frameLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(10 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f2 = 16;
        textView.setPaddingRelative(textView.getPaddingStart(), a24.X(f2 * dh4.c().getDisplayMetrics().density), textView.getPaddingEnd(), a24.X(dh4.c().getDisplayMetrics().density * f2));
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        k77[] k77VarArr = B0;
        int i = 3;
        k77 k77Var = k77VarArr[3];
        jr jrVar = this.y0;
        boolean zBooleanValue = ((Boolean) jrVar.a(this)).booleanValue();
        jr jrVar2 = this.x0;
        if (zBooleanValue) {
            Context context = textView.getContext();
            int i2 = ysb.join_chat_title_channel;
            k77 k77Var2 = k77VarArr[2];
            string = context.getString(i2, (String) jrVar2.a(this));
        } else {
            Context context2 = textView.getContext();
            int i3 = ysb.join_chat_title_chat;
            k77 k77Var3 = k77VarArr[2];
            string = context2.getString(i3, (String) jrVar2.a(this));
        }
        textView.setText(string);
        nte.c.b(textView, yq4.b);
        urd.B(new y9(i, null, 16), textView);
        linearLayout.addView(textView);
        OneMeButton oneMeButton = new OneMeButton(linearLayout.getContext(), null);
        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        v0a v0aVar = v0a.c;
        oneMeButton.setSize(v0aVar);
        u0a u0aVar = u0a.o;
        oneMeButton.setMode(u0aVar);
        s0a s0aVar = s0a.c;
        oneMeButton.setAppearance(s0aVar);
        k77 k77Var4 = k77VarArr[3];
        oneMeButton.setText(d8.u(oneMeButton.getContext(), ((Boolean) jrVar.a(this)).booleanValue() ? ysb.join_chat_confirm_channel_button : ysb.join_chat_confirm_chat_button));
        a24.Z(oneMeButton, 300L, new xv5(oneMeButton, 6, this));
        linearLayout.addView(oneMeButton);
        OneMeButton oneMeButton2 = new OneMeButton(linearLayout.getContext(), null);
        oneMeButton2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        oneMeButton2.setSize(v0aVar);
        oneMeButton2.setMode(u0aVar);
        oneMeButton2.setAppearance(s0aVar);
        oneMeButton2.setText(ysb.join_chat_cancel_button);
        a24.Z(oneMeButton2, 300L, new eu5(7, this));
        linearLayout.addView(oneMeButton2);
        frameLayout.addView(linearLayout, -1, -2);
        View sm4Var = new sm4(frameLayout.getContext());
        sm4Var.setTranslationY(me4.c(6, dh4.c().getDisplayMetrics().density, -r12));
        frameLayout.addView(sm4Var);
    }

    public JoinChatWidget(long j, String str, String str2, boolean z) {
        this(jjd.j(new wia(C0, Long.valueOf(j)), new wia(D0, str), new wia(E0, str2), new wia(F0, Boolean.valueOf(z))));
    }
}
