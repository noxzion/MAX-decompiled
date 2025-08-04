package one.me.android.externalcallback;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.c3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.jjd;
import defpackage.l65;
import defpackage.m65;
import defpackage.n3a;
import defpackage.n65;
import defpackage.ob7;
import defpackage.ov6;
import defpackage.pae;
import defpackage.qod;
import defpackage.rh2;
import defpackage.rhc;
import defpackage.t97;
import defpackage.tge;
import defpackage.urd;
import defpackage.wia;
import defpackage.wx3;
import defpackage.xd3;
import defpackage.xs7;
import java.util.ArrayList;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/android/externalcallback/ExternalCallbackWidget;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "uriAsParam", "(Ljava/lang/String;)V", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ExternalCallbackWidget extends BottomSheetWidget {
    public static final /* synthetic */ int F0 = 0;
    public final t97 C0;
    public final t97 D0;
    public final boolean E0;

    public ExternalCallbackWidget(Bundle bundle) {
        super(bundle);
        this.C0 = createViewModelLazy(m65.class, new rh2(28, new xd3(24)));
        this.D0 = ez3.O(3, new xd3(25));
        this.E0 = true;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, one.me.sdk.arch.Widget
    /* renamed from: isDialog, reason: from getter */
    public final boolean getA() {
        return this.E0;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        m65 m65Var = (m65) this.C0.getValue();
        String string = getArgs().getString("external_callback_param_arg");
        if (string == null) {
            string = "";
        }
        qod qodVar = m65Var.X;
        if (qodVar == null || !qodVar.isActive()) {
            m65Var.X = xs7.E(m65Var.a, ((n3a) ((pae) m65Var.c.getValue())).b(), null, new l65(m65Var, string, null), 2);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ez3.N(new ck5(wx3.e(((m65) this.C0.getValue()).o, getViewLifecycleOwner().R(), ob7.o), new n65(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        Context context = getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setLayoutParams(layoutParams);
        float f = 70;
        frameLayout2.setPadding(frameLayout2.getPaddingLeft(), a24.X(dh4.c().getDisplayMetrics().density * f), frameLayout2.getPaddingRight(), a24.X(f * dh4.c().getDisplayMetrics().density));
        TextView textView = new TextView(frameLayout2.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        textView.setGravity(17);
        ov6 ov6Var = (ov6) this.D0.getValue();
        ArrayList arrayList = tge.a;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, ov6Var, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(a24.X(12 * dh4.c().getDisplayMetrics().density));
        textView.setText(rhc.w0);
        urd.B(new c3(this, null, 11), textView);
        frameLayout2.addView(textView);
        return frameLayout2;
    }

    public ExternalCallbackWidget(String str) {
        this(jjd.j(new wia("external_callback_param_arg", str)));
    }
}
