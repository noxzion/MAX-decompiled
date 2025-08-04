package one.me.calls.ui.bottomsheet.ratecall;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.c6;
import defpackage.ck5;
import defpackage.d5;
import defpackage.d8;
import defpackage.dh4;
import defpackage.ef1;
import defpackage.ez3;
import defpackage.ff1;
import defpackage.gf1;
import defpackage.hf1;
import defpackage.hw4;
import defpackage.if1;
import defpackage.jjd;
import defpackage.jr;
import defpackage.jx3;
import defpackage.k77;
import defpackage.khb;
import defpackage.l;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nte;
import defpackage.o1a;
import defpackage.ob7;
import defpackage.qf1;
import defpackage.qxb;
import defpackage.r1a;
import defpackage.s;
import defpackage.s0a;
import defpackage.sxb;
import defpackage.t0c;
import defpackage.t97;
import defpackage.u0a;
import defpackage.urd;
import defpackage.v0a;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.wxb;
import defpackage.xxb;
import defpackage.y9;
import defpackage.yq4;
import java.util.List;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B)\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lone/me/calls/ui/bottomsheet/ratecall/CallRateBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Lqxb;", "Lwxb;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "callId", "", "isVideoCall", "", "sdkReasons", "(Ljava/lang/String;ZLjava/util/List;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class CallRateBottomSheet extends BottomSheetWidget implements qxb, wxb {
    public static final /* synthetic */ k77[] M0;
    public final jr C0;
    public final jr D0;
    public final jr E0;
    public final AutoTransition F0;
    public final t97 G0;
    public final n0c H0;
    public final n0c I0;
    public final n0c J0;
    public final n0c K0;
    public final n0c L0;

    static {
        khb khbVar = new khb(CallRateBottomSheet.class, "callId", "getCallId()Ljava/lang/String;", 0);
        n7c n7cVar = m7c.a;
        M0 = new k77[]{khbVar, wn6.e(n7cVar, CallRateBottomSheet.class, "isVideoCall", "isVideoCall()Z", 0), wn6.f(CallRateBottomSheet.class, "sdkReasons", "getSdkReasons()Ljava/util/List;", 0, n7cVar), wn6.f(CallRateBottomSheet.class, "title", "getTitle()Landroid/widget/TextView;", 0, n7cVar), wn6.f(CallRateBottomSheet.class, "rateCallButtonGroup", "getRateCallButtonGroup()Lone/me/calls/ui/bottomsheet/ratecall/view/RateCallButtonGroup;", 0, n7cVar), wn6.f(CallRateBottomSheet.class, "reasonsChipGroup", "getReasonsChipGroup()Lone/me/calls/ui/bottomsheet/ratecall/view/RateCallReasonsChipGroup;", 0, n7cVar), wn6.f(CallRateBottomSheet.class, "sendButton", "getSendButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(CallRateBottomSheet.class, "customReasonEditText", "getCustomReasonEditText()Lone/me/calls/ui/bottomsheet/ratecall/view/CustomReasonInputView;", 0, n7cVar)};
    }

    public CallRateBottomSheet(Bundle bundle) {
        super(bundle);
        this.C0 = new jr(String.class, "ratecall:call_id");
        this.D0 = new jr(Boolean.class, "ratecall:is_video_call");
        this.E0 = new jr(List.class, "ratecall:sdk_reasons");
        this.F0 = new AutoTransition();
        this.G0 = createViewModelLazy(qf1.class, new s(17, new c6(27, this)));
        this.H0 = viewBinding(o1a.A0);
        this.I0 = viewBinding(o1a.t0);
        this.J0 = viewBinding(o1a.u0);
        this.K0 = viewBinding(o1a.z0);
        this.L0 = viewBinding(o1a.v0);
    }

    public final qf1 A0() {
        return (qf1) this.G0.getValue();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t0c t0cVar = A0().x0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new ef1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().z0, getViewLifecycleOwner().R(), ob7Var), new ff1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().B0, getViewLifecycleOwner().R(), ob7Var), new gf1(null, view, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().C0, getViewLifecycleOwner().R(), ob7Var), new hf1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().D0, getViewLifecycleOwner().R(), ob7Var), new if1(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        TextView textView = new TextView(context);
        textView.setId(o1a.A0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 24;
        layoutParams.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        nte.b.b(textView, yq4.b);
        urd.B(new y9(3, null, 1), textView);
        sxb sxbVar = new sxb(context, null);
        sxbVar.b = 3;
        sxbVar.setOrientation(0);
        sxbVar.setGravity(17);
        sxbVar.c = hw4.a;
        sxbVar.setId(o1a.t0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        sxbVar.setLayoutParams(layoutParams2);
        sxbVar.setGravity(17);
        sxbVar.setListener(this);
        xxb xxbVar = new xxb(context, null);
        xxbVar.setId(o1a.u0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        xxbVar.setLayoutParams(layoutParams3);
        xxbVar.setListener(this);
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setId(o1a.z0);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setText(r1a.D0);
        a24.Z(oneMeButton, 300L, new d5(11, this));
        jx3 jx3Var = new jx3(context);
        jx3Var.setId(o1a.v0);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        float f2 = 84;
        jx3Var.setMinimumHeight(a24.X(dh4.c().getDisplayMetrics().density * f2));
        layoutParams4.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        jx3Var.setLayoutParams(layoutParams4);
        jx3Var.setHint(d8.u(jx3Var.getContext(), r1a.l0));
        jx3Var.setMaxCount(50);
        jx3Var.setMinimumHeight(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        jx3Var.setTextChangeListener(new l(16, this));
        jx3Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        float f3 = 12;
        linearLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density), 0);
        linearLayout.addView(textView);
        linearLayout.addView(sxbVar);
        linearLayout.addView(xxbVar);
        linearLayout.addView(jx3Var);
        linearLayout.addView(oneMeButton);
        return linearLayout;
    }

    public final xxb z0() {
        return (xxb) this.J0.T0(this, M0[5]);
    }

    public CallRateBottomSheet(String str, boolean z, List<String> list) {
        this(jjd.j(new wia("ratecall:call_id", str), new wia("ratecall:is_video_call", Boolean.valueOf(z)), new wia("ratecall:sdk_reasons", list)));
    }
}
