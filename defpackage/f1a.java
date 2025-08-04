package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class f1a extends ViewGroup {
    public static final /* synthetic */ k77[] D0 = {new hc9(f1a.class, "mode", "getMode()Lone/me/sdk/uikit/common/buttontool/OneMeButtonTool$Mode;"), c3d.g(m7c.a, f1a.class, "appearance", "getAppearance()Lone/me/sdk/uikit/common/buttontool/OneMeButtonTool$Appearance;"), new hc9(f1a.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;")};
    public int A0;
    public int B0;
    public int C0;
    public d1a a;
    public final e1a b;
    public final e1a c;
    public final e1a o;
    public final ec9 w0;
    public final ec9 x0;
    public final ec9 y0;
    public final Rect z0;

    public f1a(Context context) {
        super(context);
        this.b = new e1a(this, 0);
        this.c = new e1a(this, 1);
        this.o = new e1a(this, 2);
        this.w0 = new ec9(4);
        this.x0 = new ec9(4);
        this.y0 = new ec9();
        this.z0 = new Rect();
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
    }

    public static b1a a(f1a f1aVar, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            i = f1aVar.getChildCount();
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        b1a b1aVar = (b1a) f1aVar.getChildAt(i);
        if (b1aVar == null) {
            b1aVar = new b1a(f1aVar.getContext());
            if (z) {
                f1aVar.addViewInLayout(b1aVar, f1aVar.getChildCount(), new ViewGroup.LayoutParams(-2, -2));
            } else {
                f1aVar.addView(b1aVar);
            }
        }
        b1aVar.setId(wqb.oneme_buttonstack_more_btn);
        b1aVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        b1aVar.setMode(f1aVar.getMode());
        b1aVar.setAppearance(f1aVar.getAppearance());
        b1aVar.setCustomTheme(f1aVar.getCustomTheme());
        b1aVar.setText(xub.oneme_button_stack_more);
        b1aVar.setIcon(phc.p1);
        a24.Z(b1aVar, 300L, new eu5(19, f1aVar));
        return b1aVar;
    }

    public static final qgd c(c1a c1aVar) {
        int i = c1aVar.a;
        Integer num = c1aVar.b;
        return new qgd(i, num != null ? new hge(num.intValue()) : mge.a, c1aVar.c, c1aVar.d, c1aVar.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d2 -> B:36:0x00d4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.List r9, java.util.List r10, boolean r11) {
        /*
            r8 = this;
            ec9 r0 = r8.w0
            java.lang.Object[] r1 = r0.a
            int r2 = r0.b
            r3 = 0
            r4 = 0
            java.util.Arrays.fill(r1, r3, r2, r4)
            r0.b = r3
            ec9 r1 = r8.y0
            java.lang.Object[] r2 = r1.a
            int r5 = r1.b
            java.util.Arrays.fill(r2, r3, r5, r4)
            r1.b = r3
            r2 = r3
        L19:
            r4 = 4
            if (r2 >= r4) goto L89
            java.lang.Object r5 = defpackage.o23.Y(r2, r9)
            c1a r5 = (defpackage.c1a) r5
            if (r5 == 0) goto L89
            android.view.View r4 = r8.getChildAt(r2)
            b1a r4 = (defpackage.b1a) r4
            if (r4 != 0) goto L38
            b1a r4 = new b1a
            android.content.Context r6 = r8.getContext()
            r4.<init>(r6)
            r8.addView(r4)
        L38:
            int r6 = r5.a
            r4.setId(r6)
            android.view.ViewGroup$LayoutParams r6 = new android.view.ViewGroup$LayoutParams
            r7 = -2
            r6.<init>(r7, r7)
            r4.setLayoutParams(r6)
            r4.setVisibility(r3)
            boolean r6 = r5.f
            r4.setEnabled(r6)
            y0a r6 = r8.getMode()
            r4.setMode(r6)
            x0a r6 = r8.getAppearance()
            r4.setAppearance(r6)
            pda r6 = r8.getCustomTheme()
            r4.setCustomTheme(r6)
            java.lang.Integer r6 = r5.b
            if (r6 == 0) goto L6e
            int r6 = r6.intValue()
            r4.setText(r6)
        L6e:
            java.lang.Integer r6 = r5.d
            if (r6 == 0) goto L79
            int r6 = r6.intValue()
            r4.setIcon(r6)
        L79:
            xv5 r6 = new xv5
            r7 = 19
            r6.<init>(r8, r7, r5)
            defpackage.a24.a0(r4, r6)
            r0.b(r5)
            int r2 = r2 + 1
            goto L19
        L89:
            r0 = 1
            if (r2 != r4) goto L94
            int r5 = r9.size()
            if (r5 <= r4) goto L94
            r4 = r0
            goto L95
        L94:
            r4 = r3
        L95:
            boolean r5 = r10.isEmpty()
            r0 = r0 ^ r5
            if (r4 != 0) goto La3
            if (r0 == 0) goto L9f
            goto La3
        L9f:
            r9 = -1
            r8.A0 = r9
            goto Ld4
        La3:
            int r0 = r9.size()
            r4 = r2
        La8:
            if (r4 >= r0) goto Lb4
            java.lang.Object r5 = r9.get(r4)
            r1.b(r5)
            int r4 = r4 + 1
            goto La8
        Lb4:
            int r9 = r10.size()
            r0 = r3
        Lb9:
            if (r0 >= r9) goto Lc5
            java.lang.Object r4 = r10.get(r0)
            r1.b(r4)
            int r0 = r0 + 1
            goto Lb9
        Lc5:
            r9 = 2
            b1a r9 = a(r8, r2, r3, r9)
            r9.setVisibility(r3)
            r9.setEnabled(r11)
            r8.A0 = r2
        Ld2:
            int r2 = r2 + 1
        Ld4:
            int r9 = r8.getChildCount()
            if (r2 >= r9) goto Le6
            android.view.View r9 = r8.getChildAt(r2)
            if (r9 == 0) goto Ld2
            r10 = 8
            r9.setVisibility(r10)
            goto Ld2
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1a.b(java.util.List, java.util.List, boolean):void");
    }

    public final x0a getAppearance() {
        k77 k77Var = D0[1];
        return (x0a) this.c.b;
    }

    public final pda getCustomTheme() {
        k77 k77Var = D0[2];
        return (pda) this.o.b;
    }

    public final d1a getListener() {
        return this.a;
    }

    public final y0a getMode() {
        k77 k77Var = D0[0];
        return (y0a) this.b.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int iB = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int i6 = this.B0;
            if (i5 > this.C0 || i6 > i5) {
                n1g.D(childAt, iB, 0, 0, 12);
                iB = rf0.b(8, dh4.c().getDisplayMetrics().density, childAt.getMeasuredWidth(), iB);
            } else {
                n1g.C(childAt, 0, 0, 0, 0);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int i3 = 0;
        if (mode2 != Integer.MIN_VALUE && mode2 != 1073741824) {
            int childCount = getChildCount();
            int measuredWidth = 0;
            int iMax = 0;
            while (i3 < childCount) {
                View childAt = getChildAt(i3);
                childAt.measure(i, i2);
                measuredWidth += childAt.getMeasuredWidth();
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                i3++;
            }
            setMeasuredDimension((a24.X(8 * dh4.c().getDisplayMetrics().density) * (getChildCount() - 1)) + measuredWidth, iMax);
            return;
        }
        int childCount2 = getChildCount() - 1;
        while (true) {
            if (-1 >= childCount2) {
                childCount2 = -1;
                break;
            }
            View childAt2 = getChildAt(childCount2);
            if (childAt2 != null && childAt2.getVisibility() == 0) {
                break;
            } else {
                childCount2--;
            }
        }
        if (childCount2 == -1) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.B0 = -1;
        this.C0 = -1;
        ec9 ec9Var = this.x0;
        Arrays.fill(ec9Var.a, 0, ec9Var.b, (Object) null);
        ec9Var.b = 0;
        int i4 = childCount2 + 1;
        float f = 8;
        int iX = (size - (a24.X(dh4.c().getDisplayMetrics().density * f) * childCount2)) / i4;
        while (iX < a24.X(67 * dh4.c().getDisplayMetrics().density)) {
            int i5 = this.A0;
            boolean z = i5 == -1;
            if (i5 == -1) {
                this.A0 = getChildCount();
                a(this, 0, true, 1);
            }
            int i6 = this.C0;
            if (i6 == -1) {
                int i7 = this.A0;
                this.B0 = i7 - (z ? 2 : 1);
                this.C0 = i7 - (z ? 2 : 1);
            } else {
                this.B0 = i6 - (z ? 2 : 1);
            }
            ec9Var.a(0, this.w0.c(this.B0));
            int i8 = i4 - 1;
            int iX2 = (size - (a24.X(dh4.c().getDisplayMetrics().density * f) * (i4 - 2))) / i8;
            i4 = i8;
            iX = iX2;
        }
        int childCount3 = getChildCount();
        int iMax2 = 0;
        while (i3 < childCount3) {
            int i9 = this.B0;
            if (i3 > this.C0 || i9 > i3) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iX, 1073741824);
                View childAt3 = getChildAt(i3);
                childAt3.measure(iMakeMeasureSpec, i2);
                iMax2 = Math.max(iMax2, childAt3.getMeasuredHeight());
            }
            i3++;
        }
        setMeasuredDimension(size, Math.max(mode, iMax2));
    }

    public final void setAppearance(x0a x0aVar) {
        this.c.o1(this, D0[1], x0aVar);
    }

    public final void setCustomTheme(pda pdaVar) {
        this.o.o1(this, D0[2], pdaVar);
    }

    public final void setListener(d1a d1aVar) {
        this.a = d1aVar;
    }

    public final void setMode(y0a y0aVar) {
        this.b.o1(this, D0[0], y0aVar);
    }
}
