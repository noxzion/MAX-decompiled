package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.Layout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class qe5 extends vfe {
    public static final /* synthetic */ k77[] a1;
    public int E0;
    public final t97 F0;
    public boolean G0;
    public boolean H0;
    public q40 I0;
    public g37 J0;
    public final yj K0;
    public final Rect L0;
    public final t97 M0;
    public final t97 N0;
    public final t97 O0;
    public final ShapeDrawable P0;
    public final t97 Q0;
    public final t97 R0;
    public final t97 S0;
    public final t97 T0;
    public final t97 U0;
    public final OneMeDraweeView V0;
    public final TextView W0;
    public Layout X0;
    public final int Y0;
    public final int Z0;

    static {
        hc9 hc9Var = new hc9(qe5.class, "model", "getModel()Lone/me/messages/list/loader/model/FileAttachModel;");
        m7c.a.getClass();
        a1 = new k77[]{hc9Var};
    }

    public qe5(final Context context) {
        super(context);
        s59 s59Var = km4.y0;
        int i = s59Var.r(this).a().a(true).a.i;
        this.E0 = s59Var.r(this).a().a(true).c.f;
        this.F0 = ez3.O(3, new cc3(context, 7));
        this.K0 = new yj(9, this);
        this.L0 = new Rect();
        final int i2 = 0;
        this.M0 = ez3.O(3, new s16(this) { // from class: ne5
            public final /* synthetic */ qe5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.u0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.I1);
                    default:
                        return qe5.v(this.b);
                }
            }
        });
        final int i3 = 1;
        this.N0 = ez3.O(3, new s16(this) { // from class: ne5
            public final /* synthetic */ qe5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.u0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.I1);
                    default:
                        return qe5.v(this.b);
                }
            }
        });
        final int i4 = 2;
        this.O0 = ez3.O(3, new s16(this) { // from class: ne5
            public final /* synthetic */ qe5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.u0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.I1);
                    default:
                        return qe5.v(this.b);
                }
            }
        });
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(getPreviewActionIconBackgroundColor());
        this.P0 = shapeDrawable;
        final int i5 = 0;
        this.Q0 = ez3.O(3, new s16() { // from class: oe5
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        ud5 ud5Var = new ud5(context);
                        this.addView(ud5Var);
                        return ud5Var;
                    case 1:
                        ImageView imageView = new ImageView(context);
                        float f = 44;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        qe5 qe5Var = this;
                        imageView.setBackground(qe5Var.P0);
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        imageView.setTranslationZ(Float.MAX_VALUE);
                        qe5Var.addView(imageView);
                        return imageView;
                    case 2:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var);
                        return xp6Var;
                    default:
                        c2f c2fVar = new c2f(context);
                        c2fVar.setBackgroundEnabled(true);
                        this.addView(c2fVar);
                        return c2fVar;
                }
            }
        });
        final int i6 = 1;
        this.R0 = ez3.O(3, new s16() { // from class: oe5
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        ud5 ud5Var = new ud5(context);
                        this.addView(ud5Var);
                        return ud5Var;
                    case 1:
                        ImageView imageView = new ImageView(context);
                        float f = 44;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        qe5 qe5Var = this;
                        imageView.setBackground(qe5Var.P0);
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        imageView.setTranslationZ(Float.MAX_VALUE);
                        qe5Var.addView(imageView);
                        return imageView;
                    case 2:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var);
                        return xp6Var;
                    default:
                        c2f c2fVar = new c2f(context);
                        c2fVar.setBackgroundEnabled(true);
                        this.addView(c2fVar);
                        return c2fVar;
                }
            }
        });
        final int i7 = 2;
        this.S0 = ez3.O(3, new s16() { // from class: oe5
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        ud5 ud5Var = new ud5(context);
                        this.addView(ud5Var);
                        return ud5Var;
                    case 1:
                        ImageView imageView = new ImageView(context);
                        float f = 44;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        qe5 qe5Var = this;
                        imageView.setBackground(qe5Var.P0);
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        imageView.setTranslationZ(Float.MAX_VALUE);
                        qe5Var.addView(imageView);
                        return imageView;
                    case 2:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var);
                        return xp6Var;
                    default:
                        c2f c2fVar = new c2f(context);
                        c2fVar.setBackgroundEnabled(true);
                        this.addView(c2fVar);
                        return c2fVar;
                }
            }
        });
        final int i8 = 3;
        this.T0 = ez3.O(3, new s16() { // from class: oe5
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        ud5 ud5Var = new ud5(context);
                        this.addView(ud5Var);
                        return ud5Var;
                    case 1:
                        ImageView imageView = new ImageView(context);
                        float f = 44;
                        imageView.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
                        qe5 qe5Var = this;
                        imageView.setBackground(qe5Var.P0);
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        imageView.setTranslationZ(Float.MAX_VALUE);
                        qe5Var.addView(imageView);
                        return imageView;
                    case 2:
                        xp6 xp6Var = new xp6(context);
                        this.addView(xp6Var);
                        return xp6Var;
                    default:
                        c2f c2fVar = new c2f(context);
                        c2fVar.setBackgroundEnabled(true);
                        this.addView(c2fVar);
                        return c2fVar;
                }
            }
        });
        this.U0 = ez3.O(3, new xd3(28));
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        this.V0 = oneMeDraweeView;
        TextView textView = new TextView(context);
        jp2.f.b(textView, yq4.b);
        textView.setMaxLines(1);
        this.W0 = textView;
        this.Y0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        this.Z0 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(oneMeDraweeView, new ViewGroup.LayoutParams(-2, -2));
        addView(textView, new ViewGroup.LayoutParams(-2, -2));
        setClipChildren(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        lu7 lu7Var = on8.y;
        pda pdaVarR = s59Var.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setWillNotDraw(false);
        setTransitionGroup(true);
    }

    private final ud5 getActionIconView() {
        return (ud5) this.Q0.getValue();
    }

    private final ImageView getBigPreviewActionIcon() {
        return (ImageView) this.R0.getValue();
    }

    private final qo0 getBlurPostProcessor() {
        return (qo0) this.F0.getValue();
    }

    private final eu3 getCornersOutlineProvider() {
        return (eu3) this.U0.getValue();
    }

    private final pc5 getModel() {
        k77 k77Var = a1[0];
        return (pc5) this.K0.b;
    }

    private final int getPreviewActionIconBackgroundColor() {
        km4.y0.r(this).a().o().a.getClass();
        return 1543503872;
    }

    private final int getPreviewActionIconColor() {
        km4.y0.r(this).a().o().c.getClass();
        return -1;
    }

    private final void setModel(pc5 pc5Var) {
        this.K0.o1(this, a1[0], pc5Var);
    }

    private final void setPreview(pc5 pc5Var) {
        tp6 tp6Var = pc5Var.k;
        q1f q1fVar = pc5Var.l;
        if ((tp6Var == null && q1fVar == null) || pc5Var.m) {
            return;
        }
        if (tp6Var == null) {
            tp6Var = q1fVar != null ? new tp6(0L, q1fVar.b, q1fVar.c, q1fVar.d, false, q1fVar.e, q1fVar.h, null, false, null, null, 3456) : null;
        }
        t97 t97Var = this.T0;
        ((View) t97Var.getValue()).setVisibility(pc5Var.j == 2 ? 0 : 8);
        if (ek8.L(t97Var)) {
            c2f c2fVar = (c2f) t97Var.getValue();
            if (q1fVar != null) {
                long jE = zp4.e(q1fVar.f);
                String[] strArr = dhe.b;
                c2fVar.setContent(d8.a(jE));
            }
        }
        if (tp6Var != null) {
            xp6 xp6Var = (xp6) this.S0.getValue();
            xp6Var.setVisibility(0);
            xp6Var.setImageAttach(tp6Var);
            OneMeDraweeView oneMeDraweeView = this.V0;
            ur6 ur6VarD = ur6.d(tp6Var.b);
            ur6VarD.d = tp6Var.h;
            ur6VarD.l = getBlurPostProcessor();
            oneMeDraweeView.o(ur6VarD.a(), null);
            ((y66) oneMeDraweeView.getHierarchy()).h(tp6Var.i);
        }
    }

    private final void setState(pc5 pc5Var) {
        getMessageTextView$message_list_release().setVisibility(pc5Var.m ? 0 : 8);
        boolean z = this.H0;
        t97 t97Var = this.R0;
        zqd zqdVar = pc5Var.n;
        oc5 oc5Var = pc5Var.i;
        if (z) {
            t97 t97Var2 = this.Q0;
            if (t97Var2.a()) {
                ((ud5) t97Var2.getValue()).setVisibility(8);
            }
            getBigPreviewActionIcon().setVisibility(0);
            if (oc5Var instanceof nc5) {
                z(t97Var);
                return;
            }
            if (oc5Var instanceof lc5) {
                x(t97Var);
                return;
            } else {
                if (zqdVar.getValue() == null && (oc5Var instanceof mc5)) {
                    y(t97Var, ((mc5) oc5Var).a);
                    return;
                }
                return;
            }
        }
        if (t97Var.a()) {
            ((ImageView) t97Var.getValue()).setVisibility(8);
        }
        t97 t97Var3 = this.S0;
        if (t97Var3.a()) {
            ((xp6) t97Var3.getValue()).setVisibility(8);
        }
        this.V0.setVisibility(8);
        getActionIconView().setVisibility(0);
        if (oc5Var instanceof nc5) {
            getActionIconView().d();
            return;
        }
        if (!(oc5Var instanceof lc5)) {
            if (zqdVar.getValue() == null && (oc5Var instanceof mc5)) {
                getActionIconView().c(((mc5) oc5Var).a);
                return;
            }
            return;
        }
        ud5 actionIconView = getActionIconView();
        short s = actionIconView.w0;
        actionIconView.w0 = (short) 2;
        boolean z2 = !(s == 2);
        boolean zA = ((zd5) actionIconView.z0.getValue()).a(pc5Var.f);
        if (z2 || zA) {
            actionIconView.requestLayout();
            actionIconView.invalidate();
        }
    }

    private final void setSubtitle(mge mgeVar) {
        if (mgeVar == null) {
            return;
        }
        this.W0.setText(mgeVar.a(getContext()));
    }

    public static Drawable v(qe5 qe5Var) {
        int i = phc.m0;
        int previewActionIconColor = qe5Var.getPreviewActionIconColor();
        Drawable drawableB = gq3.b(qe5Var.getContext(), i);
        js.D(drawableB, previewActionIconColor);
        return drawableB;
    }

    public final void A(pc5 pc5Var) {
        setModel(pc5Var);
    }

    public final void B(ez ezVar) {
        pc5 model;
        kc5 kc5Var;
        if (ezVar == null || (model = getModel()) == null || ezVar.a() != model.b) {
            return;
        }
        setSubtitle(ezVar.b());
        boolean z = this.H0;
        t97 t97Var = this.R0;
        if (z) {
            t97 t97Var2 = this.Q0;
            if (t97Var2.a()) {
                ((ud5) t97Var2.getValue()).setVisibility(8);
            }
            getBigPreviewActionIcon().setVisibility(0);
            if (ezVar instanceof az) {
                y(t97Var, ((az) ezVar).b);
                return;
            }
            if (ezVar instanceof dz) {
                y(t97Var, ((dz) ezVar).b);
                return;
            } else if (ezVar instanceof bz) {
                z(t97Var);
                return;
            } else {
                if (!(ezVar instanceof cz)) {
                    throw new NoWhenBranchMatchedException();
                }
                x(t97Var);
                return;
            }
        }
        if (t97Var.a()) {
            ((ImageView) t97Var.getValue()).setVisibility(8);
        }
        t97 t97Var3 = this.S0;
        if (t97Var3.a()) {
            ((xp6) t97Var3.getValue()).setVisibility(8);
        }
        this.V0.setVisibility(8);
        getActionIconView().setVisibility(0);
        if (ezVar instanceof az) {
            getActionIconView().c(((az) ezVar).b);
            return;
        }
        if (ezVar instanceof dz) {
            getActionIconView().c(((dz) ezVar).b);
            return;
        }
        if (ezVar instanceof bz) {
            getActionIconView().d();
            return;
        }
        if (!(ezVar instanceof cz)) {
            throw new NoWhenBranchMatchedException();
        }
        ud5 actionIconView = getActionIconView();
        pc5 model2 = getModel();
        if (model2 == null || (kc5Var = model2.f) == null) {
            kc5Var = kc5.c;
        }
        short s = actionIconView.w0;
        actionIconView.w0 = (short) 2;
        boolean z2 = !(s == 2);
        boolean zA = ((zd5) actionIconView.z0.getValue()).a(kc5Var);
        if (z2 || zA) {
            actionIconView.requestLayout();
            actionIconView.invalidate();
        }
    }

    public final void C() {
        pc5 model = getModel();
        if (model == null) {
            return;
        }
        this.X0 = model.e;
        setSubtitle(model.g);
        setPreview(model);
        setState(model);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int contentHorizontalPadding$message_list_release;
        super.dispatchDraw(canvas);
        Layout layout = this.X0;
        if (layout != null) {
            View viewB = ek8.B(this.Q0);
            if (viewB != null) {
                contentHorizontalPadding$message_list_release = getContentHorizontalPadding$message_list_release() + viewB.getMeasuredWidth();
            } else {
                contentHorizontalPadding$message_list_release = 0;
            }
            int i = this.Y0 + contentHorizontalPadding$message_list_release;
            float top = this.W0.getTop() - layout.getHeight();
            int iSave = canvas.save();
            canvas.translate(i, top);
            try {
                layout.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // defpackage.vfe, defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        h04 date$message_list_release = getDate$message_list_release();
        k77[] k77VarArr = h04.H0;
        date$message_list_release.c(charSequence, false);
    }

    @Override // defpackage.vfe, defpackage.ho8
    public final boolean h(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (this.G0 && mcf.c(this.V0, this).contains(x, y)) {
            return true;
        }
        t97 t97Var = this.S0;
        if (ek8.L(t97Var) && mcf.c((View) t97Var.getValue(), this).contains(x, y)) {
            return true;
        }
        return this.L0.contains(x, y);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x023f  */
    @Override // defpackage.vfe, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe5.onLayout(boolean, int, int, int, int):void");
    }

    @Override // defpackage.vfe, android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        float f;
        int iIntValue;
        float f2 = 10;
        int iL = rf0.l(f2, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        int iX = a24.X(40 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(44 * dh4.c().getDisplayMetrics().density);
        int iX3 = a24.X(4 * dh4.c().getDisplayMetrics().density);
        int size = getDependOnOutsideView() ? View.MeasureSpec.getSize(i) : getSuggestedMinimumWidth() + getContentHorizontalPadding$message_list_release();
        if (ek8.L((t97) getSenderAliasDelegate().c) && ek8.L(getSenderNameViewStub$message_list_release().b)) {
            getSenderAliasDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, getSenderAliasDelegate().L());
        }
        boolean zL = ek8.L(getSenderNameViewStub$message_list_release().b);
        int iX4 = this.Y0;
        if (zL) {
            getSenderNameViewStub$message_list_release().d(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            int iH0 = getSenderAliasDelegate().h0();
            iK = getSenderBottomMargin$message_list_release() + getSenderNameViewStub$message_list_release().a() + iX4;
            size = Math.max(size, (iX4 * 2) + getSenderNameViewStub$message_list_release().b() + iH0);
        } else {
            iK = iX4;
        }
        pc5 model = getModel();
        int i3 = this.Z0;
        if (model != null && model.m) {
            ts8 messageTextView$message_list_release = getMessageTextView$message_list_release();
            messageTextView$message_list_release.h();
            size = Math.max(size, (iX4 * 2) + messageTextView$message_list_release.getMeasuredWidth());
            iK += messageTextView$message_list_release.getMeasuredHeight() + i3;
        }
        t97 t97Var = this.S0;
        boolean zL2 = ek8.L(t97Var);
        OneMeDraweeView oneMeDraweeView = this.V0;
        if (zL2) {
            xp6 xp6Var = (xp6) t97Var.getValue();
            int i4 = iX4 * 2;
            f = f2;
            xp6Var.measure(View.MeasureSpec.makeMeasureSpec(iL - i4, 1073741824), i2);
            iK += xp6Var.getMeasuredLayoutHeight() + i3;
            size = Math.max(size, xp6Var.getMeasuredLayoutWidth() + i4);
            boolean z = (xp6Var.getMeasuredLayoutWidth() == xp6Var.getMeasuredWidth() && xp6Var.getMeasuredLayoutHeight() == xp6Var.getMeasuredHeight()) ? false : true;
            this.G0 = z;
            oneMeDraweeView.setVisibility(z ? 0 : 8);
        } else {
            f = f2;
        }
        if (this.G0) {
            oneMeDraweeView.measure(View.MeasureSpec.makeMeasureSpec(iL - (iX4 * 2), 1073741824), View.MeasureSpec.makeMeasureSpec(((xp6) t97Var.getValue()).getMeasuredLayoutHeight(), 1073741824));
        }
        t97 t97Var2 = this.R0;
        if (t97Var2.a()) {
            ((ImageView) t97Var2.getValue()).measure(View.MeasureSpec.makeMeasureSpec(iX2, 1073741824), View.MeasureSpec.makeMeasureSpec(iX2, 1073741824));
        }
        boolean zL3 = ek8.L(t97Var);
        t97 t97Var3 = this.Q0;
        if (zL3) {
            iIntValue = Math.min(iL, ((xp6) t97Var.getValue()).getMeasuredWidth());
        } else {
            Integer numValueOf = Integer.valueOf(getContentHorizontalPadding$message_list_release() + iX);
            if (!ek8.L(t97Var3)) {
                numValueOf = 0;
            }
            iIntValue = (iL - numValueOf.intValue()) - (iX4 * 2);
        }
        if (ek8.L((t97) getMessageLinkDelegate().c)) {
            getMessageLinkDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, (iX4 * 2) + getMessageLinkDelegate().L());
            iK += getMessageLinkDelegate().K() + iX3;
        }
        getDate$message_list_release().measure(i, i2);
        t97 t97Var4 = this.T0;
        if (t97Var4.a()) {
            ((c2f) t97Var4.getValue()).measure(i, i2);
        }
        if (t97Var3.a()) {
            ((ud5) t97Var3.getValue()).measure(View.MeasureSpec.makeMeasureSpec(iX, 1073741824), View.MeasureSpec.makeMeasureSpec(iX, 1073741824));
        }
        TextView textView = this.W0;
        textView.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, Integer.MIN_VALUE), i2);
        int iMax = Math.max(wx3.n(this.X0), textView.getMeasuredWidth());
        if (!ek8.L(t97Var)) {
            size = Math.max(size, getContentHorizontalPadding$message_list_release() + (iX4 * 2) + iMax + iX);
        }
        int contentHorizontalPadding$message_list_release = (size - iX4) - getContentHorizontalPadding$message_list_release();
        Integer numValueOf2 = Integer.valueOf(iX);
        Integer numValueOf3 = Integer.valueOf(textView.getMeasuredHeight() + wx3.m(this.X0));
        if (!ek8.L(t97Var3)) {
            numValueOf2 = numValueOf3;
        }
        this.L0.set(iX4, iK, contentHorizontalPadding$message_list_release, numValueOf2.intValue() + iK);
        int measuredHeight = textView.getMeasuredHeight() + wx3.m(this.X0);
        Integer numValueOf4 = Integer.valueOf(iX);
        Integer numValueOf5 = Integer.valueOf(measuredHeight);
        if (!ek8.L(t97Var3)) {
            numValueOf4 = numValueOf5;
        }
        int iMax2 = Math.max(numValueOf4.intValue(), measuredHeight) + iK;
        if (ek8.L((t97) getReactionsDelegate().c)) {
            getReactionsDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            iMax2 = rf0.b(f, dh4.c().getDisplayMetrics().density, getReactionsDelegate().K(), iMax2);
            size = Math.max(size, (iX4 * 2) + getReactionsDelegate().L());
        }
        if (ek8.L((t97) getReactionsDelegate().c)) {
            if (size - (getReactionsDelegate().L() + (iX4 * 2)) < getDate$message_list_release().getMeasuredWidth()) {
                iMax2 += me4.c(6, dh4.c().getDisplayMetrics().density, getDate$message_list_release().getMeasuredHeight()) - a24.X(8 * dh4.c().getDisplayMetrics().density);
            }
        }
        int iN = wx3.n(this.X0) - textView.getMeasuredWidth();
        if (!ek8.L((t97) getReactionsDelegate().c) && iN < getDate$message_list_release().getMeasuredWidth()) {
            size += (a24.X(8 * dh4.c().getDisplayMetrics().density) + getDate$message_list_release().getMeasuredWidth()) - iN;
        }
        if (ek8.L((t97) getReactionsDelegate().c)) {
            iX4 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        }
        setMeasuredDimension(size, iMax2 + iX4);
    }

    @Override // defpackage.vfe, defpackage.i04
    public void setDateBackgroundColor(int i) {
    }

    @Override // defpackage.vfe, defpackage.i04
    public void setDateTextColor(int i) {
        getDate$message_list_release().setTextColor$message_list_release(i);
    }

    @Override // defpackage.vfe, defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        getDate$message_list_release().setStatus$message_list_release(dcfVar);
    }

    public final void setFileInfo(pc5 pc5Var) {
        q40 q40Var;
        setModel(pc5Var);
        this.I0 = new q40(this, 2, pc5Var);
        if (isAttachedToWindow() && (q40Var = this.I0) != null) {
            q40Var.onViewAttachedToWindow(this);
        }
        addOnAttachStateChangeListener(this.I0);
    }

    @Override // defpackage.vfe, defpackage.yxc
    public void setSenderName(Layout layout) {
        getSenderNameViewStub$message_list_release().e(layout);
    }

    @Override // defpackage.vfe, defpackage.yxc
    public void setSenderNameColor(int i) {
        getSenderNameViewStub$message_list_release().f(i);
    }

    public final void w(dr0 dr0Var) {
        TextPaint paint;
        int i = dr0Var.a.i;
        er0 er0Var = dr0Var.c;
        this.E0 = er0Var.f;
        t97 t97Var = this.M0;
        boolean zA = t97Var.a();
        s59 s59Var = km4.y0;
        if (zA) {
            Drawable drawable = (Drawable) t97Var.getValue();
            s59Var.r(this).a().o().c.getClass();
            js.D(drawable, -1);
        }
        t97 t97Var2 = this.O0;
        if (t97Var2.a()) {
            Drawable drawable2 = (Drawable) t97Var2.getValue();
            s59Var.r(this).a().o().c.getClass();
            js.D(drawable2, -1);
        }
        Layout layout = this.X0;
        gr0 gr0Var = dr0Var.b;
        if (layout != null && (paint = layout.getPaint()) != null) {
            paint.setColor(gr0Var.d);
        }
        this.W0.setTextColor(gr0Var.e);
        t97 t97Var3 = this.Q0;
        if (t97Var3.a()) {
            ((ud5) t97Var3.getValue()).b(dr0Var);
        }
        t97 t97Var4 = this.R0;
        boolean zA2 = t97Var4.a();
        ShapeDrawable shapeDrawable = this.P0;
        if (zA2) {
            ImageView imageView = (ImageView) t97Var4.getValue();
            if (imageView.getDrawable() instanceof d00) {
                Drawable drawable3 = imageView.getDrawable();
                d00 d00Var = drawable3 instanceof d00 ? (d00) drawable3 : null;
                if (d00Var != null) {
                    d00Var.b(this.E0);
                }
            } else {
                imageView.setBackground(shapeDrawable);
                imageView.setImageTintList(ColorStateList.valueOf(getPreviewActionIconColor()));
            }
        }
        shapeDrawable.getPaint().setColor(getPreviewActionIconBackgroundColor());
        getDate$message_list_release().setTextColor$message_list_release(er0Var.a);
        invalidate();
    }

    public final void x(t97 t97Var) {
        if (t97Var.a()) {
            ImageView imageView = (ImageView) t97Var.getValue();
            pc5 model = getModel();
            if ((model != null ? model.j : 0) == 2) {
                Drawable drawable = (Drawable) this.N0.getValue();
                js.D(drawable, getPreviewActionIconColor());
                imageView.setImageDrawable(drawable);
                imageView.setBackground(this.P0);
            }
            pc5 model2 = getModel();
            imageView.setVisibility((model2 != null ? model2.j : 0) != 2 ? 8 : 0);
        }
    }

    public final void y(t97 t97Var, float f) {
        Drawable drawable = (Drawable) this.O0.getValue();
        int previewActionIconColor = getPreviewActionIconColor();
        ImageView imageView = (ImageView) t97Var.getValue();
        if (!(imageView.getDrawable() instanceof d00)) {
            d00 d00Var = new d00();
            d00Var.a = drawable;
            d00Var.invalidateSelf();
            d00Var.b(previewActionIconColor);
            d00Var.e = true;
            d00Var.invalidateSelf();
            imageView.setImageDrawable(d00Var);
            imageView.setAdjustViewBounds(false);
        }
        imageView.getDrawable().setLevel((int) (f * 100));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public final void z(t97 t97Var) {
        ImageView imageView = (ImageView) t97Var.getValue();
        imageView.setAdjustViewBounds(false);
        Drawable drawable = (Drawable) this.M0.getValue();
        js.D(drawable, getPreviewActionIconColor());
        imageView.setImageDrawable(drawable);
        imageView.setBackground(this.P0);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
    }
}
