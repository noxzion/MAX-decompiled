package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class sm1 extends ConstraintLayout implements mhe, ak1 {
    public static final /* synthetic */ k77[] p1 = {new hc9(sm1.class, "mode", "getMode()Lone/me/calls/ui/view/CallUserView$Mode;"), c3d.g(m7c.a, sm1.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;")};
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final t97 N0;
    public final t97 O0;
    public final GestureDetector P0;
    public final mz9 Q0;
    public final TextView R0;
    public final dgc S0;
    public s16 T0;
    public s16 U0;
    public final t97 V0;
    public final t97 W0;
    public final t97 X0;
    public final t97 Y0;
    public final ViewStub Z0;
    public final ViewStub a1;
    public final ViewStub b1;
    public final ViewStub c1;
    public final r7e d1;
    public final t97 e1;
    public pm1 f1;
    public Boolean g1;
    public Boolean h1;
    public Boolean i1;
    public CharSequence j1;
    public ize k1;
    public le1 l1;
    public hze m1;
    public final rm1 n1;
    public final rm1 o1;

    public sm1(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = ez3.O(3, new di1(17));
        final int i = 0;
        this.L0 = ez3.O(3, new s16() { // from class: om1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return sm1.y(context, this);
                    case 1:
                        return sm1.A(context, this);
                    case 2:
                        return sm1.B(context, this);
                    default:
                        an1 an1Var = new an1(context);
                        an1Var.setLayoutParams(new re3(-1, -1));
                        kjd.U(an1Var, false);
                        sm1 sm1Var = this;
                        an1Var.setListener(new rgc(19, sm1Var));
                        an1Var.setVideoLayoutUpdatesControllerProvider(new mm1(sm1Var, 1));
                        return an1Var;
                }
            }
        });
        this.M0 = ez3.O(3, new b5(context, 21));
        this.N0 = ez3.O(3, new b5(context, 22));
        this.O0 = ez3.O(3, new b5(context, 23));
        final int i2 = 1;
        this.V0 = ez3.O(3, new s16() { // from class: om1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return sm1.y(context, this);
                    case 1:
                        return sm1.A(context, this);
                    case 2:
                        return sm1.B(context, this);
                    default:
                        an1 an1Var = new an1(context);
                        an1Var.setLayoutParams(new re3(-1, -1));
                        kjd.U(an1Var, false);
                        sm1 sm1Var = this;
                        an1Var.setListener(new rgc(19, sm1Var));
                        an1Var.setVideoLayoutUpdatesControllerProvider(new mm1(sm1Var, 1));
                        return an1Var;
                }
            }
        });
        final int i3 = 2;
        this.W0 = ez3.O(3, new s16() { // from class: om1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return sm1.y(context, this);
                    case 1:
                        return sm1.A(context, this);
                    case 2:
                        return sm1.B(context, this);
                    default:
                        an1 an1Var = new an1(context);
                        an1Var.setLayoutParams(new re3(-1, -1));
                        kjd.U(an1Var, false);
                        sm1 sm1Var = this;
                        an1Var.setListener(new rgc(19, sm1Var));
                        an1Var.setVideoLayoutUpdatesControllerProvider(new mm1(sm1Var, 1));
                        return an1Var;
                }
            }
        });
        final int i4 = 3;
        this.X0 = ez3.O(3, new s16() { // from class: om1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return sm1.y(context, this);
                    case 1:
                        return sm1.A(context, this);
                    case 2:
                        return sm1.B(context, this);
                    default:
                        an1 an1Var = new an1(context);
                        an1Var.setLayoutParams(new re3(-1, -1));
                        kjd.U(an1Var, false);
                        sm1 sm1Var = this;
                        an1Var.setListener(new rgc(19, sm1Var));
                        an1Var.setVideoLayoutUpdatesControllerProvider(new mm1(sm1Var, 1));
                        return an1Var;
                }
            }
        });
        this.Y0 = ez3.O(3, new b5(context, 24));
        this.d1 = new r7e(new mm1(this, 0));
        this.e1 = ez3.O(3, new mm1(this, 2));
        this.l1 = le1.c;
        this.n1 = new rm1(this, 0);
        this.o1 = new rm1(this, 1);
        setLayoutParams(new re3(-1, -1));
        setElevation(dh4.c().getDisplayMetrics().density * 2.0f);
        kjd.J(this, dh4.c().getDisplayMetrics().density * 20.0f);
        setBackgroundColor(getBackgroundColor());
        this.P0 = new GestureDetector(context, new tz(4, this));
        mz9 mz9Var = new mz9(context);
        mz9Var.setId(o1a.w1);
        mz9Var.setAvatarShape(dz9.a);
        this.Q0 = mz9Var;
        TextView textView = new TextView(context);
        textView.setId(o1a.u1);
        textView.setMaxLines(1);
        textView.setTextColor(-855638017);
        nte.o.b(textView, yq4.b);
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        textView.setPadding(iX, iX, iX, iX);
        fja.d(textView);
        this.R0 = textView;
        dgc dgcVar = new dgc(context, null);
        dgcVar.setId(o1a.h0);
        dgcVar.setMode(yfc.a);
        dgcVar.setVisibility(8);
        dgcVar.setImageSize(new zfc(getActionButtonSize(), getActionButtonSize()));
        this.S0 = dgcVar;
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(o1a.q0);
        this.a1 = viewStub;
        ViewStub viewStub2 = new ViewStub(context);
        viewStub2.setId(o1a.o0);
        this.b1 = viewStub2;
        ViewStub viewStub3 = new ViewStub(context);
        viewStub3.setId(o1a.s0);
        this.Z0 = viewStub3;
        ViewStub viewStub4 = new ViewStub(context);
        viewStub4.setId(o1a.f0);
        this.c1 = viewStub4;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(o1a.m0);
        frameLayout.addView(textView, -2, -2);
        addView(mz9Var, getAvatarSize(), getAvatarSize());
        addView(viewStub);
        addView(viewStub2);
        addView(viewStub4);
        addView(frameLayout, -1, -2);
        addView(dgcVar);
        addView(viewStub3);
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new mp0(2, this));
        } else {
            L(this.j1);
        }
        bf3 bf3VarP = a06.p(this);
        int id = mz9Var.getId();
        bf3VarP.d(id, 4, 0, 4);
        hr1.q(5, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 4, id, 4));
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = viewStub.getId();
        bf3VarP.d(id2, 4, 0, 4);
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        int id3 = viewStub4.getId();
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        int id4 = viewStub2.getId();
        bf3VarP.d(id4, 4, 0, 4);
        bf3VarP.d(id4, 3, 0, 3);
        bf3VarP.d(id4, 6, 0, 6);
        bf3VarP.d(id4, 7, 0, 7);
        int id5 = frameLayout.getId();
        bf3VarP.d(id5, 6, 0, 6);
        float f = 8;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id5, 4));
        bf3VarP.d(id5, 4, 0, 4);
        new hw9(bf3VarP, 4, id5, 4).e(getNameVerticalMargin());
        bf3VarP.d(id5, 7, 0, 7);
        new hw9(bf3VarP, 7, id5, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        int id6 = dgcVar.getId();
        bf3VarP.d(id6, 3, 0, 3);
        new hw9(bf3VarP, 3, id6, 4).e(getActionButtonPadding());
        bf3VarP.d(id6, 7, 0, 7);
        new hw9(bf3VarP, 7, id6, 4).e(getActionButtonPadding());
        int id7 = viewStub3.getId();
        bf3VarP.d(id7, 3, 0, 3);
        new hw9(bf3VarP, 3, id7, 4).e(getActionButtonPadding());
        bf3VarP.d(id7, 6, 0, 6);
        new hw9(bf3VarP, 6, id7, 4).e(getActionButtonPadding());
        bf3VarP.a(this);
    }

    public static ImageView A(Context context, sm1 sm1Var) {
        ImageView imageView = new ImageView(context);
        imageView.setId(o1a.s0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(sm1Var.getActionButtonSize(), sm1Var.getActionButtonSize()));
        imageView.setImageDrawable(sm1Var.getRaiseHandIcon());
        a24.Z(imageView, 300L, new nm1(sm1Var, 3));
        return imageView;
    }

    public static View B(Context context, sm1 sm1Var) {
        View view = new View(context);
        view.setId(o1a.f0);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setBackground(sm1Var.getLoadingDrawable());
        view.setVisibility(8);
        return view;
    }

    public static ShapeDrawable C(sm1 sm1Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(sm1Var.getMainRoundRectShape());
        shapeDrawable.getPaint().setColor(-1559425779);
        shapeDrawable.getPaint().setAntiAlias(true);
        return shapeDrawable;
    }

    public static final void F(sm1 sm1Var) {
        mz9 mz9Var = sm1Var.Q0;
        ViewGroup.LayoutParams layoutParams = mz9Var.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = sm1Var.getAvatarSize();
        layoutParams.width = sm1Var.getAvatarSize();
        mz9Var.setLayoutParams(layoutParams);
        TextView textView = sm1Var.R0;
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.bottomMargin = sm1Var.getNameVerticalMargin();
        textView.setLayoutParams(marginLayoutParams);
        dgc dgcVar = sm1Var.S0;
        ViewGroup.LayoutParams layoutParams3 = dgcVar.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams2.topMargin = sm1Var.getActionButtonPadding();
        marginLayoutParams2.setMarginEnd(sm1Var.getActionButtonPadding());
        dgcVar.setLayoutParams(marginLayoutParams2);
        if (ek8.K(sm1Var.Z0)) {
            ImageView raiseHandView = sm1Var.getRaiseHandView();
            ViewGroup.LayoutParams layoutParams4 = raiseHandView.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams3.height = sm1Var.getActionButtonSize();
            marginLayoutParams3.width = sm1Var.getActionButtonSize();
            raiseHandView.setLayoutParams(marginLayoutParams3);
            sm1Var.getRaiseHandIcon().setBounds(0, 0, sm1Var.getActionButtonSize(), sm1Var.getActionButtonSize());
        }
        dgcVar.setImageSize(new zfc(sm1Var.getActionButtonSize(), sm1Var.getActionButtonSize()));
    }

    private final int getActionButtonPadding() {
        int iOrdinal = getMode().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                return a24.X(4 * dh4.c().getDisplayMetrics().density);
            }
            if (iOrdinal == 3) {
                return a24.X(6 * dh4.c().getDisplayMetrics().density);
            }
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return a24.X(6 * dh4.c().getDisplayMetrics().density);
    }

    private final int getActionButtonSize() {
        int iOrdinal = getMode().ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                return a24.X(40 * dh4.c().getDisplayMetrics().density);
            }
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return a24.X(26 * dh4.c().getDisplayMetrics().density);
    }

    private final int getAvatarSize() {
        int iOrdinal = getMode().ordinal();
        if (iOrdinal == 0) {
            return a24.X(72 * dh4.c().getDisplayMetrics().density);
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return a24.X(40 * dh4.c().getDisplayMetrics().density);
        }
        if (iOrdinal != 3 && iOrdinal != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return a24.X(216 * dh4.c().getDisplayMetrics().density);
    }

    private final int getBackgroundColor() {
        return getCurrentTheme().b().j;
    }

    private final ShapeDrawable getBackgroundItemView() {
        ShapeDrawable shapeDrawable = new ShapeDrawable(getItemRoundRectShape());
        shapeDrawable.getPaint().setColor(Color.parseColor("#CC393A40"));
        return shapeDrawable;
    }

    private final f11 getCameraPreviewView() {
        return (f11) this.Y0.getValue();
    }

    private final pda getCurrentTheme() {
        pda customTheme = getCustomTheme();
        return customTheme == null ? km4.y0.r(this) : customTheme;
    }

    private final RoundRectShape getItemRoundRectShape() {
        return new RoundRectShape(getMAIN_BG_RADIUS(), null, null);
    }

    private final ShapeDrawable getLoadingDrawable() {
        return (ShapeDrawable) this.e1.getValue();
    }

    private final View getLoadingView() {
        return (View) this.W0.getValue();
    }

    private final float[] getMAIN_BG_RADIUS() {
        return (float[]) this.K0.getValue();
    }

    private final RoundRectShape getMainRoundRectShape() {
        return new RoundRectShape(getMAIN_BG_RADIUS(), null, null);
    }

    private final Drawable getMoreIcon() {
        return (Drawable) this.O0.getValue();
    }

    private final int getNameVerticalMargin() {
        int iOrdinal = getMode().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                return a24.X(4 * dh4.c().getDisplayMetrics().density);
            }
            if (iOrdinal == 3) {
                return a24.X(6 * dh4.c().getDisplayMetrics().density);
            }
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return a24.X(6 * dh4.c().getDisplayMetrics().density);
    }

    private final Drawable getPinnedIcon() {
        return (Drawable) this.M0.getValue();
    }

    private final hxb getRaiseHandIcon() {
        return (hxb) this.L0.getValue();
    }

    private final ImageView getRaiseHandView() {
        return (ImageView) this.V0.getValue();
    }

    private final an1 getRender() {
        return (an1) this.X0.getValue();
    }

    private final Drawable getRotateIcon() {
        return (Drawable) this.N0.getValue();
    }

    private final ShapeDrawable getTalkingDrawable() {
        return (ShapeDrawable) this.d1.getValue();
    }

    private final int getViewPadding() {
        int iOrdinal = getMode().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1 && iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return a24.X(0 * dh4.c().getDisplayMetrics().density);
                }
                if (iOrdinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return a24.X(4 * dh4.c().getDisplayMetrics().density);
        }
        return a24.X(2 * dh4.c().getDisplayMetrics().density);
    }

    public static void w(sm1 sm1Var, boolean z) {
        kjd.U(sm1Var.getRender(), z);
        mz9 mz9Var = sm1Var.Q0;
        boolean z2 = !z;
        if ((mz9Var.getVisibility() == 0) != z2) {
            mz9Var.setVisibility(z2 ? 0 : 8);
        }
        ShapeDrawable backgroundItemView = sm1Var.getBackgroundItemView();
        if (!z) {
            backgroundItemView = null;
        }
        sm1Var.R0.setBackground(backgroundItemView);
    }

    public static ShapeDrawable x(sm1 sm1Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(sm1Var.getMainRoundRectShape());
        shapeDrawable.getPaint().setColor(qda.c.a.k);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.getPaint().setStrokeWidth(dh4.c().getDisplayMetrics().density * 4.0f);
        shapeDrawable.getPaint().setAntiAlias(true);
        return shapeDrawable;
    }

    public static hxb y(Context context, sm1 sm1Var) {
        hxb hxbVar = new hxb(context);
        hxbVar.setBounds(0, 0, sm1Var.getActionButtonSize(), sm1Var.getActionButtonSize());
        return hxbVar;
    }

    public final void G(boolean z) {
        ViewStub viewStub = this.c1;
        if ((ek8.K(viewStub) || z) && !hhd.f(this.h1, Boolean.valueOf(z))) {
            ek8.I(viewStub, getLoadingView(), null);
            this.h1 = Boolean.valueOf(z);
            getLoadingView().setVisibility(z ? 0 : 8);
        }
    }

    public final void I(boolean z) {
        if (hhd.f(this.g1, Boolean.valueOf(z))) {
            return;
        }
        this.g1 = Boolean.valueOf(z);
        ShapeDrawable talkingDrawable = getTalkingDrawable();
        if (!z) {
            talkingDrawable = null;
        }
        setForeground(talkingDrawable);
    }

    public final void J(boolean z, boolean z2) {
        ek8.I(this.b1, getCameraPreviewView(), null);
        getCameraPreviewView().setVisibility(z ? 0 : 8);
        getCameraPreviewView().a(z, z2);
    }

    public final void K(String str, CharSequence charSequence) {
        if (hhd.f(this.j1, charSequence)) {
            return;
        }
        this.j1 = charSequence;
        L(charSequence);
        this.R0.setContentDescription(str);
    }

    public final void L(CharSequence charSequence) {
        int iL = rf0.l(6, dh4.c().getDisplayMetrics().density, 2, rf0.l(8, dh4.c().getDisplayMetrics().density, 2, getMeasuredWidth())) - (getViewPadding() * 2);
        TextView textView = this.R0;
        CharSequence charSequenceH = kjd.h(charSequence, textView, iL);
        textView.setText(charSequenceH);
        textView.setVisibility((charSequenceH == null || h0e.c0(charSequenceH)) ^ true ? 0 : 8);
    }

    public final pda getCustomTheme() {
        k77 k77Var = p1[1];
        return (pda) this.o1.b;
    }

    public final qm1 getMode() {
        k77 k77Var = p1[0];
        return (qm1) this.n1.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        bk1 bk1Var;
        super.onAttachedToWindow();
        s16 s16Var = this.T0;
        if (s16Var != null && (bk1Var = (bk1) s16Var.invoke()) != null) {
            ((ck1) bk1Var).a.add(this);
        }
        if (ek8.K(this.Z0) && hhd.f(this.i1, Boolean.TRUE)) {
            getRaiseHandIcon().start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        bk1 bk1Var;
        super.onDetachedFromWindow();
        s16 s16Var = this.T0;
        if (s16Var != null && (bk1Var = (bk1) s16Var.invoke()) != null) {
            ((ck1) bk1Var).a.remove(this);
        }
        if (ek8.K(this.Z0)) {
            getRaiseHandIcon().stop();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        L(this.j1);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        setBackgroundColor(getBackgroundColor());
        TextView textView = this.R0;
        ShapeDrawable backgroundItemView = getBackgroundItemView();
        if (getRender().getVisibility() != 0) {
            backgroundItemView = null;
        }
        textView.setBackground(backgroundItemView);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.P0.onTouchEvent(motionEvent);
    }

    @Override // defpackage.ak1
    public final void p() {
        setOpponentVideo(this.m1);
    }

    public final void setAvatar(mc0 mc0Var) {
        String str = mc0Var != null ? mc0Var.b : null;
        mz9 mz9Var = this.Q0;
        mz9Var.setAvatarUrl(str);
        mz9Var.g(mc0Var != null ? mc0Var.a : null, true);
    }

    public final void setBackgroundCorners(float f) {
        kjd.J(this, f);
    }

    public final void setButtonAction(ize izeVar) {
        if (this.k1 == izeVar) {
            return;
        }
        this.k1 = izeVar;
        int iOrdinal = izeVar.ordinal();
        yfc yfcVar = yfc.w0;
        dgc dgcVar = this.S0;
        if (iOrdinal == 0) {
            dgcVar.setVisibility(0);
            dgcVar.A(getMoreIcon(), -855638017);
            dgcVar.setMode(yfcVar);
            dgcVar.setContentDescription(dgcVar.getContext().getString(ftb.call_user_item_more));
            a24.Z(dgcVar, 300L, new nm1(this, 0));
            dgcVar.setButtonPadding(a24.X(1 * dh4.c().getDisplayMetrics().density));
            return;
        }
        if (iOrdinal == 1) {
            dgcVar.setVisibility(0);
            dgcVar.A(getRotateIcon(), -855638017);
            dgcVar.setMode(yfc.X);
            dgcVar.setContentDescription(dgcVar.getContext().getString(r1a.O1));
            a24.Z(dgcVar, 300L, new nm1(this, 2));
            dgcVar.setButtonPadding(a24.X(2 * dh4.c().getDisplayMetrics().density));
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dgcVar.setVisibility(8);
            dgcVar.setContentDescription(null);
            dgcVar.setMode(yfcVar);
            return;
        }
        dgcVar.setVisibility(0);
        dgcVar.A(getPinnedIcon(), -855638017);
        dgcVar.setMode(yfcVar);
        dgcVar.setContentDescription(dgcVar.getContext().getString(ftb.call_user_info_pinned));
        a24.Z(dgcVar, 300L, new nm1(this, 1));
        dgcVar.setButtonPadding(a24.X(1 * dh4.c().getDisplayMetrics().density));
    }

    public final void setCallSpeakerMediator(s16 s16Var) {
        this.T0 = s16Var;
    }

    public final void setCustomTheme(pda pdaVar) {
        this.o1.o1(this, p1[1], pdaVar);
    }

    public final void setMode(qm1 qm1Var) {
        this.n1.o1(this, p1[0], qm1Var);
    }

    public final void setOpponentVideo(hze hzeVar) {
        bk1 bk1Var;
        hze hzeVar2;
        ViewStub viewStub = this.a1;
        if (hzeVar != null || ek8.K(viewStub)) {
            an1 render = getRender();
            boolean z = false;
            if (!ek8.K(viewStub)) {
                ViewGroup viewGroup = (ViewGroup) viewStub.getParent();
                int iIndexOfChild = viewGroup.indexOfChild(viewStub);
                viewGroup.removeViewInLayout(viewStub);
                ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
                layoutParams.height = render.getLayoutParams().height;
                layoutParams.width = render.getLayoutParams().width;
                render.setId(viewStub.getId());
                viewGroup.addView(render, iIndexOfChild, layoutParams);
                kjd.U(getRender(), false);
            }
            s16 s16Var = this.T0;
            if (s16Var != null && (bk1Var = (bk1) s16Var.invoke()) != null && (hzeVar2 = ((ck1) bk1Var).b) != null && hzeVar2.g && hzeVar != null && hzeVar2.a == hzeVar.a) {
                z = true;
            }
            an1 render2 = getRender();
            render2.x0 = hzeVar;
            render2.y0 = z;
            getRender().d();
            this.m1 = hzeVar;
        }
    }

    public final void setRaiseHand(boolean z) {
        ViewStub viewStub = this.Z0;
        if (ek8.K(viewStub) || z) {
            this.i1 = Boolean.valueOf(z);
            ImageView raiseHandView = getRaiseHandView();
            if (!ek8.K(viewStub)) {
                ViewGroup viewGroup = (ViewGroup) viewStub.getParent();
                int iIndexOfChild = viewGroup.indexOfChild(viewStub);
                viewGroup.removeViewInLayout(viewStub);
                ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
                layoutParams.height = raiseHandView.getLayoutParams().height;
                layoutParams.width = raiseHandView.getLayoutParams().width;
                raiseHandView.setId(viewStub.getId());
                viewGroup.addView(raiseHandView, iIndexOfChild, layoutParams);
                getRaiseHandIcon().setBounds(0, 0, getActionButtonSize(), getActionButtonSize());
            }
            mt0.k(getRaiseHandView(), z, 50L, null, 4);
            hxb raiseHandIcon = getRaiseHandIcon();
            if (z) {
                raiseHandIcon.start();
            } else {
                raiseHandIcon.stop();
            }
        }
    }

    public final void setVideoLayoutUpdatesControllerProvider(s16 s16Var) {
        this.U0 = s16Var;
    }
}
