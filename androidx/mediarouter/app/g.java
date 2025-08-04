package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import defpackage.am7;
import defpackage.fc8;
import defpackage.gob;
import defpackage.hb8;
import defpackage.hq3;
import defpackage.jb8;
import defpackage.jsc;
import defpackage.lb8;
import defpackage.tmb;
import defpackage.um4;
import defpackage.x3a;
import defpackage.xb8;
import defpackage.znb;

/* loaded from: classes.dex */
public final class g extends e {
    public final View N0;
    public final ImageView O0;
    public final ProgressBar P0;
    public final TextView Q0;
    public final RelativeLayout R0;
    public final CheckBox S0;
    public final float T0;
    public final int U0;
    public final jsc V0;
    public final /* synthetic */ hb8 W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(hb8 hb8Var, View view) throws Resources.NotFoundException {
        super(hb8Var.B0, view, (ImageButton) view.findViewById(gob.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(gob.mr_cast_volume_slider));
        this.W0 = hb8Var;
        this.V0 = new jsc(9, this);
        this.N0 = view;
        this.O0 = (ImageView) view.findViewById(gob.mr_cast_route_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(gob.mr_cast_route_progress_bar);
        this.P0 = progressBar;
        this.Q0 = (TextView) view.findViewById(gob.mr_cast_route_name);
        this.R0 = (RelativeLayout) view.findViewById(gob.mr_cast_volume_layout);
        CheckBox checkBox = (CheckBox) view.findViewById(gob.mr_cast_checkbox);
        this.S0 = checkBox;
        jb8 jb8Var = hb8Var.B0;
        Context context = jb8Var.C0;
        Drawable drawableN = am7.n(context, znb.mr_cast_checkbox);
        if (fc8.i(context)) {
            um4.g(drawableN, hq3.a(context, fc8.a));
        }
        checkBox.setButtonDrawable(drawableN);
        fc8.j(jb8Var.C0, progressBar);
        this.T0 = fc8.d(jb8Var.C0);
        Resources resources = jb8Var.C0.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(tmb.mr_dynamic_dialog_row_height, typedValue, true);
        this.U0 = (int) typedValue.getDimension(displayMetrics);
    }

    public final boolean D(xb8 xb8Var) {
        if (xb8Var.g()) {
            return true;
        }
        x3a x3aVarB = this.W0.B0.x0.b(xb8Var);
        if (x3aVarB != null) {
            lb8 lb8Var = (lb8) x3aVarB.b;
            if ((lb8Var != null ? lb8Var.b : 1) == 3) {
                return true;
            }
        }
        return false;
    }

    public final void F(boolean z, boolean z2) {
        CheckBox checkBox = this.S0;
        checkBox.setEnabled(false);
        this.N0.setEnabled(false);
        checkBox.setChecked(z);
        if (z) {
            this.O0.setVisibility(4);
            this.P0.setVisibility(0);
        }
        if (z2) {
            this.W0.C(this.R0, z ? this.U0 : 0);
        }
    }
}
