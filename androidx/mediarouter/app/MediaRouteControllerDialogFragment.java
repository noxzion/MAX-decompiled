package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.res.Configuration;
import androidx.fragment.app.DialogFragment;
import defpackage.fn;
import defpackage.jb8;
import defpackage.qb8;

/* loaded from: classes.dex */
public class MediaRouteControllerDialogFragment extends DialogFragment {
    public final boolean F1 = false;
    public fn G1;
    public qb8 H1;

    public MediaRouteControllerDialogFragment() {
        this.v1 = true;
        Dialog dialog = this.A1;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void O0() {
        super.O0();
        fn fnVar = this.G1;
        if (fnVar == null || this.F1) {
            return;
        }
        ((d) fnVar).j(false);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        if (this.F1) {
            jb8 jb8Var = new jb8(e0());
            this.G1 = jb8Var;
            jb8Var.j(this.H1);
        } else {
            this.G1 = new d(e0());
        }
        return this.G1;
    }

    @Override // androidx.fragment.app.a, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.W0 = true;
        fn fnVar = this.G1;
        if (fnVar != null) {
            if (this.F1) {
                ((jb8) fnVar).k();
            } else {
                ((d) fnVar).s();
            }
        }
    }
}
