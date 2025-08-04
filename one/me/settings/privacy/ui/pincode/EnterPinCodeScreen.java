package one.me.settings.privacy.ui.pincode;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.ez4;
import defpackage.fz4;
import defpackage.gz4;
import defpackage.hva;
import defpackage.iz4;
import defpackage.jj7;
import defpackage.k77;
import defpackage.khb;
import defpackage.l05;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.mqb;
import defpackage.n0c;
import defpackage.ob7;
import defpackage.oub;
import defpackage.rh2;
import defpackage.rnc;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.wx3;
import defpackage.xd3;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.settings.privacy.ui.pincode.EnterPinCodeScreen;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lone/me/settings/privacy/ui/pincode/EnterPinCodeScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "dz4", "settings-privacy_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class EnterPinCodeScreen extends Widget {
    public static final /* synthetic */ k77[] X;
    public final sy6 a;
    public final jj7 b;
    public final t97 c;
    public final n0c o;

    static {
        khb khbVar = new khb(EnterPinCodeScreen.class, "pinCodeView", "getPinCodeView()Lone/me/settings/privacy/ui/pincode/PinCodeView;", 0);
        m7c.a.getClass();
        X = new k77[]{khbVar};
    }

    public EnterPinCodeScreen() {
        super(null, 0, 3, null);
        this.a = sy6.d;
        this.b = new jj7(mnc.SETTINGS_PRIVACY_INSERT_PINCODE);
        this.c = createViewModelLazy(iz4.class, new rh2(27, new xd3(23)));
        this.o = viewBinding(mqb.oneme_settings_privacy_enter_pin_code_root);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        hva hvaVar = new hva(viewGroup.getContext());
        hvaVar.setId(mqb.oneme_settings_privacy_enter_pin_code_root);
        hvaVar.setListener((iz4) this.c.getValue());
        hvaVar.setTitle(oub.oneme_settings_privacy_enter_pin_code_title);
        hvaVar.setDescription(Integer.valueOf(oub.oneme_settings_privacy_enter_pin_code_description));
        hvaVar.setLocked(true);
        final int i = 0;
        hvaVar.setOnBackPress(new s16(this) { // from class: cz4
            public final /* synthetic */ EnterPinCodeScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                jue jueVar = jue.a;
                EnterPinCodeScreen enterPinCodeScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = EnterPinCodeScreen.X;
                        bm3.r(enterPinCodeScreen.getView());
                        ex9 onBackPressedDispatcher = enterPinCodeScreen.getOnBackPressedDispatcher();
                        if (onBackPressedDispatcher != null) {
                            onBackPressedDispatcher.d();
                            break;
                        }
                        break;
                    default:
                        k77[] k77VarArr2 = EnterPinCodeScreen.X;
                        iz4 iz4Var = (iz4) enterPinCodeScreen.c.getValue();
                        if (!iz4Var.x0) {
                            taf.o(iz4Var.Z, jueVar);
                            break;
                        }
                        break;
                }
                return jueVar;
            }
        });
        final int i2 = 1;
        hvaVar.setForgotPinCodeClickListener(new s16(this) { // from class: cz4
            public final /* synthetic */ EnterPinCodeScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                jue jueVar = jue.a;
                EnterPinCodeScreen enterPinCodeScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = EnterPinCodeScreen.X;
                        bm3.r(enterPinCodeScreen.getView());
                        ex9 onBackPressedDispatcher = enterPinCodeScreen.getOnBackPressedDispatcher();
                        if (onBackPressedDispatcher != null) {
                            onBackPressedDispatcher.d();
                            break;
                        }
                        break;
                    default:
                        k77[] k77VarArr2 = EnterPinCodeScreen.X;
                        iz4 iz4Var = (iz4) enterPinCodeScreen.c.getValue();
                        if (!iz4Var.x0) {
                            taf.o(iz4Var.Z, jueVar);
                            break;
                        }
                        break;
                }
                return jueVar;
            }
        });
        return hvaVar;
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        bm3.r(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t97 t97Var = this.c;
        l05 l05Var = ((iz4) t97Var.getValue()).X;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new ez4(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((iz4) t97Var.getValue()).Y, getViewLifecycleOwner().R(), ob7Var), new fz4(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((iz4) t97Var.getValue()).Z, getViewLifecycleOwner().R(), ob7Var), new gz4(null, this), 5), getViewLifecycleScope());
    }
}
