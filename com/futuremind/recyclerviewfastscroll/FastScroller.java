package com.futuremind.recyclerviewfastscroll;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.cob;
import defpackage.gq3;
import defpackage.ka4;
import defpackage.ly4;
import defpackage.mpc;
import defpackage.mt3;
import defpackage.r85;
import defpackage.um4;
import defpackage.wmb;
import defpackage.xlb;
import defpackage.xrb;
import defpackage.yvb;

/* loaded from: classes.dex */
public class FastScroller extends LinearLayout {
    public static final /* synthetic */ int F0 = 0;
    public int A0;
    public int B0;
    public int C0;
    public boolean D0;
    public mpc E0;
    public final ly4 a;
    public RecyclerView b;
    public View c;
    public View o;
    public TextView w0;
    public int x0;
    public int y0;
    public int z0;

    public FastScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new ly4(this);
        setClipChildren(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yvb.fastscroll__fastScroller, xlb.fastscroll__style, 0);
        try {
            this.z0 = typedArrayObtainStyledAttributes.getColor(yvb.fastscroll__fastScroller_fastscroll__bubbleColor, -1);
            this.y0 = typedArrayObtainStyledAttributes.getColor(yvb.fastscroll__fastScroller_fastscroll__handleColor, -1);
            this.A0 = typedArrayObtainStyledAttributes.getResourceId(yvb.fastscroll__fastScroller_fastscroll__bubbleTextAppearance, -1);
            typedArrayObtainStyledAttributes.recycle();
            this.C0 = getVisibility();
            setViewProvider(new ka4());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecyclerViewPosition(float f) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            return;
        }
        int iJ = recyclerView.getAdapter().j();
        this.b.x0((int) Math.min(Math.max(0.0f, (int) (f * iJ)), iJ - 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            f6c r0 = r0.getAdapter()
            if (r0 == 0) goto L68
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            f6c r0 = r0.getAdapter()
            int r0 = r0.j()
            if (r0 == 0) goto L68
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            if (r0 == 0) goto L68
            boolean r0 = r3.c()
            if (r0 == 0) goto L41
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            android.view.View r0 = r0.getChildAt(r1)
            int r0 = r0.getHeight()
            androidx.recyclerview.widget.RecyclerView r2 = r3.b
            f6c r2 = r2.getAdapter()
            int r2 = r2.j()
            int r2 = r2 * r0
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            int r0 = r0.getHeight()
            if (r2 > r0) goto L5f
            goto L68
        L41:
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            android.view.View r0 = r0.getChildAt(r1)
            int r0 = r0.getWidth()
            androidx.recyclerview.widget.RecyclerView r2 = r3.b
            f6c r2 = r2.getAdapter()
            int r2 = r2.j()
            int r2 = r2 * r0
            androidx.recyclerview.widget.RecyclerView r0 = r3.b
            int r0 = r0.getWidth()
            if (r2 > r0) goto L5f
            goto L68
        L5f:
            int r0 = r3.C0
            if (r0 == 0) goto L64
            goto L68
        L64:
            super.setVisibility(r1)
            goto L6c
        L68:
            r0 = 4
            super.setVisibility(r0)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.futuremind.recyclerviewfastscroll.FastScroller.b():void");
    }

    public final boolean c() {
        return this.B0 == 1;
    }

    public mpc getViewProvider() {
        return this.E0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float width;
        int width2;
        View view;
        Drawable background;
        TextView textView;
        Drawable background2;
        super.onLayout(z, i, i2, i3, i4);
        this.o.setOnTouchListener(new r85(0, this));
        ka4 ka4Var = (ka4) this.E0;
        if (ka4Var.a.c()) {
            width = ka4Var.d.getHeight() / 2.0f;
            width2 = ka4Var.c.getHeight();
        } else {
            width = ka4Var.d.getWidth() / 2.0f;
            width2 = ka4Var.c.getWidth();
        }
        this.x0 = (int) (width - width2);
        int i5 = this.z0;
        if (i5 != -1 && (background2 = (textView = this.w0).getBackground()) != null) {
            um4.g(background2.mutate(), i5);
            textView.setBackground(background2);
        }
        int i6 = this.y0;
        if (i6 != -1 && (background = (view = this.o).getBackground()) != null) {
            um4.g(background.mutate(), i6);
            view.setBackground(background);
        }
        int i7 = this.A0;
        if (i7 != -1) {
            this.w0.setTextAppearance(i7);
        }
        if (isInEditMode()) {
            return;
        }
        this.a.c(this.b);
    }

    public void setBubbleColor(int i) {
        this.z0 = i;
        invalidate();
    }

    public void setBubbleTextAppearance(int i) {
        this.A0 = i;
        invalidate();
    }

    public void setHandleColor(int i) {
        this.y0 = i;
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        this.B0 = i;
        super.setOrientation(i == 0 ? 1 : 0);
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.b = recyclerView;
        recyclerView.getAdapter();
        recyclerView.m(this.a);
        b();
        recyclerView.setOnHierarchyChangeListener(new mt3(1, this));
    }

    public void setScrollerPosition(float f) {
        if (c()) {
            this.c.setY(Math.min(Math.max(0.0f, ((getHeight() - this.o.getHeight()) * f) + this.x0), getHeight() - this.c.getHeight()));
            this.o.setY(Math.min(Math.max(0.0f, f * (getHeight() - this.o.getHeight())), getHeight() - this.o.getHeight()));
            return;
        }
        this.c.setX(Math.min(Math.max(0.0f, ((getWidth() - this.o.getWidth()) * f) + this.x0), getWidth() - this.c.getWidth()));
        this.o.setX(Math.min(Math.max(0.0f, f * (getWidth() - this.o.getWidth())), getWidth() - this.o.getWidth()));
    }

    public void setViewProvider(mpc mpcVar) {
        removeAllViews();
        this.E0 = mpcVar;
        mpcVar.a = this;
        ka4 ka4Var = (ka4) mpcVar;
        View viewInflate = LayoutInflater.from(ka4Var.a.getContext()).inflate(xrb.fastscroll__default_bubble, (ViewGroup) this, false);
        ka4Var.c = viewInflate;
        this.c = viewInflate;
        ka4Var.d = new View(ka4Var.a.getContext());
        int dimensionPixelSize = ka4Var.a.c() ? 0 : ka4Var.a.getContext().getResources().getDimensionPixelSize(wmb.fastscroll__handle_inset);
        int dimensionPixelSize2 = ka4Var.a.c() ? ka4Var.a.getContext().getResources().getDimensionPixelSize(wmb.fastscroll__handle_inset) : 0;
        ka4Var.d.setBackground(new InsetDrawable(gq3.b(ka4Var.a.getContext(), cob.fastscroll__default_handle), dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize));
        ka4Var.d.setLayoutParams(new ViewGroup.LayoutParams(ka4Var.a.getContext().getResources().getDimensionPixelSize(ka4Var.a.c() ? wmb.fastscroll__handle_clickable_width : wmb.fastscroll__handle_height), ka4Var.a.getContext().getResources().getDimensionPixelSize(ka4Var.a.c() ? wmb.fastscroll__handle_height : wmb.fastscroll__handle_clickable_width)));
        this.o = ka4Var.d;
        this.w0 = (TextView) ka4Var.c;
        addView(this.c);
        addView(this.o);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.C0 = i;
        b();
    }
}
