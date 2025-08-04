package ru.ok.messages.views.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import defpackage.a06;
import defpackage.at7;
import defpackage.er6;
import defpackage.fr6;
import defpackage.jlc;
import defpackage.n10;
import defpackage.qcc;
import defpackage.tr6;
import defpackage.ywa;
import defpackage.z66;
import ru.ok.messages.media.mediabar.SimpleTransitionDraweeView;

/* loaded from: classes2.dex */
public class VideoThumbnailView extends SimpleTransitionDraweeView {
    public n10 B0;
    public final qcc C0;
    public int D0;
    public int E0;

    public VideoThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.C0 = new qcc();
    }

    private void setPlaceHolderDrawable(Drawable drawable) {
        z66 z66Var = new z66(getResources());
        jlc jlcVar = jlc.g;
        z66Var.l = jlcVar;
        z66Var.d = drawable;
        z66Var.e = jlcVar;
        setHierarchy(z66Var.a());
    }

    private void setPlaceHolderFromVideo(n10 n10Var) {
        Uri uriX = at7.x(n10Var.d);
        if (uriX != null) {
            setPlaceHolderUri(uriX);
        }
    }

    private void setPlaceHolderUri(Uri uri) {
        z66 z66Var = new z66(getResources());
        z66Var.l = jlc.g;
        z66Var.b = 0;
        setHierarchy(z66Var.a());
        ywa ywaVar = a06.a.get();
        ywaVar.g = this.C0;
        ywaVar.l = getController();
        setController(ywaVar.a());
        tr6 tr6VarA = tr6.a(uri);
        qcc qccVar = this.C0;
        fr6 fr6VarU = a06.u();
        fr6VarU.getClass();
        qccVar.a(new er6(fr6VarU, tr6VarA, null));
    }

    public final void n(n10 n10Var, Drawable drawable) {
        this.B0 = n10Var;
        if (n10Var == null && drawable == null) {
            setController(null);
        } else if (drawable == null) {
            setPlaceHolderFromVideo(n10Var);
        } else {
            setPlaceHolderDrawable(drawable);
        }
    }

    public final void o(n10 n10Var, Uri uri) {
        this.B0 = n10Var;
        if (n10Var == null && uri == null) {
            setController(null);
        } else if (uri == null) {
            setPlaceHolderFromVideo(n10Var);
        } else {
            setPlaceHolderUri(uri);
        }
    }

    @Override // defpackage.on4, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.B0 == null || View.MeasureSpec.getMode(i2) == 1073741824) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.D0;
        if (i3 <= 0) {
            i3 = this.B0.e;
        }
        int i4 = this.E0;
        if (i4 <= 0) {
            i4 = this.B0.f;
        }
        int[] iArrS = at7.s(size, size2, i3, i4);
        setMeasuredDimension(iArrS[0], iArrS[1]);
    }
}
