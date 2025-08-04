package ru.ok.tamtam.photoeditor.view.colorselector;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.d33;
import defpackage.dwb;
import defpackage.f33;

/* loaded from: classes2.dex */
public class ColorSelectorView extends RecyclerView {
    public final d33 Z1;
    public final int a2;

    public ColorSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a2 = 0;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, dwb.ColorSelectorView);
        this.a2 = typedArrayObtainStyledAttributes.getInt(dwb.ColorSelectorView_color_selector_orientation, 0);
        typedArrayObtainStyledAttributes.recycle();
        getContext();
        int i = this.a2;
        setLayoutManager(new LinearLayoutManager(i == 0 ? 0 : 1, i == 0));
        d33 d33Var = new d33(getContext(), this.a2);
        this.Z1 = d33Var;
        setAdapter(d33Var);
    }

    public void setColors(int[] iArr) {
        d33 d33Var = this.Z1;
        d33Var.X = iArr;
        d33Var.m();
    }

    public void setListener(f33 f33Var) {
        this.Z1.y0 = f33Var;
    }
}
