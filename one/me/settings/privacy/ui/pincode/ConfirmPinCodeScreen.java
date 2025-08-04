package one.me.settings.privacy.ui.pincode;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.hva;
import defpackage.ik5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.mqb;
import defpackage.n0c;
import defpackage.ob7;
import defpackage.oub;
import defpackage.rh2;
import defpackage.rnc;
import defpackage.sb3;
import defpackage.sy6;
import defpackage.t97;
import defpackage.tb3;
import defpackage.ub3;
import defpackage.vb3;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.zb3;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/settings/privacy/ui/pincode/ConfirmPinCodeScreen;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "hash", "(Ljava/lang/String;)V", "settings-privacy_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ConfirmPinCodeScreen extends Widget {
    public static final /* synthetic */ k77[] Y = {new khb(ConfirmPinCodeScreen.class, "hash", "getHash()Ljava/lang/String;", 0), wn6.e(m7c.a, ConfirmPinCodeScreen.class, "pinCodeView", "getPinCodeView()Lone/me/settings/privacy/ui/pincode/PinCodeView;", 0)};
    public final n0c X;
    public final jr a;
    public final t97 b;
    public final jj7 c;
    public final sy6 o;

    public ConfirmPinCodeScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(String.class, "confirm_pin_code:hash");
        this.b = createViewModelLazy(zb3.class, new rh2(22, new sb3(this, 1)));
        this.c = new jj7(mnc.SETTINGS_PRIVACY_ACCEPT_PINCODE);
        this.o = sy6.d;
        this.X = viewBinding(mqb.oneme_settings_privacy_setup_pin_code_root_view);
    }

    public static final hva l0(ConfirmPinCodeScreen confirmPinCodeScreen) {
        confirmPinCodeScreen.getClass();
        return (hva) confirmPinCodeScreen.X.T0(confirmPinCodeScreen, Y[1]);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.o;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        hva hvaVar = new hva(viewGroup.getContext());
        hvaVar.setId(mqb.oneme_settings_privacy_setup_pin_code_root_view);
        hvaVar.setListener((zb3) this.b.getValue());
        hvaVar.setTitle(oub.oneme_settings_privacy_onboarding_re_enter_pin_code);
        hvaVar.setLocked(true);
        hvaVar.setOnBackPress(new sb3(this, 0));
        return hvaVar;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t97 t97Var = this.b;
        ik5 ik5Var = ((zb3) t97Var.getValue()).w0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(ik5Var, getViewLifecycleOwner().R(), ob7Var), new tb3(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((zb3) t97Var.getValue()).z0, getViewLifecycleOwner().R(), ob7Var), new ub3(2, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((zb3) t97Var.getValue()).y0, getViewLifecycleOwner().R(), ob7Var), new vb3(null, this), 5), getViewLifecycleScope());
    }

    public ConfirmPinCodeScreen(String str) {
        this(jjd.j(new wia("confirm_pin_code:hash", str)));
    }
}
