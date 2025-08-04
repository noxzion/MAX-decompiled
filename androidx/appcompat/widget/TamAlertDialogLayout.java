package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ad7;
import defpackage.ade;
import defpackage.bd7;
import defpackage.c3d;
import defpackage.cae;
import defpackage.cqc;
import defpackage.db4;
import defpackage.fja;
import defpackage.hc9;
import defpackage.i32;
import defpackage.jjd;
import defpackage.jp2;
import defpackage.k77;
import defpackage.m7c;
import defpackage.nge;
import defpackage.nte;
import defpackage.pob;
import defpackage.r7e;
import defpackage.vce;
import defpackage.wce;
import defpackage.yq4;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0001&B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR/\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R/\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0016\u0010%\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 ¨\u0006'"}, d2 = {"Landroidx/appcompat/widget/TamAlertDialogLayout;", "Lbd7;", "Lade;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lvce;", "<set-?>", "a", "Lp0c;", "getNeutralColor", "()Lvce;", "setNeutralColor", "(Lvce;)V", "neutralColor", "b", "getNegativeColor", "setNegativeColor", "negativeColor", "Landroidx/appcompat/widget/DialogTitle;", "getDialogTitle", "()Landroidx/appcompat/widget/DialogTitle;", "dialogTitle", "Landroid/widget/TextView;", "getDialogMessage", "()Landroid/widget/TextView;", "dialogMessage", "Landroid/widget/Button;", "getButtonPositive", "()Landroid/widget/Button;", "buttonPositive", "getButtonNegative", "buttonNegative", "getButtonNeutral", "buttonNeutral", "cqc", "material-dialogs_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class TamAlertDialogLayout extends bd7 implements ade {
    public final cae a;
    public final cae b;
    public static final /* synthetic */ k77[] o = {new hc9(TamAlertDialogLayout.class, "neutralColor", "getNeutralColor()Lru/ok/tamtam/themes/TamTheme$ColorKey;"), c3d.g(m7c.a, TamAlertDialogLayout.class, "negativeColor", "getNegativeColor()Lru/ok/tamtam/themes/TamTheme$ColorKey;")};
    public static final cqc c = new cqc();

    public TamAlertDialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new cae(this, 0);
        this.b = new cae(this, 1);
        E(this);
        setClipChildren(true);
        setClipToPadding(true);
        setClipToOutline(true);
        setOutlineProvider(new i32(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getButtonNegative() {
        return (Button) findViewById(R.id.button2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getButtonNeutral() {
        return (Button) findViewById(R.id.button3);
    }

    private final Button getButtonPositive() {
        return (Button) findViewById(R.id.button1);
    }

    private final TextView getDialogMessage() {
        return (TextView) findViewById(R.id.message);
    }

    private final DialogTitle getDialogTitle() {
        return (DialogTitle) findViewById(pob.alertTitle);
    }

    public final void f(Button button, wce wceVar) {
        int iIntValue;
        vce negativeColor = getNegativeColor();
        if (negativeColor != null) {
            Integer num = (Integer) ((Map) wceVar.f.T.getValue()).get(negativeColor);
            if (num != null) {
                iIntValue = num.intValue();
            }
            button.setTextColor(iIntValue);
            nge ngeVar = jp2.a;
            nte.A.b(button, yq4.b);
            button.setLetterSpacing(0.0f);
        }
        wceVar.getClass();
        iIntValue = wceVar.y;
        button.setTextColor(iIntValue);
        nge ngeVar2 = jp2.a;
        nte.A.b(button, yq4.b);
        button.setLetterSpacing(0.0f);
    }

    public final void g(Button button, wce wceVar) {
        int iIntValue;
        vce neutralColor = getNeutralColor();
        if (neutralColor != null) {
            Integer num = (Integer) ((Map) wceVar.f.T.getValue()).get(neutralColor);
            if (num != null) {
                iIntValue = num.intValue();
            }
            button.setTextColor(iIntValue);
            nge ngeVar = jp2.a;
            nte.A.b(button, yq4.b);
            button.setLetterSpacing(0.0f);
        }
        wceVar.getClass();
        iIntValue = wceVar.w;
        button.setTextColor(iIntValue);
        nge ngeVar2 = jp2.a;
        nte.A.b(button, yq4.b);
        button.setLetterSpacing(0.0f);
    }

    public final vce getNegativeColor() {
        k77 k77Var = o[1];
        return (vce) this.b.b;
    }

    public final vce getNeutralColor() {
        k77 k77Var = o[0];
        return (vce) this.a.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup viewGroupN = jjd.n(this);
        if (viewGroupN != null) {
            viewGroupN.setBackgroundColor(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    @Override // defpackage.bd7, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        /*
            r10 = this;
            r11 = 1
            int r0 = r10.getPaddingLeft()
            int r14 = r14 - r12
            int r12 = r10.getPaddingRight()
            int r12 = r14 - r12
            int r14 = r14 - r0
            int r1 = r10.getPaddingRight()
            int r14 = r14 - r1
            int r1 = r10.getMeasuredHeight()
            int r2 = r10.getChildCount()
            int r3 = r10.getGravity()
            r4 = r3 & 112(0x70, float:1.57E-43)
            r5 = 8388615(0x800007, float:1.1754953E-38)
            r3 = r3 & r5
            r5 = 16
            if (r4 == r5) goto L43
            r5 = 48
            if (r4 == r5) goto L3e
            r5 = 80
            if (r4 == r5) goto L35
            int r13 = r10.getPaddingTop()
            goto L4d
        L35:
            int r4 = r10.getPaddingTop()
            int r4 = r4 + r15
            int r4 = r4 - r13
            int r13 = r4 - r1
            goto L4d
        L3e:
            int r13 = r10.getPaddingTop()
            goto L4d
        L43:
            int r4 = r10.getPaddingTop()
            int r15 = r15 - r13
            int r15 = r15 - r1
            int r15 = r15 / 2
            int r13 = r15 + r4
        L4d:
            android.graphics.drawable.Drawable r15 = r10.getDividerDrawable()
            r1 = 0
            if (r15 == 0) goto L59
            int r15 = r15.getIntrinsicHeight()
            goto L5a
        L59:
            r15 = r1
        L5a:
            if (r1 >= r2) goto Lc0
            android.view.View r4 = r10.getChildAt(r1)
            if (r4 == 0) goto Lbe
            int r5 = r4.getVisibility()
            r6 = 8
            if (r5 == r6) goto Lbe
            int r5 = r4.getMeasuredWidth()
            int r6 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r7 = r4.getLayoutParams()
            ad7 r7 = (defpackage.ad7) r7
            int r8 = r7.gravity
            if (r8 >= 0) goto L7d
            r8 = r3
        L7d:
            java.util.WeakHashMap r9 = defpackage.eaf.a
            int r9 = r10.getLayoutDirection()
            int r8 = android.view.Gravity.getAbsoluteGravity(r8, r9)
            r8 = r8 & 7
            if (r8 == r11) goto L9e
            r9 = 3
            if (r8 == r9) goto L9b
            r9 = 5
            if (r8 == r9) goto L95
            int r8 = r7.leftMargin
        L93:
            int r8 = r8 + r0
            goto La9
        L95:
            int r8 = r12 - r5
            int r9 = r7.rightMargin
        L99:
            int r8 = r8 - r9
            goto La9
        L9b:
            int r8 = r7.leftMargin
            goto L93
        L9e:
            int r8 = r14 - r5
            int r8 = r8 / 2
            int r8 = r8 + r0
            int r9 = r7.leftMargin
            int r8 = r8 + r9
            int r9 = r7.rightMargin
            goto L99
        La9:
            boolean r9 = r10.hasDividerBeforeChildAt(r1)
            if (r9 == 0) goto Lb0
            int r13 = r13 + r15
        Lb0:
            int r9 = r7.topMargin
            int r13 = r13 + r9
            int r5 = r5 + r8
            int r9 = r13 + r6
            r4.layout(r8, r13, r5, r9)
            int r4 = r7.bottomMargin
            int r6 = r6 + r4
            int r6 = r6 + r13
            r13 = r6
        Lbe:
            int r1 = r1 + r11
            goto L5a
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TamAlertDialogLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // defpackage.bd7, android.view.View
    public final void onMeasure(int i, int i2) {
        int iCombineMeasuredStates;
        int iV;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                int id = childAt.getId();
                if (id == pob.topPanel) {
                    view = childAt;
                } else if (id == pob.buttonPanel) {
                    view2 = childAt;
                } else {
                    if ((id != pob.contentPanel && id != pob.customPanel) || view3 != null) {
                        super.onMeasure(i, i2);
                        return;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (view != null) {
            view.measure(i, 0);
            paddingBottom += view.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(0, view.getMeasuredState());
        } else {
            iCombineMeasuredStates = 0;
        }
        if (view2 != null) {
            view2.measure(i, 0);
            c.getClass();
            iV = cqc.v(view2);
            measuredHeight = view2.getMeasuredHeight() - iV;
            paddingBottom += iV;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        } else {
            iV = 0;
            measuredHeight = 0;
        }
        if (view3 != null) {
            view3.measure(i, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingBottom), mode));
            measuredHeight2 = view3.getMeasuredHeight();
            paddingBottom += measuredHeight2;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        } else {
            measuredHeight2 = 0;
        }
        int i4 = size - paddingBottom;
        if (view2 != null) {
            int i5 = paddingBottom - iV;
            int iMin = Math.min(i4, measuredHeight);
            if (iMin > 0) {
                i4 -= iMin;
                iV += iMin;
            }
            view2.measure(i, View.MeasureSpec.makeMeasureSpec(iV, 1073741824));
            paddingBottom = i5 + view2.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        }
        if (view3 != null && i4 > 0) {
            view3.measure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight2 + i4, mode));
            paddingBottom = (paddingBottom - measuredHeight2) + view3.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        }
        int iMax = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt2.getMeasuredWidth());
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(getPaddingRight() + getPaddingLeft() + iMax, i, iCombineMeasuredStates), View.resolveSizeAndState(paddingBottom, i2, 0));
        if (mode2 != 1073741824) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt3 = getChildAt(i7);
                if (childAt3.getVisibility() != 8) {
                    ad7 ad7Var = (ad7) childAt3.getLayoutParams();
                    if (((LinearLayout.LayoutParams) ad7Var).width == -1) {
                        int i8 = ((LinearLayout.LayoutParams) ad7Var).height;
                        ((LinearLayout.LayoutParams) ad7Var).height = childAt3.getMeasuredHeight();
                        measureChildWithMargins(childAt3, View.MeasureSpec.makeMeasureSpec((((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - childAt3.getPaddingLeft()) - childAt3.getPaddingRight(), 1073741824), 0, i2, 0);
                        ((LinearLayout.LayoutParams) ad7Var).height = i8;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        wce wceVarE;
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        z(wceVarE);
    }

    public final void setNegativeColor(vce vceVar) {
        this.b.o1(this, o[1], vceVar);
    }

    public final void setNeutralColor(vce vceVar) {
        this.a.o1(this, o[0], vceVar);
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        setBackgroundColor(wceVar.m);
        DialogTitle dialogTitle = getDialogTitle();
        int i = wceVar.F;
        if (dialogTitle != null) {
            dialogTitle.setTextColor(i);
            nge ngeVar = jp2.a;
            nte.c.b(dialogTitle, yq4.b);
        }
        TextView dialogMessage = getDialogMessage();
        if (dialogMessage != null) {
            dialogMessage.setTextColor(i);
            nge ngeVar2 = jp2.a;
            nte.k.b(dialogMessage, yq4.b);
            dialogMessage.setMaxLines(100);
            dialogMessage.setSingleLine(false);
        }
        Button buttonPositive = getButtonPositive();
        if (buttonPositive != null) {
            buttonPositive.setTextColor(wceVar.k);
            nge ngeVar3 = jp2.a;
            nte.A.b(buttonPositive, yq4.b);
            buttonPositive.setLetterSpacing(0.0f);
        }
        Button buttonNegative = getButtonNegative();
        if (buttonNegative != null) {
            f(buttonNegative, wceVar);
        }
        Button buttonNeutral = getButtonNeutral();
        if (buttonNeutral != null) {
            g(buttonNeutral, wceVar);
        }
    }
}
