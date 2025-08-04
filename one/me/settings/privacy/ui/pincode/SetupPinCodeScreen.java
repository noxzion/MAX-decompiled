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
import defpackage.mnc;
import defpackage.mqb;
import defpackage.nya;
import defpackage.ob7;
import defpackage.oub;
import defpackage.rnc;
import defpackage.sy6;
import defpackage.t97;
import defpackage.vfc;
import defpackage.w9d;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.y9d;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/settings/privacy/ui/pincode/SetupPinCodeScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "settings-privacy_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class SetupPinCodeScreen extends Widget {
    public static final /* synthetic */ int o = 0;
    public final t97 a;
    public final jj7 b;
    public final sy6 c;

    public SetupPinCodeScreen() {
        super(null, 0, 3, null);
        this.a = createViewModelLazy(y9d.class, new wq9(28, new vfc(21)));
        this.b = new jj7(mnc.SETTINGS_PRIVACY_NEW_PINCODE);
        this.c = sy6.d;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        hva hvaVar = new hva(viewGroup.getContext());
        hvaVar.setId(mqb.oneme_settings_privacy_setup_pin_code_root_view);
        hvaVar.setListener((y9d) this.a.getValue());
        hvaVar.setTitle(oub.oneme_settings_privacy_onboarding_come_up_pin_code);
        hvaVar.setLocked(false);
        hvaVar.setOnBackPress(new nya(hvaVar, 16, this));
        return hvaVar;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ez3.N(new ck5(wx3.e(new ik5(((y9d) this.a.getValue()).X, 2), getViewLifecycleOwner().R(), ob7.o), new w9d(2, null), 5), getViewLifecycleScope());
    }
}
