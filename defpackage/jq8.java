package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class jq8 extends LinearLayout implements mhe, rt5 {
    public static final /* synthetic */ k77[] U0;
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public zp8 I0;
    public boolean J0;
    public final yj K0;
    public boolean L0;
    public fq8 M0;
    public final grd N0;
    public final t0c O0;
    public final grd P0;
    public final t0c Q0;
    public final t97 R0;
    public final Rect S0;
    public final ArrayList T0;
    public int a;
    public final ImageView b;
    public final hq8 c;
    public final int o;
    public final t97 w0;
    public final t97 x0;
    public final StateListDrawable y0;
    public final ImageView z0;

    static {
        hc9 hc9Var = new hc9(jq8.class, "isVideoMessageEnabled", "isVideoMessageEnabled()Z");
        m7c.a.getClass();
        U0 = new k77[]{hc9Var};
    }

    public jq8(Context context) {
        super(context, null, 0, 0);
        float f = 4;
        this.a = a24.X(dh4.c().getDisplayMetrics().density * f);
        ImageView imageView = new ImageView(context);
        imageView.setId(qhc.R);
        s59 s59Var = km4.y0;
        imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).a().d().c.c));
        float f2 = 28;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 80;
        layoutParams.setMargins(a24.X(f * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, this.a);
        imageView.setLayoutParams(layoutParams);
        this.b = imageView;
        hq8 hq8Var = new hq8(context);
        hq8Var.setId(qhc.Q);
        hq8Var.setBackground(null);
        hq8Var.setPadding(0, 0, 0, 0);
        hq8Var.setMaxLines(8);
        jp2.l.b(hq8Var, yq4.b);
        hq8Var.setInputType(hq8Var.getInputType() | 16384);
        hq8Var.setImeOptions(268435456);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setSize(a24.X(2 * dh4.c().getDisplayMetrics().density), hq8Var.getLineHeight());
        hq8Var.setTextCursorDrawable(gradientDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.gravity = 16;
        float f3 = 6;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f3);
        layoutParams2.setMargins(iX, iX, iX, iX);
        hq8Var.setLayoutParams(layoutParams2);
        GestureDetector gestureDetector = new GestureDetector(context, new tz(13, this));
        gestureDetector.setIsLongpressEnabled(true);
        hq8Var.setOnTouchListener(new cg3(gestureDetector, 5));
        fja.d(hq8Var);
        this.c = hq8Var;
        this.o = phc.V0;
        this.w0 = ez3.O(3, new zu4(context, 15, this));
        this.x0 = ez3.O(3, new cc3(context, 15));
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {R.attr.state_enabled};
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(100.0f);
        stateListDrawable.addState(iArr, gradientDrawable2);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(100.0f);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawable3);
        this.y0 = stateListDrawable;
        ImageView imageView2 = new ImageView(context);
        imageView2.setId(qhc.U);
        float f4 = 36;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f4 * dh4.c().getDisplayMetrics().density));
        layoutParams3.gravity = 80;
        layoutParams3.setMarginStart(a24.X(12 * dh4.c().getDisplayMetrics().density));
        imageView2.setLayoutParams(layoutParams3);
        this.z0 = imageView2;
        this.A0 = ez3.O(3, new cc3(context, 16));
        final int i = 2;
        this.B0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        final int i2 = 3;
        this.C0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        final int i3 = 4;
        this.D0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        final int i4 = 5;
        this.E0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        final int i5 = 6;
        this.F0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        final int i6 = 0;
        this.G0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        final int i7 = 1;
        this.H0 = ez3.O(3, new s16(this) { // from class: wp8
            public final /* synthetic */ jq8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return gq3.b(this.b.getContext(), phc.b0);
                    case 1:
                        return gq3.b(this.b.getContext(), phc.Z);
                    case 2:
                        return gq3.b(this.b.getContext(), phc.T0);
                    case 3:
                        return jq8.c(this.b);
                    case 4:
                        return gq3.b(this.b.getContext(), phc.k0);
                    case 5:
                        return jq8.b(this.b);
                    default:
                        return gq3.b(this.b.getContext(), phc.X0);
                }
            }
        });
        this.I0 = zp8.a;
        this.K0 = new yj(this);
        this.M0 = new bq8();
        grd grdVarA = hrd.a(null);
        this.N0 = grdVarA;
        this.O0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(0);
        this.P0 = grdVarA2;
        this.Q0 = new t0c(grdVarA2);
        this.R0 = ez3.O(3, new ib7(26));
        this.S0 = new Rect();
        this.T0 = new ArrayList();
        setId(qhc.W);
        setClipChildren(false);
        setClipToPadding(false);
        int iX2 = a24.X(f3 * dh4.c().getDisplayMetrics().density);
        setPadding(iX2, iX2, iX2, iX2);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.gravity = 80;
        setLayoutParams(layoutParams4);
        addView(imageView);
        addView(hq8Var);
        addView(imageView2);
        imageView.setImageResource(phc.Z0);
        int i8 = 1;
        hq8Var.setAccessibilityDelegate(new wv6(i8, this));
        hq8Var.addTextChangedListener(new jv4(i8, this));
        onThemeChanged(s59Var.r(this));
    }

    public static LayerDrawable b(jq8 jq8Var) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{jq8Var.y0, jq8Var.getCheckDrawable()});
        float f = 4;
        layerDrawable.setLayerInset(1, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        return layerDrawable;
    }

    public static LayerDrawable c(jq8 jq8Var) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{jq8Var.y0, jq8Var.getArrowDrawable()});
        float f = 4;
        layerDrawable.setLayerInset(1, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        return layerDrawable;
    }

    private final Drawable getArrowDrawable() {
        return (Drawable) this.B0.getValue();
    }

    private final Drawable getCheckDrawable() {
        return (Drawable) this.D0.getValue();
    }

    private final LayerDrawable getCheckIcon() {
        return (LayerDrawable) this.E0.getValue();
    }

    private final Drawable getEmojiArrowDownDrawable() {
        return (Drawable) this.H0.getValue();
    }

    private final Drawable getEmojiArrowUpDrawable() {
        return (Drawable) this.G0.getValue();
    }

    private final InputFilter getEmptyFilter() {
        return (InputFilter) this.R0.getValue();
    }

    private final Drawable getMicIcon() {
        return (Drawable) this.F0.getValue();
    }

    private final LayerDrawable getSendIcon() {
        return (LayerDrawable) this.C0.getValue();
    }

    private final void setSendActionState(fq8 fq8Var) {
        this.M0 = fq8Var;
        k(km4.y0.r(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVideoMsgButtonVisible(boolean z) {
        t97 t97Var = this.A0;
        View view = this.z0;
        if (z) {
            jjd.f(this, (View) t97Var.getValue(), Integer.valueOf(indexOfChild(view)));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(a24.X(6 * dh4.c().getDisplayMetrics().density));
            view.setLayoutParams(marginLayoutParams);
            return;
        }
        if (t97Var.a()) {
            removeView((ImageView) t97Var.getValue());
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.setMarginStart(a24.X(12 * dh4.c().getDisplayMetrics().density));
            view.setLayoutParams(marginLayoutParams2);
        }
    }

    @Override // defpackage.rt5
    public final void a(yq4 yq4Var) {
        addOnLayoutChangeListener(new zm1(this, 2, yq4Var));
    }

    public final void e(boolean z) {
        this.L0 = z;
        hq8 hq8Var = this.c;
        if (z) {
            bm3.H(hq8Var);
        } else {
            bm3.r(hq8Var);
        }
    }

    public final void f(CharSequence charSequence) {
        hq8 hq8Var = this.c;
        Editable text = hq8Var.getText();
        if (text == null || charSequence == null) {
            setText(charSequence);
            return;
        }
        int selectionStart = hq8Var.getSelectionStart();
        int selectionEnd = hq8Var.getSelectionEnd();
        int iMax = Math.max(selectionStart, 0);
        int iMax2 = Math.max(selectionEnd, 0);
        int iMin = Math.min(iMax, iMax2);
        int iMax3 = Math.max(iMax, iMax2);
        if (selectionStart == -1 && selectionEnd == -1) {
            text.append(charSequence);
        } else {
            text.replace(iMin, iMax3, charSequence, 0, charSequence.length());
        }
    }

    public final boolean g() {
        Editable text = this.c.getText();
        return text == null || h0e.c0(text);
    }

    public final View getAudioRecordAnchor() {
        return this.z0;
    }

    public final int getCursorPosition() {
        return this.c.getSelectionEnd();
    }

    public final zp8 getEmojiExpandableState() {
        return this.I0;
    }

    public final zqd getMessagePosition() {
        return this.Q0;
    }

    public final zqd getMessageState() {
        return this.O0;
    }

    public final fq8 getSendActionState() {
        return this.M0;
    }

    public final CharSequence getText() {
        Editable text = this.c.getText();
        if (text != null) {
            return text.subSequence(0, text.length());
        }
        return null;
    }

    public final View getVideoMessageRecordAnchor() {
        t97 t97Var = this.A0;
        if (ek8.L(t97Var)) {
            return (View) t97Var.getValue();
        }
        return null;
    }

    public final void h(int i) {
        if (i == -1) {
            return;
        }
        hq8 hq8Var = this.c;
        hq8Var.setSelection(Math.min(i, hq8Var.length()));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            r5 = this;
            t97 r0 = r5.x0
            boolean r1 = r0.a()
            if (r1 != 0) goto L9
            return
        L9:
            hq8 r1 = r5.c
            android.text.Editable r1 = r1.getText()
            r2 = 0
            if (r1 == 0) goto L1c
            java.lang.String r3 = "\n"
            boolean r1 = defpackage.h0e.R(r1, r3, r2)
            r3 = 1
            if (r1 != r3) goto L1c
            goto L1d
        L1c:
            r3 = r2
        L1d:
            boolean r1 = r5.g()
            hqd r4 = defpackage.hqd.b
            if (r1 == 0) goto L48
            boolean r1 = r5.J0
            if (r1 != 0) goto L48
            if (r3 == 0) goto L2c
            goto L48
        L2c:
            boolean r1 = r5.L0
            if (r1 == 0) goto L3c
            r5.L0 = r2
            java.lang.Object r5 = r0.getValue()
            jqd r5 = (defpackage.jqd) r5
            r5.setExpandableState(r4)
            goto L51
        L3c:
            java.lang.Object r5 = r0.getValue()
            jqd r5 = (defpackage.jqd) r5
            hqd r0 = defpackage.hqd.a
            r5.setExpandableState(r0)
            goto L51
        L48:
            java.lang.Object r5 = r0.getValue()
            jqd r5 = (defpackage.jqd) r5
            r5.setExpandableState(r4)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq8.i():void");
    }

    public final void j() {
        t97 t97Var = this.w0;
        if (t97Var.a()) {
            ImageView imageView = (ImageView) t97Var.getValue();
            imageView.setImageTintList(ColorStateList.valueOf(km4.y0.r(imageView).a().d().c.c));
        }
    }

    public final void k(pda pdaVar) {
        zp8 zp8Var;
        fq8 fq8Var = this.M0;
        boolean zG = g();
        eq8 eq8Var = eq8.a;
        ImageView imageView = this.z0;
        if (zG && hhd.f(fq8Var, eq8Var)) {
            js.D(getCheckDrawable(), pdaVar.c().b.b);
            imageView.setPadding(0, 0, 0, 0);
            imageView.setImageDrawable(getCheckIcon());
            imageView.setEnabled(false);
            setVideoMsgButtonVisible(false);
        } else {
            boolean zF = hhd.f(fq8Var, dq8.a);
            StateListDrawable stateListDrawable = this.y0;
            if (zF || hhd.f(fq8Var, eq8Var)) {
                stateListDrawable.setState(new int[]{R.attr.state_enabled});
                imageView.setPadding(0, 0, 0, 0);
                Drawable checkDrawable = getCheckDrawable();
                pdaVar.getIcon();
                js.D(checkDrawable, -1);
                imageView.setImageDrawable(getCheckIcon());
                imageView.setEnabled(true);
                setVideoMsgButtonVisible(false);
            } else {
                boolean zG2 = g();
                s59 s59Var = km4.y0;
                if (zG2 && (zp8Var = this.I0) != zp8.a) {
                    Drawable emojiArrowDownDrawable = zp8Var == zp8.b ? getEmojiArrowDownDrawable() : getEmojiArrowUpDrawable();
                    imageView.setImageDrawable(emojiArrowDownDrawable);
                    js.D(emojiArrowDownDrawable, s59Var.r(this).a().d().c.c);
                    setVideoMsgButtonVisible(false);
                } else if (g() && (fq8Var instanceof bq8)) {
                    ((bq8) fq8Var).getClass();
                    if (gq8.$EnumSwitchMapping$0[hr1.t(1)] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    js.D(getMicIcon(), s59Var.r(this).a().d().c.c);
                    if (imageView.getDrawable() == getMicIcon()) {
                        return;
                    }
                    imageView.setImageDrawable(getMicIcon());
                    imageView.setEnabled(true);
                    me4.o(4, dh4.c().getDisplayMetrics().density, imageView);
                    t97 t97Var = this.A0;
                    if (t97Var.a()) {
                        k77 k77Var = U0[0];
                        setVideoMsgButtonVisible(((Boolean) this.K0.b).booleanValue());
                    }
                } else {
                    if (imageView.getDrawable() != getSendIcon()) {
                        stateListDrawable.setState(new int[]{R.attr.state_enabled});
                        imageView.setImageDrawable(getSendIcon());
                        imageView.setPadding(0, 0, 0, 0);
                        imageView.setEnabled(true);
                    }
                    Drawable arrowDrawable = getArrowDrawable();
                    pdaVar.getIcon();
                    js.D(arrowDrawable, -1);
                    setVideoMsgButtonVisible(false);
                }
            }
        }
        i();
        imageView.invalidate();
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        String[] strArrD = eaf.d(this);
        if (strArrD == null || editorInfo == null) {
            return inputConnectionOnCreateInputConnection;
        }
        editorInfo.contentMimeTypes = strArrD;
        return new gx6(inputConnectionOnCreateInputConnection, new hy5(6, this));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            ArrayList arrayList = this.T0;
            arrayList.clear();
            ImageView imageView = this.z0;
            float f = 12;
            int iC = me4.c(f, dh4.c().getDisplayMetrics().density, imageView.getLeft());
            int iC2 = me4.c(f, dh4.c().getDisplayMetrics().density, imageView.getTop());
            int iC3 = me4.c(f, dh4.c().getDisplayMetrics().density, imageView.getRight());
            int iC4 = me4.c(f, dh4.c().getDisplayMetrics().density, imageView.getBottom());
            Rect rect = this.S0;
            rect.set(iC, iC2, iC3, iC4);
            arrayList.add(rect);
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        TouchDelegate touchDelegate = getTouchDelegate();
        z83 z83Var = touchDelegate instanceof z83 ? (z83) touchDelegate : null;
        if (z83Var != null) {
            z83Var.a.clear();
        }
        float f = 10;
        mt0.b(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), this, this.b);
        float f2 = 12;
        mt0.b(0, a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), this, this.c);
        float f3 = 6;
        mt0.b(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), this, this.z0);
        t97 t97Var = this.w0;
        if (t97Var.a()) {
            mt0.b(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f * dh4.c().getDisplayMetrics().density), this, (ImageView) t97Var.getValue());
        }
        t97 t97Var2 = this.A0;
        if (t97Var2.a()) {
            mt0.b(a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), this, (ImageView) t97Var2.getValue());
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s59 s59Var = km4.y0;
        setBackgroundColor(s59Var.r(this).a().d().a.a);
        this.b.setImageTintList(ColorStateList.valueOf(s59Var.r(this).a().d().c.c));
        cfe text = pdaVar.getText();
        hq8 hq8Var = this.c;
        hq8Var.setTextColor(text.e);
        hq8Var.setHintTextColor(n1g.c0(pdaVar.getText().h, 0.4f));
        hq8Var.setHighlightColor(-16745729);
        Drawable textCursorDrawable = hq8Var.getTextCursorDrawable();
        GradientDrawable gradientDrawable = textCursorDrawable instanceof GradientDrawable ? (GradientDrawable) textCursorDrawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ColorStateList.valueOf(-16745729));
        }
        Editable text2 = hq8Var.getText();
        if (text2 != null) {
            for (Object obj : text2.getSpans(0, text2.length(), Object.class)) {
                if (obj instanceof ip8) {
                    ((ip8) obj).b = s59Var.r(hq8Var).a().a(true).b.b;
                } else if (obj instanceof mhe) {
                    ((mhe) obj).onThemeChanged(pdaVar);
                }
            }
        }
        int[] iArr = {R.attr.state_enabled};
        StateListDrawable stateListDrawable = this.y0;
        GradientDrawable gradientDrawable2 = (GradientDrawable) stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(iArr));
        pdaVar.b().a.getClass();
        gradientDrawable2.setColor(-16745729);
        ((GradientDrawable) stateListDrawable.getStateDrawable(stateListDrawable.findStateDrawableIndex(new int[]{-16842910}))).setColor(pdaVar.c().a.r);
        k(pdaVar);
        j();
        invalidate();
    }

    public final void setCustomSelectionActionModeCallback(u16 u16Var) {
        hq8 hq8Var = this.c;
        hq8Var.setCustomSelectionActionModeCallback((ActionMode.Callback) u16Var.invoke(hq8Var));
    }

    public final void setEmojiExpandableState(zp8 zp8Var) {
        this.I0 = zp8Var;
        k(km4.y0.r(this));
    }

    public final void setInputEnabled(boolean z) {
        hq8 hq8Var = this.c;
        if (z) {
            hq8Var.setFilters(new InputFilter[0]);
        } else {
            hq8Var.setFilters(new InputFilter[]{getEmptyFilter()});
        }
    }

    public final void setInputHint(CharSequence charSequence) {
        this.c.setHint(charSequence);
    }

    public final void setInputKeyListener(View.OnKeyListener onKeyListener) {
        this.c.setOnKeyListener(onKeyListener);
    }

    public final void setKeyboardVisible(boolean z) {
        this.J0 = z;
        i();
    }

    public final void setLeftIcon(int i) {
        this.b.setImageResource(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setLeftInnerIconTouchListener(View.OnTouchListener onTouchListener) {
        this.b.setOnTouchListener(onTouchListener);
    }

    public final void setLeftOuterIconOnClickListener(s16 s16Var) {
        a24.Z((View) this.x0.getValue(), 300L, new q6(15, s16Var));
    }

    public final void setLeftOuterIconText(CharSequence charSequence) {
        t97 t97Var = this.x0;
        jjd.f(this, (View) t97Var.getValue(), 0);
        ((jqd) t97Var.getValue()).setText(charSequence);
    }

    public final void setLeftOuterIconVisible(boolean z) {
        t97 t97Var = this.x0;
        if (z) {
            jjd.f(this, (View) t97Var.getValue(), 0);
        } else if (t97Var.a()) {
            removeView((View) t97Var.getValue());
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setRightInnerIconTouchListener(View.OnTouchListener onTouchListener) {
        t97 t97Var = this.w0;
        if (onTouchListener != null) {
            ((ImageView) t97Var.getValue()).setOnTouchListener(onTouchListener);
        } else if (t97Var.a()) {
            ((ImageView) t97Var.getValue()).setOnTouchListener(null);
        }
    }

    public final void setRightInnerIconVisible(boolean z) {
        t97 t97Var = this.w0;
        if (z) {
            jjd.f(this, (View) t97Var.getValue(), Integer.valueOf(indexOfChild(this.c) + 1));
            j();
        } else if (t97Var.a()) {
            removeView((View) t97Var.getValue());
        }
    }

    public final void setRightOuterIconActionState(fq8 fq8Var) {
        setSendActionState(fq8Var);
    }

    public final void setRightOuterIconEnabled(boolean z) {
        this.z0.setEnabled(z);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setRightOuterIconTouchListener(View.OnTouchListener onTouchListener) {
        this.z0.setOnTouchListener(onTouchListener);
    }

    public final void setText(CharSequence charSequence) {
        hq8 hq8Var = this.c;
        if (charSequence != null) {
            hq8Var.setText(charSequence);
            return;
        }
        Editable text = hq8Var.getText();
        if (text != null) {
            text.clear();
        }
    }

    public final void setVideoMessageEnabled(boolean z) {
        this.K0.o1(this, U0[0], Boolean.valueOf(z));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setVideoMessageTouchListener(View.OnTouchListener onTouchListener) {
        t97 t97Var = this.A0;
        if (onTouchListener != null) {
            ((ImageView) t97Var.getValue()).setOnTouchListener(onTouchListener);
        } else if (t97Var.a()) {
            ((ImageView) t97Var.getValue()).setOnTouchListener(null);
        }
    }

    public final void setInputHint(int i) {
        this.c.setHint(i);
    }
}
