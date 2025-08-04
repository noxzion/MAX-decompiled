package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import defpackage.am7;
import defpackage.b7c;
import defpackage.fc8;
import defpackage.gmb;
import defpackage.hq3;
import defpackage.jb8;
import defpackage.jsc;
import defpackage.um4;
import defpackage.xb8;
import defpackage.znb;

/* loaded from: classes.dex */
public abstract class e extends b7c {
    public xb8 J0;
    public final ImageButton K0;
    public final MediaRouteVolumeSlider L0;
    public final /* synthetic */ jb8 M0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(jb8 jb8Var, View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        int iA;
        int iA2;
        super(view);
        this.M0 = jb8Var;
        this.K0 = imageButton;
        this.L0 = mediaRouteVolumeSlider;
        Context context = jb8Var.C0;
        int i = znb.mr_cast_mute_button;
        int i2 = fc8.a;
        Drawable drawableN = am7.n(context, i);
        if (fc8.i(context)) {
            um4.g(drawableN, hq3.a(context, fc8.a));
        }
        imageButton.setImageDrawable(drawableN);
        Context context2 = jb8Var.C0;
        if (fc8.i(context2)) {
            iA = hq3.a(context2, gmb.mr_cast_progressbar_progress_and_thumb_light);
            iA2 = hq3.a(context2, gmb.mr_cast_progressbar_background_light);
        } else {
            iA = hq3.a(context2, gmb.mr_cast_progressbar_progress_and_thumb_dark);
            iA2 = hq3.a(context2, gmb.mr_cast_progressbar_background_dark);
        }
        mediaRouteVolumeSlider.a(iA, iA2);
    }

    public final void A(xb8 xb8Var) {
        this.J0 = xb8Var;
        int i = xb8Var.o;
        boolean z = i == 0;
        ImageButton imageButton = this.K0;
        imageButton.setActivated(z);
        imageButton.setOnClickListener(new jsc(7, this));
        xb8 xb8Var2 = this.J0;
        MediaRouteVolumeSlider mediaRouteVolumeSlider = this.L0;
        mediaRouteVolumeSlider.setTag(xb8Var2);
        mediaRouteVolumeSlider.setMax(xb8Var.p);
        mediaRouteVolumeSlider.setProgress(i);
        mediaRouteVolumeSlider.setOnSeekBarChangeListener(this.M0.J0);
    }

    public final void B(boolean z) {
        ImageButton imageButton = this.K0;
        if (imageButton.isActivated() == z) {
            return;
        }
        imageButton.setActivated(z);
        jb8 jb8Var = this.M0;
        if (z) {
            jb8Var.M0.put(this.J0.c, Integer.valueOf(this.L0.getProgress()));
        } else {
            jb8Var.M0.remove(this.J0.c);
        }
    }
}
