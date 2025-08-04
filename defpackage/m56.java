package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import one.me.sdk.gallery.view.NumericCheckButton;
import one.me.sdk.gallery.view.VideoInfoTextView;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class m56 extends n56 {
    public final m66 J0;
    public NumericCheckButton K0;
    public final OneMeDraweeView L0;
    public final VideoInfoTextView M0;

    public m56(View view, m66 m66Var) {
        wce wceVarE;
        wce wceVarE2;
        super(view);
        this.J0 = m66Var;
        OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) view.findViewById(s9a.e);
        this.L0 = oneMeDraweeView;
        ViewStub viewStub = (ViewStub) view.findViewById(s9a.c);
        this.M0 = (VideoInfoTextView) view.findViewById(s9a.f);
        Drawable drawableB = gq3.b(view.getContext(), zhc.C);
        if (view.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = view.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        drawableB.setTint(n1g.c0(wceVarE.w, 0.3f));
        y66 y66Var = (y66) oneMeDraweeView.getHierarchy();
        if (y66Var != null) {
            y66Var.i(drawableB, 1);
        }
        if (view.isInEditMode()) {
            wceVarE2 = db4.e0;
        } else {
            Context context2 = view.getContext();
            r7e r7eVar2 = wce.a0;
            wceVarE2 = fja.E(context2);
        }
        oneMeDraweeView.setBackgroundColor(wceVarE2.H);
        if (m66Var.b.c) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: l56
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view2) {
                    View viewFindViewById = view2.findViewById(s9a.b);
                    NumericCheckButton numericCheckButton = (NumericCheckButton) view2.findViewById(s9a.a);
                    m56 m56Var = this.a;
                    m56Var.K0 = numericCheckButton;
                    int iX = a24.X(10 * m56Var.a.getContext().getResources().getDisplayMetrics().density);
                    if (viewFindViewById == null) {
                        return;
                    }
                    viewFindViewById.post(new a93(numericCheckButton, iX, iX, iX, iX, viewFindViewById, 1));
                }
            });
            viewStub.inflate();
        }
    }
}
