package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import ru.ok.messages.views.widgets.SquareFrameLayout;
import ru.ok.messages.views.widgets.VideoInfoTextView;

/* loaded from: classes2.dex */
public final class td2 extends SquareFrameLayout implements mhe {
    public final ColorDrawable a;
    public final OneMeDraweeView b;
    public final t97 c;

    public td2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ColorDrawable colorDrawable = new ColorDrawable(km4.y0.r(this).b().h);
        this.a = colorDrawable;
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        oneMeDraweeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        oneMeDraweeView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        z66 z66Var = new z66(oneMeDraweeView.getResources());
        z66Var.d = colorDrawable;
        oneMeDraweeView.setHierarchy(z66Var.a());
        this.b = oneMeDraweeView;
        this.c = ez3.O(3, new x2(context, 20, this));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(oneMeDraweeView);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.setColor(pdaVar.b().h);
    }

    public final void setItem(qh8 qh8Var) {
        Uri uri;
        tr6 tr6VarA;
        wce wceVarE;
        if (qh8Var.y0 || (uri = qh8Var.o) == null) {
            tr6VarA = null;
        } else {
            ur6 ur6VarD = ur6.d(uri);
            ur6VarD.i = true;
            tr6VarA = ur6VarD.a();
        }
        Uri uri2 = qh8Var.x0;
        tr6 tr6VarA2 = uri2 != null ? ur6.d(uri2).a() : null;
        OneMeDraweeView oneMeDraweeView = this.b;
        oneMeDraweeView.setBackground(null);
        oneMeDraweeView.o(tr6VarA, tr6VarA2);
        int iT = hr1.t(qh8Var.X);
        t97 t97Var = this.c;
        if (iT == 0) {
            if (t97Var.a()) {
                ((VideoInfoTextView) t97Var.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        if (iT != 1) {
            if (iT != 2) {
                throw new NoWhenBranchMatchedException();
            }
            VideoInfoTextView videoInfoTextView = (VideoInfoTextView) t97Var.getValue();
            videoInfoTextView.setText(videoInfoTextView.getContext().getString(cic.l1));
            videoInfoTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            videoInfoTextView.setVisibility(0);
            videoInfoTextView.setVisibility(0);
            return;
        }
        VideoInfoTextView videoInfoTextView2 = (VideoInfoTextView) t97Var.getValue();
        Long l = qh8Var.Y;
        long jLongValue = l != null ? l.longValue() : 0L;
        Context context = videoInfoTextView2.getContext();
        int i = zhc.s0;
        if (videoInfoTextView2.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context2 = videoInfoTextView2.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context2);
        }
        gp0.D(js.q(i, wceVarE.t, context), null, null, null, videoInfoTextView2);
        String[] strArr = dhe.b;
        videoInfoTextView2.setText(d8.a(jLongValue));
        videoInfoTextView2.setVisibility(0);
        videoInfoTextView2.setVisibility(0);
    }
}
