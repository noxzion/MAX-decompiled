package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.jm8;
import defpackage.pl8;

/* loaded from: classes.dex */
public class NavigationMenuView extends RecyclerView implements jm8 {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setLayoutManager(new LinearLayoutManager(1, false));
    }

    @Override // defpackage.jm8
    public final void b(pl8 pl8Var) {
    }

    public int getWindowAnimations() {
        return 0;
    }
}
