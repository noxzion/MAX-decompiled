package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import defpackage.ab8;
import defpackage.fn;
import defpackage.ka8;
import defpackage.pfa;
import defpackage.qb8;
import defpackage.zlb;

/* loaded from: classes.dex */
public class MediaRouteChooserDialogFragment extends DialogFragment {
    public final boolean F1 = false;
    public fn G1;
    public qb8 H1;

    public MediaRouteChooserDialogFragment() {
        this.v1 = true;
        Dialog dialog = this.A1;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        if (this.F1) {
            ab8 ab8Var = new ab8(e0());
            this.G1 = ab8Var;
            m1();
            ab8Var.h(this.H1);
        } else {
            ka8 ka8Var = new ka8(e0());
            this.G1 = ka8Var;
            m1();
            ka8Var.h(this.H1);
        }
        return this.G1;
    }

    public final void m1() {
        if (this.H1 == null) {
            Bundle bundle = this.Z;
            if (bundle != null) {
                Bundle bundle2 = bundle.getBundle("selector");
                qb8 qb8Var = null;
                if (bundle2 != null) {
                    qb8Var = new qb8(null, bundle2);
                } else {
                    qb8 qb8Var2 = qb8.c;
                }
                this.H1 = qb8Var;
            }
            if (this.H1 == null) {
                this.H1 = qb8.c;
            }
        }
    }

    @Override // androidx.fragment.app.a, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.W0 = true;
        fn fnVar = this.G1;
        if (fnVar == null) {
            return;
        }
        if (!this.F1) {
            ka8 ka8Var = (ka8) fnVar;
            ka8Var.getWindow().setLayout(pfa.p(ka8Var.getContext()), -2);
        } else {
            ab8 ab8Var = (ab8) fnVar;
            Context context = ab8Var.w0;
            ab8Var.getWindow().setLayout(!context.getResources().getBoolean(zlb.is_tablet) ? -1 : pfa.p(context), context.getResources().getBoolean(zlb.is_tablet) ? -2 : -1);
        }
    }
}
