package androidx.biometric;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.b;
import defpackage.apb;
import defpackage.cm0;
import defpackage.ex;
import defpackage.fzd;
import defpackage.gtb;
import defpackage.h2g;
import defpackage.m7c;
import defpackage.pc;
import defpackage.re;
import defpackage.rrb;
import defpackage.stf;
import defpackage.tc;
import defpackage.uc;
import defpackage.vb9;
import defpackage.wg5;
import defpackage.yg5;

/* loaded from: classes.dex */
public class FingerprintDialogFragment extends DialogFragment {
    public final Handler F1 = new Handler(Looper.getMainLooper());
    public final re G1 = new re(21, this);
    public BiometricViewModel H1;
    public int I1;
    public int J1;
    public ImageView K1;
    public TextView L1;

    @Override // androidx.fragment.app.a
    public final void I0() {
        this.W0 = true;
        this.F1.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.a
    public final void L0() {
        this.W0 = true;
        BiometricViewModel biometricViewModel = this.H1;
        biometricViewModel.t = 0;
        biometricViewModel.h(1);
        this.H1.g(i0(gtb.fingerprint_dialog_touch_sensor));
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        int i;
        tc tcVar = new tc(V0());
        ex exVar = this.H1.c;
        tcVar.setTitle(exVar != null ? (CharSequence) exVar.o : null);
        View viewInflate = LayoutInflater.from(tcVar.getContext()).inflate(rrb.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(apb.fingerprint_subtitle);
        if (textView != null) {
            this.H1.getClass();
            if (TextUtils.isEmpty(null)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText((CharSequence) null);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(apb.fingerprint_description);
        if (textView2 != null) {
            ex exVar2 = this.H1.c;
            CharSequence charSequence = exVar2 != null ? (CharSequence) exVar2.X : null;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence);
            }
        }
        this.K1 = (ImageView) viewInflate.findViewById(apb.fingerprint_icon);
        this.L1 = (TextView) viewInflate.findViewById(apb.fingerprint_error);
        BiometricViewModel biometricViewModel = this.H1;
        ex exVar3 = biometricViewModel.c;
        if (exVar3 != null) {
            stf stfVar = biometricViewModel.d;
            i = exVar3.c;
            if (i == 0) {
                i = stfVar != null ? 15 : 255;
            }
        } else {
            i = 0;
        }
        CharSequence charSequenceI0 = h2g.p(i) ? i0(gtb.confirm_device_credential_password) : this.H1.e();
        cm0 cm0Var = new cm0(this);
        pc pcVar = tcVar.a;
        pcVar.i = charSequenceI0;
        pcVar.j = cm0Var;
        tcVar.setView(viewInflate);
        uc ucVarCreate = tcVar.create();
        ucVarCreate.setCanceledOnTouchOutside(false);
        return ucVarCreate;
    }

    public final int m1(int i) throws Resources.NotFoundException {
        Context contextE0 = e0();
        b bVarC0 = c0();
        if (contextE0 == null || bVarC0 == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        contextE0.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = bVarC0.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        BiometricViewModel biometricViewModel = this.H1;
        if (biometricViewModel.s == null) {
            biometricViewModel.s = new vb9();
        }
        BiometricViewModel.j(biometricViewModel.s, Boolean.TRUE);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        b bVarC0 = c0();
        if (bVarC0 != null) {
            BiometricViewModel biometricViewModel = (BiometricViewModel) new fzd(bVarC0).a(m7c.a(BiometricViewModel.class));
            this.H1 = biometricViewModel;
            if (biometricViewModel.u == null) {
                biometricViewModel.u = new vb9();
            }
            biometricViewModel.u.e(this, new wg5(this, 0));
            BiometricViewModel biometricViewModel2 = this.H1;
            if (biometricViewModel2.v == null) {
                biometricViewModel2.v = new vb9();
            }
            biometricViewModel2.v.e(this, new wg5(this, 1));
        }
        this.I1 = m1(yg5.a());
        this.J1 = m1(R.attr.textColorSecondary);
    }
}
