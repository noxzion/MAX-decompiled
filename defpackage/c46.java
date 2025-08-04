package defpackage;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import one.me.sdk.gallery.view.NumericCheckButton;
import one.me.sdk.gallery.view.VideoInfoTextView;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class c46 extends ig7 {
    public final m66 X;

    public c46(m66 m66Var) {
        super(w04.l);
        this.X = m66Var;
    }

    @Override // defpackage.f6c
    public final int l(int i) {
        i56 i56Var = (i56) C(i);
        if (i56Var != null) {
            return i56Var.a;
        }
        return 0;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) throws NumberFormatException {
        wce wceVarE;
        int i2 = 3;
        int i3 = 1;
        n56 n56Var = (n56) b7cVar;
        i56 i56Var = (i56) C(i);
        if (i56Var == null) {
            return;
        }
        if ((n56Var instanceof m56) && (i56Var instanceof h56)) {
            m56 m56Var = (m56) n56Var;
            h56 h56Var = (h56) i56Var;
            yk7 yk7Var = h56Var.c;
            int i4 = yk7Var.A0;
            int i5 = ((i4 == 3) || i4 == 4) ? 0 : 8;
            VideoInfoTextView videoInfoTextView = m56Var.M0;
            videoInfoTextView.setVisibility(i5);
            int i6 = yk7Var.A0;
            if (i6 == 3) {
                videoInfoTextView.setText(videoInfoTextView.getContext().getString(cic.l1));
                videoInfoTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                videoInfoTextView.setVisibility(0);
            } else if (i6 == 4) {
                Context context = videoInfoTextView.getContext();
                int i7 = zhc.s0;
                if (videoInfoTextView.isInEditMode()) {
                    wceVarE = db4.e0;
                } else {
                    Context context2 = videoInfoTextView.getContext();
                    r7e r7eVar = wce.a0;
                    wceVarE = fja.E(context2);
                }
                Drawable drawableQ = js.q(i7, wceVarE.t, context);
                videoInfoTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableQ, (Drawable) null, (Drawable) null, (Drawable) null);
                if (drawableQ instanceof AnimationDrawable) {
                    videoInfoTextView.post(new rs8(drawableQ, 1));
                }
                String[] strArr = dhe.b;
                videoInfoTextView.setText(d8.a(h56Var.m));
                videoInfoTextView.setVisibility(0);
            }
            Context context3 = m56Var.a.getContext();
            ur6 ur6VarD = ur6.d(h56Var.l);
            ur6VarD.i = false;
            ur6VarD.o = Boolean.FALSE;
            ur6VarD.d = h56Var.d;
            int i8 = h56Var.k;
            if (i8 != 0) {
                ur6VarD.l = new mpa(i8, i3);
            }
            Uri uri = h56Var.g;
            if (uri != null) {
                ur6VarD.l = new qha(context3, uri);
            }
            tr6 tr6VarA = ur6VarD.a();
            int i9 = OneMeDraweeView.F0;
            m56Var.L0.o(tr6VarA, null);
            NumericCheckButton numericCheckButton = m56Var.K0;
            if (numericCheckButton != null) {
                if (h56Var.i) {
                    numericCheckButton.setEnabled(true);
                    numericCheckButton.setNumber(h56Var.h);
                } else {
                    numericCheckButton.setNumber(0);
                    numericCheckButton.setEnabled(false);
                }
                a24.Z(numericCheckButton, 300L, new eu5(i2, m56Var));
            }
        }
        a24.Z(n56Var.a, 300L, new fz2(this, i, i56Var, 2));
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        return i == 5 ? new k56(layoutInflaterFrom.inflate(t9a.b, viewGroup, false)) : new m56(layoutInflaterFrom.inflate(t9a.c, viewGroup, false), this.X);
    }
}
