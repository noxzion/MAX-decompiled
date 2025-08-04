package one.me.login.confirm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import defpackage.a24;
import defpackage.afa;
import defpackage.bb3;
import defpackage.c70;
import defpackage.ck5;
import defpackage.d5;
import defpackage.dc3;
import defpackage.dh4;
import defpackage.e3;
import defpackage.eb3;
import defpackage.eb6;
import defpackage.ez3;
import defpackage.fb3;
import defpackage.fea;
import defpackage.g37;
import defpackage.gb3;
import defpackage.hb3;
import defpackage.hc3;
import defpackage.hc9;
import defpackage.hk2;
import defpackage.hwf;
import defpackage.ik5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jpb;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ko7;
import defpackage.lc3;
import defpackage.lu7;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mb3;
import defpackage.mge;
import defpackage.mhe;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.nte;
import defpackage.pae;
import defpackage.qb3;
import defpackage.qod;
import defpackage.rb3;
import defpackage.rh2;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.s0a;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.u0a;
import defpackage.udd;
import defpackage.urd;
import defpackage.utb;
import defpackage.v0a;
import defpackage.vda;
import defpackage.wia;
import defpackage.wkd;
import defpackage.y9;
import defpackage.yq4;
import defpackage.zv;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import one.me.login.confirm.ConfirmPhoneScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB!\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lone/me/login/confirm/ConfirmPhoneScreen;", "Lone/me/sdk/arch/Widget;", "", "Ldc3;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "verifyToken", "phone", "", "codeLength", "(Ljava/lang/String;Ljava/lang/String;I)V", "login_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ConfirmPhoneScreen extends Widget implements dc3, lc3 {
    public static final /* synthetic */ k77[] G0 = {new khb(ConfirmPhoneScreen.class, "verifyToken", "getVerifyToken()Ljava/lang/String;", 0), m4b.g(m7c.a, ConfirmPhoneScreen.class, "phone", "getPhone()Ljava/lang/String;", 0), new khb(ConfirmPhoneScreen.class, "codeLength", "getCodeLength()I", 0), new khb(ConfirmPhoneScreen.class, "phoneDescTextView", "getPhoneDescTextView()Landroid/widget/TextView;", 0), new khb(ConfirmPhoneScreen.class, "timerTextView", "getTimerTextView()Landroid/widget/TextView;", 0), new khb(ConfirmPhoneScreen.class, "resendButton", "getResendButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0), new khb(ConfirmPhoneScreen.class, "smsInputView", "getSmsInputView()Lone/me/sdk/codeinput/ConfirmSmsInputView;", 0), new hc9(ConfirmPhoneScreen.class, "loginAnimationJob", "getLoginAnimationJob()Lkotlinx/coroutines/Job;")};
    public final n0c A0;
    public final n0c B0;
    public TextView C0;
    public final t97 D0;
    public TextView E0;
    public final e3 F0;
    public final jr X;
    public final jj7 Y;
    public final t97 Z;
    public final /* synthetic */ lu7 a;
    public final sy6 b;
    public final jr c;
    public final jr o;
    public final t97 w0;
    public final t97 x0;
    public final n0c y0;
    public final n0c z0;

    public ConfirmPhoneScreen(String str, String str2, int i) {
        this(jjd.j(new wia("screen:confirm_phone:verify_token", str), new wia("screen:confirm_phone:phone", str2), new wia("screen:confirm_phone:code_length", Integer.valueOf(i))));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object l0(one.me.login.confirm.ConfirmPhoneScreen r8, defpackage.nkd r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.login.confirm.ConfirmPhoneScreen.l0(one.me.login.confirm.ConfirmPhoneScreen, nkd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.dc3
    public final void d(String str) {
        rb3 rb3VarQ0 = q0();
        rb3VarQ0.getClass();
        String str2 = rb3.K0;
        udd.q(str2, "onCodeEntered");
        if (str.length() == 0) {
            udd.T(str2, "empty sms", new Object[0]);
            return;
        }
        if (str.equals(rb3VarQ0.G0)) {
            return;
        }
        rb3VarQ0.G0 = str;
        qod qodVar = (qod) rb3VarQ0.b.a(rb3VarQ0.a, ((n3a) ((pae) rb3VarQ0.x0.getValue())).b(), ru3.b, new mb3(rb3VarQ0, str, null));
        rb3VarQ0.I0.o1(rb3VarQ0, rb3.J0[0], qodVar);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.Y;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == jpb.oneme_login_sms_code_exceeded_ok_btn) {
            getRouter().C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m0(android.widget.TextView r11, int r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof defpackage.db3
            if (r0 == 0) goto L13
            r0 = r14
            db3 r0 = (defpackage.db3) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            db3 r0 = new db3
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r10 = r0.Y
            pu3 r14 = defpackage.pu3.a
            int r1 = r0.w0
            jue r2 = defpackage.jue.a
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 800(0x320, double:3.953E-321)
            if (r1 == 0) goto L3f
            if (r1 == r5) goto L37
            if (r1 != r4) goto L2f
            defpackage.wx3.H(r10)
            goto L85
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            boolean r13 = r0.X
            android.widget.TextView r11 = r0.o
            defpackage.wx3.H(r10)
            goto L68
        L3f:
            defpackage.wx3.H(r10)
            r11.setText(r12)
            r11.setAlpha(r3)
            android.view.ViewPropertyAnimator r10 = r11.animate()
            r12 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r10 = r10.alpha(r12)
            android.view.ViewPropertyAnimator r10 = r10.setDuration(r6)
            r10.start()
            r0.o = r11
            r0.X = r13
            r0.w0 = r5
            r8 = 2800(0xaf0, double:1.3834E-320)
            java.lang.Object r10 = defpackage.ek8.q(r8, r0)
            if (r10 != r14) goto L68
            return r14
        L68:
            if (r13 != 0) goto L85
            android.view.ViewPropertyAnimator r10 = r11.animate()
            android.view.ViewPropertyAnimator r10 = r10.alpha(r3)
            android.view.ViewPropertyAnimator r10 = r10.setDuration(r6)
            r10.start()
            r10 = 0
            r0.o = r10
            r0.w0 = r4
            java.lang.Object r10 = defpackage.ek8.q(r6, r0)
            if (r10 != r14) goto L85
            return r14
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.login.confirm.ConfirmPhoneScreen.m0(android.widget.TextView, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final OneMeButton n0() {
        return (OneMeButton) this.A0.T0(this, G0[5]);
    }

    public final hc3 o0() {
        return (hc3) this.B0.T0(this, G0[6]);
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        o0().requestFocus();
        rb3 rb3VarQ0 = q0();
        qod qodVar = rb3VarQ0.H0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        rb3VarQ0.H0 = taf.n(rb3VarQ0, null, null, new qb3(rb3VarQ0, null), 3);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new bb3(this, 0)));
        linearLayout.setGravity(17);
        linearLayout.addView(neaVar);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setId(jpb.oneme_login_confirm_title);
        textView.setText(utb.oneme_login_confirm_title);
        nte.c.b(textView, yq4.b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        textView.setLayoutParams(layoutParams);
        urd.B(new y9(3, null, 8), textView);
        textView.setGravity(17);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setId(jpb.oneme_login_confirm_description);
        nte.l.b(textView2, yq4.b);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        textView2.setLayoutParams(layoutParams2);
        urd.B(new y9(3, null, 9), textView2);
        textView2.setGravity(17);
        linearLayout.addView(textView2);
        hc3 hc3Var = new hc3(linearLayout.getContext(), null);
        hc3Var.setId(jpb.oneme_login_confirm_sms_input);
        hc3Var.setListener(this);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(dh4.c().getDisplayMetrics().density * f), 0);
        hc3Var.setLayoutParams(layoutParams3);
        afa.a(hc3Var, new eb3(hc3Var, hc3Var, 0));
        hc3Var.setKeyboardOpen(new hk2(28));
        k77 k77Var = G0[2];
        hc3Var.setCountCells(((Number) this.X.a(this)).intValue());
        linearLayout.setGravity(17);
        linearLayout.addView(hc3Var);
        View space = new Space(linearLayout.getContext());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, 0);
        layoutParams4.weight = 1.0f;
        space.setLayoutParams(layoutParams4);
        linearLayout.addView(space);
        TextView textView3 = new TextView(linearLayout.getContext());
        textView3.setId(jpb.oneme_login_confirm_timer);
        nte.o.b(textView3, yq4.b);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        float f2 = 16;
        layoutParams5.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2));
        textView3.setLayoutParams(layoutParams5);
        urd.B(new y9(3, null, 7), textView3);
        textView3.setGravity(17);
        linearLayout.addView(textView3);
        OneMeButton oneMeButton = new OneMeButton(linearLayout.getContext(), null);
        oneMeButton.setId(jpb.oneme_login_confirm_resend_code);
        oneMeButton.setText(utb.oneme_login_confirm_resend);
        oneMeButton.setMode(u0a.o);
        oneMeButton.setAppearance(s0a.a);
        oneMeButton.setSize(v0a.a);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        oneMeButton.setLayoutParams(layoutParams6);
        linearLayout.addView(oneMeButton);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        s0();
        this.C0 = null;
        o0().setListener(null);
        super.onDestroyView(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        mhe mheVar = view instanceof mhe ? (mhe) view : null;
        if (mheVar != null) {
            mheVar.onThemeChanged(km4.y0.r(view));
        }
        k77[] k77VarArr = G0;
        TextView textView = (TextView) this.y0.T0(this, k77VarArr[3]);
        Context context = getContext();
        int i = utb.oneme_login_confirm_description;
        k77 k77Var = k77VarArr[1];
        textView.setText(context.getString(i, (String) this.o.a(this)));
        a24.Z(n0(), 300L, new d5(21, this));
        o0().setOnAnimationEnded(new bb3(this, 1));
        ez3.N(new ck5(q0().B0, new fb3(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(q0().D0, new gb3(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(new ik5(q0().E0, 2), new hb3(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(q0().A0, new zv(2, this, ConfirmPhoneScreen.class, "processSmsEvent", "processSmsEvent(Lone/me/login/confirm/SmsCodeResultEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 14), 5), getViewLifecycleScope());
        rb3 rb3VarQ0 = q0();
        eb6 eb6Var = (eb6) ((wkd) rb3VarQ0.y0.getValue());
        eb6Var.g = rb3VarQ0.c;
        eb6Var.b();
    }

    public final TextView p0() {
        return (TextView) this.z0.T0(this, G0[4]);
    }

    public final rb3 q0() {
        return (rb3) this.Z.getValue();
    }

    public final void r0(String str) {
        boolean z = str != null;
        n0().setVisibility(z ^ true ? 0 : 8);
        p0().setVisibility(z ? 0 : 8);
        n0().setAlpha(z ? 0.0f : 1.0f);
        p0().setAlpha(z ? 1.0f : 0.0f);
        if (str != null) {
            p0().setText(((String) this.D0.getValue()) + " " + str);
        }
    }

    public final void s0() {
        k77[] k77VarArr = G0;
        k77 k77Var = k77VarArr[7];
        e3 e3Var = this.F0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[7], null);
        View view = getView();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.E0);
        }
        this.E0 = null;
        r0((String) q0().D0.a.getValue());
    }

    public final void t0(mge mgeVar) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        if (this.C0 == null && mgeVar != null) {
            int iIndexOfChild = ((ViewGroup) getView()).indexOfChild(o0());
            TextView textView = new TextView(getContext());
            nte.o.b(textView, yq4.b);
            textView.setTextColor(km4.y0.r(textView).getText().b);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            float f = 12;
            layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), 0);
            textView.setLayoutParams(layoutParams);
            textView.setGravity(17);
            textView.setAlpha(0.0f);
            View view = getView();
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.addView(textView, iIndexOfChild + 1);
            }
            this.C0 = textView;
        }
        float f2 = mgeVar != null ? 1.0f : 0.0f;
        TextView textView2 = this.C0;
        if (textView2 != null) {
            textView2.setText(mgeVar != null ? mgeVar.a(getContext()) : null);
        }
        TextView textView3 = this.C0;
        if (textView3 == null || (viewPropertyAnimatorAnimate = textView3.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(200L)) == null || (viewPropertyAnimatorAlpha = duration.alpha(f2)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.start();
    }

    public ConfirmPhoneScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new lu7();
        this.b = sy6.d;
        Class<String> cls = String.class;
        this.c = new jr(cls, "screen:confirm_phone:verify_token");
        this.o = new jr(cls, "screen:confirm_phone:phone");
        this.X = new jr(Integer.class, "screen:confirm_phone:code_length");
        this.Y = new jj7(new hk2(29), (s16) null, 6);
        final int i = 0;
        this.Z = createViewModelLazy(rb3.class, new rh2(21, new s16(this) { // from class: cb3
            public final /* synthetic */ ConfirmPhoneScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ConfirmPhoneScreen confirmPhoneScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ConfirmPhoneScreen.G0;
                        confirmPhoneScreen.getClass();
                        k77[] k77VarArr2 = ConfirmPhoneScreen.G0;
                        k77 k77Var = k77VarArr2[2];
                        int iIntValue = ((Number) confirmPhoneScreen.X.a(confirmPhoneScreen)).intValue();
                        k77 k77Var2 = k77VarArr2[0];
                        String str = (String) confirmPhoneScreen.c.a(confirmPhoneScreen);
                        k77 k77Var3 = k77VarArr2[1];
                        String str2 = (String) confirmPhoneScreen.o.a(confirmPhoneScreen);
                        ko7 ko7Var = ko7.a;
                        ko7Var.getClass();
                        return new rb3(iIntValue, str, str2, new r7e(new ib7(4)), new r7e(new ib7(6)), new r7e(new ib7(5)), ko7Var.getAccessor().d(pae.class), ko7Var.getAccessor().d(ed3.class));
                    case 1:
                        k77[] k77VarArr3 = ConfirmPhoneScreen.G0;
                        return new sz6(confirmPhoneScreen.getRouter());
                    default:
                        k77[] k77VarArr4 = ConfirmPhoneScreen.G0;
                        return d8.u(confirmPhoneScreen.getContext(), utb.oneme_login_confirm_timer);
                }
            }
        }));
        final int i2 = 1;
        this.w0 = ez3.O(3, new s16(this) { // from class: cb3
            public final /* synthetic */ ConfirmPhoneScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ConfirmPhoneScreen confirmPhoneScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ConfirmPhoneScreen.G0;
                        confirmPhoneScreen.getClass();
                        k77[] k77VarArr2 = ConfirmPhoneScreen.G0;
                        k77 k77Var = k77VarArr2[2];
                        int iIntValue = ((Number) confirmPhoneScreen.X.a(confirmPhoneScreen)).intValue();
                        k77 k77Var2 = k77VarArr2[0];
                        String str = (String) confirmPhoneScreen.c.a(confirmPhoneScreen);
                        k77 k77Var3 = k77VarArr2[1];
                        String str2 = (String) confirmPhoneScreen.o.a(confirmPhoneScreen);
                        ko7 ko7Var = ko7.a;
                        ko7Var.getClass();
                        return new rb3(iIntValue, str, str2, new r7e(new ib7(4)), new r7e(new ib7(6)), new r7e(new ib7(5)), ko7Var.getAccessor().d(pae.class), ko7Var.getAccessor().d(ed3.class));
                    case 1:
                        k77[] k77VarArr3 = ConfirmPhoneScreen.G0;
                        return new sz6(confirmPhoneScreen.getRouter());
                    default:
                        k77[] k77VarArr4 = ConfirmPhoneScreen.G0;
                        return d8.u(confirmPhoneScreen.getContext(), utb.oneme_login_confirm_timer);
                }
            }
        });
        this.x0 = ko7.a.getAccessor().d(c70.class);
        this.y0 = viewBinding(jpb.oneme_login_confirm_description);
        this.z0 = viewBinding(jpb.oneme_login_confirm_timer);
        this.A0 = viewBinding(jpb.oneme_login_confirm_resend_code);
        this.B0 = viewBinding(jpb.oneme_login_confirm_sms_input);
        final int i3 = 2;
        this.D0 = ez3.O(3, new s16(this) { // from class: cb3
            public final /* synthetic */ ConfirmPhoneScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ConfirmPhoneScreen confirmPhoneScreen = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = ConfirmPhoneScreen.G0;
                        confirmPhoneScreen.getClass();
                        k77[] k77VarArr2 = ConfirmPhoneScreen.G0;
                        k77 k77Var = k77VarArr2[2];
                        int iIntValue = ((Number) confirmPhoneScreen.X.a(confirmPhoneScreen)).intValue();
                        k77 k77Var2 = k77VarArr2[0];
                        String str = (String) confirmPhoneScreen.c.a(confirmPhoneScreen);
                        k77 k77Var3 = k77VarArr2[1];
                        String str2 = (String) confirmPhoneScreen.o.a(confirmPhoneScreen);
                        ko7 ko7Var = ko7.a;
                        ko7Var.getClass();
                        return new rb3(iIntValue, str, str2, new r7e(new ib7(4)), new r7e(new ib7(6)), new r7e(new ib7(5)), ko7Var.getAccessor().d(pae.class), ko7Var.getAccessor().d(ed3.class));
                    case 1:
                        k77[] k77VarArr3 = ConfirmPhoneScreen.G0;
                        return new sz6(confirmPhoneScreen.getRouter());
                    default:
                        k77[] k77VarArr4 = ConfirmPhoneScreen.G0;
                        return d8.u(confirmPhoneScreen.getContext(), utb.oneme_login_confirm_timer);
                }
            }
        });
        this.F0 = hwf.t();
    }
}
