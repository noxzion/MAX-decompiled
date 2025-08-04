package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class dgc extends ConstraintLayout {
    public static final /* synthetic */ k77[] W0 = {new hc9(dgc.class, "mode", "getMode()Lone/me/calls/ui/view/RoundButtonView$Companion$ButtonStyle;"), c3d.g(m7c.a, dgc.class, "shape", "getShape()Lone/me/calls/ui/view/RoundButtonView$Companion$ButtonShape;"), new hc9(dgc.class, "imageSize", "getImageSize()Lone/me/calls/ui/view/RoundButtonView$Companion$IconSize;")};
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final t97 N0;
    public final t97 O0;
    public agc P0;
    public final t97 Q0;
    public final t97 R0;
    public final t97 S0;
    public final cgc T0;
    public final cgc U0;
    public final cgc V0;

    public dgc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = ez3.O(3, new t2a(context, 21));
        this.L0 = ez3.O(3, new t2a(context, 22));
        this.M0 = ez3.O(3, new t2a(context, 23));
        this.N0 = ez3.O(3, new t2a(context, 24));
        this.O0 = ez3.O(3, new t2a(context, 25));
        this.Q0 = ez3.O(3, new k6b(29));
        this.R0 = ez3.O(3, new u5b(15, this));
        this.S0 = ez3.O(3, new vfc(0));
        this.T0 = new cgc(this, 0);
        this.U0 = new cgc(this, 1);
        float f = 52;
        this.V0 = new cgc(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)), this);
        addView(getIconView(), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        addView(getStubCounterView());
        addView(getStubTitleView());
        a24.Z(this, 300L, new wfc(0, this));
        C();
        bf3 bf3VarP = a06.p(this);
        int id = getIconView().getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, getStubCounterView().getId(), 6);
        bf3VarP.d(id, 4, getStubTitleView().getId(), 3);
        int id2 = getStubCounterView().getId();
        bf3VarP.d(id2, 3, getIconView().getId(), 3);
        bf3VarP.d(id2, 6, getIconView().getId(), 7);
        bf3VarP.d(id2, 4, getIconView().getId(), 4);
        bf3VarP.d(id2, 7, 0, 7);
        int id3 = getStubTitleView().getId();
        bf3VarP.d(id3, 3, getIconView().getId(), 4);
        hr1.q(8, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        bf3VarP.a(this);
    }

    private final int getContrastColor() {
        return -868664768;
    }

    private final TextView getCounterView() {
        return (TextView) this.N0.getValue();
    }

    private final ShapeDrawable getCurrentShape() {
        int i = bgc.$EnumSwitchMapping$0[getShape().ordinal()];
        if (i == 1) {
            return getShapeOvalDrawable();
        }
        if (i == 2) {
            return getShapeRectDrawable();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final float[] getICON_BG_RADIUS() {
        return (float[]) this.Q0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getIconView() {
        return (ImageView) this.M0.getValue();
    }

    private final int getInactiveColor() {
        qda.f.b.getClass();
        return -1552977290;
    }

    private final int getNegativeColor() {
        return qda.c.a.e;
    }

    private final int getNeutralColor() {
        return qda.c.a.g;
    }

    private final int getPositiveColor() {
        return qda.c.a.k;
    }

    private final int getSelectedColor() {
        return qda.f.a.b;
    }

    private final ShapeDrawable getShapeOvalDrawable() {
        return (ShapeDrawable) this.S0.getValue();
    }

    private final ShapeDrawable getShapeRectDrawable() {
        return (ShapeDrawable) this.R0.getValue();
    }

    private final ViewStub getStubCounterView() {
        return (ViewStub) this.K0.getValue();
    }

    private final ViewStub getStubTitleView() {
        return (ViewStub) this.L0.getValue();
    }

    private final int getThemedColor() {
        qda.c.a.getClass();
        return -16745729;
    }

    private final TextView getTitleView() {
        return (TextView) this.O0.getValue();
    }

    public static ShapeDrawable w(dgc dgcVar) {
        return new ShapeDrawable(new RoundRectShape(dgcVar.getICON_BG_RADIUS(), null, null));
    }

    public final void A(Drawable drawable, int i) {
        getIconView().setImageDrawable(drawable);
        getIconView().setImageTintList(ColorStateList.valueOf(i));
    }

    public final void C() {
        Integer numValueOf;
        RippleDrawable rippleDrawable;
        switch (getMode().ordinal()) {
            case 0:
                numValueOf = Integer.valueOf(getNeutralColor());
                break;
            case 1:
                numValueOf = Integer.valueOf(getPositiveColor());
                break;
            case 2:
                numValueOf = Integer.valueOf(getNegativeColor());
                break;
            case 3:
                numValueOf = Integer.valueOf(getSelectedColor());
                break;
            case 4:
                numValueOf = Integer.valueOf(getContrastColor());
                break;
            case 5:
                numValueOf = Integer.valueOf(getInactiveColor());
                break;
            case 6:
                numValueOf = Integer.valueOf(getThemedColor());
                break;
            case 7:
                numValueOf = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ImageView iconView = getIconView();
        if (numValueOf != null) {
            int i = qda.f.a.b;
            ShapeDrawable currentShape = getCurrentShape();
            currentShape.getPaint().setColor(numValueOf.intValue());
            rippleDrawable = new RippleDrawable(ColorStateList.valueOf(i), currentShape, null);
        } else {
            int i2 = km4.y0.r(this).c().a.f;
            ShapeDrawable currentShape2 = getCurrentShape();
            currentShape2.getPaint().setColor(-1);
            rippleDrawable = new RippleDrawable(ColorStateList.valueOf(i2), null, currentShape2);
        }
        iconView.setBackground(rippleDrawable);
    }

    public final zfc getImageSize() {
        k77 k77Var = W0[2];
        return (zfc) this.V0.b;
    }

    public final yfc getMode() {
        k77 k77Var = W0[0];
        return (yfc) this.T0.b;
    }

    public final xfc getShape() {
        k77 k77Var = W0[1];
        return (xfc) this.U0.b;
    }

    public final void setAccessibility(mge mgeVar) {
        getIconView().setContentDescription(mgeVar != null ? mgeVar.a(getContext()) : null);
    }

    public final void setButtonPadding(int i) {
        me4.o(i, dh4.c().getDisplayMetrics().density, getIconView());
    }

    public final void setIcon(Drawable drawable) {
        getIconView().setImageDrawable(drawable);
    }

    public final void setIconTint(int i) {
        getIconView().setImageTintList(ColorStateList.valueOf(i));
    }

    public final void setImageSize(zfc zfcVar) {
        this.V0.o1(this, W0[2], zfcVar);
    }

    public final void setListener(agc agcVar) {
        this.P0 = agcVar;
    }

    public final void setMode(yfc yfcVar) {
        this.T0.o1(this, W0[0], yfcVar);
    }

    public final void setShape(xfc xfcVar) {
        this.U0.o1(this, W0[1], xfcVar);
    }

    public final void setText(String str) {
        if (ek8.K(getStubCounterView()) || !(str == null || h0e.c0(str))) {
            ek8.I(getStubCounterView(), getCounterView(), null);
            getCounterView().setText(str);
            getCounterView().setVisibility((str == null || h0e.c0(str)) ^ true ? 0 : 8);
        }
    }

    public final void setTextColor(int i) {
        getCounterView().setTextColor(i);
    }

    public final void setTitle(mge mgeVar) {
        if (ek8.K(getStubTitleView()) || mgeVar != null) {
            ek8.I(getStubTitleView(), getTitleView(), null);
            getTitleView().setText(mgeVar != null ? mgeVar.a(getContext()) : null);
            getTitleView().setVisibility(mgeVar != null ? 0 : 8);
        }
    }

    public final void y(int i, int i2) {
        getIconView().setImageResource(i);
        getIconView().setImageTintList(ColorStateList.valueOf(i2));
    }

    public final void setAccessibility(Integer num) {
        String string;
        ImageView iconView = getIconView();
        if (num != null) {
            string = getContext().getString(num.intValue());
        } else {
            string = null;
        }
        iconView.setContentDescription(string);
    }

    public final void setAccessibility(String str) {
        getIconView().setContentDescription(str);
    }
}
