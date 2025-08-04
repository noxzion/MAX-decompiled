package ru.ok.tamtam.messages.scheduled;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import defpackage.db4;
import defpackage.e04;
import defpackage.ez6;
import defpackage.fja;
import defpackage.gwf;
import defpackage.he6;
import defpackage.lp;
import defpackage.lrb;
import defpackage.omb;
import defpackage.r7e;
import defpackage.rjd;
import defpackage.t6c;
import defpackage.wce;
import defpackage.x6c;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lru/ok/tamtam/messages/scheduled/SliderLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "rjd", "scheduled-send-picker-dialog_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SliderLayoutManager extends LinearLayoutManager {
    public final rjd E;
    public RecyclerView F;
    public final int G;
    public final float H;
    public final float I;
    public final int J;
    public final e04 K;

    public SliderLayoutManager(Context context, rjd rjdVar) throws Resources.NotFoundException {
        this.E = rjdVar;
        this.G = context.getResources().getInteger(lrb.picker_min_distance);
        int i = omb.picker_scale_factor;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i, typedValue, true);
        this.H = typedValue.getFloat();
        int i2 = omb.picker_min_scale_factor;
        TypedValue typedValue2 = new TypedValue();
        context.getResources().getValue(i2, typedValue2, true);
        this.I = typedValue2.getFloat();
        this.J = context.getResources().getDimensionPixelSize(omb.date_picker_selection_rect_offset) * 2;
        this.K = new e04(0);
        o1(1);
    }

    @Override // androidx.recyclerview.widget.a
    public final void W(RecyclerView recyclerView) {
        this.F = recyclerView;
        this.K.a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void j0(t6c t6cVar, x6c x6cVar) {
        super.j0(t6cVar, x6cVar);
        t1();
    }

    @Override // androidx.recyclerview.widget.a
    public final void n0(int i) {
        int iS;
        RecyclerView recyclerView = this.F;
        if (recyclerView != null && i == 0) {
            int height = recyclerView.getHeight();
            int height2 = recyclerView.getHeight() / 2;
            Iterator it = gwf.S(0, recyclerView.getChildCount()).iterator();
            int i2 = -1;
            while (((ez6) it).c) {
                int iA = ((ez6) it).a();
                View childAt = recyclerView.getChildAt(iA);
                int iAbs = Math.abs((((a.z(childAt) - a.F(childAt)) / 2) + a.F(childAt)) - height2);
                if (iA != recyclerView.getChildCount() - 1) {
                    if (iAbs < height) {
                        iS = RecyclerView.S(childAt);
                        i2 = iS;
                        height = iAbs;
                    }
                } else if (iAbs <= height) {
                    iS = RecyclerView.S(childAt);
                    i2 = iS;
                    height = iAbs;
                }
            }
            rjd rjdVar = this.E;
            if (rjdVar != null) {
                rjdVar.a(i2);
            }
        }
    }

    public final void t1() {
        wce wceVarE;
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = recyclerView.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        float f = (this.J * 1.05f) / 2.0f;
        float f2 = this.o / 2;
        float f3 = f2 - f;
        float f4 = f + f2;
        HashSet hashSet = new HashSet();
        Iterator it = gwf.S(0, w()).iterator();
        while (((ez6) it).c) {
            View viewV = v(((ez6) it).a());
            AppCompatTextView appCompatTextView = viewV instanceof AppCompatTextView ? (AppCompatTextView) viewV : null;
            if (appCompatTextView != null) {
                float height = (appCompatTextView.getHeight() / 2.0f) + appCompatTextView.getY();
                if (!hashSet.contains(appCompatTextView.getText()) && appCompatTextView.getTop() >= f3 && appCompatTextView.getBottom() <= f4) {
                    hashSet.add(appCompatTextView.getText());
                    lp.K(appCompatTextView, he6.CLOCK_TICK);
                }
                boolean z = Math.abs(height - f2) <= ((float) this.G);
                float fSqrt = z ? 1.0f : 1 - (((float) Math.sqrt(r9 / this.o)) * this.H);
                float f5 = this.I;
                if (fSqrt < f5) {
                    fSqrt = f5;
                }
                appCompatTextView.setScaleX(fSqrt);
                appCompatTextView.setScaleY(fSqrt);
                appCompatTextView.setTextColor(z ? wceVarE.F : wceVarE.M);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int z0(int i, t6c t6cVar, x6c x6cVar) {
        if (this.p != 1) {
            return 0;
        }
        int iZ0 = super.z0(i, t6cVar, x6cVar);
        if (iZ0 != 0) {
            t1();
        }
        return iZ0;
    }
}
