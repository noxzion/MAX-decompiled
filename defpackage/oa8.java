package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.mediarouter.app.OverlayListView;
import androidx.mediarouter.app.a;
import androidx.mediarouter.app.c;
import androidx.mediarouter.app.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class oa8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ d b;

    public oa8(d dVar, boolean z) {
        this.b = dVar;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iL;
        HashMap map;
        HashMap map2;
        Bitmap bitmap;
        d dVar = this.b;
        dVar.H0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (dVar.t1) {
            dVar.u1 = true;
            return;
        }
        int i = dVar.O0.getLayoutParams().height;
        d.o(dVar.O0, -1);
        dVar.u(dVar.i());
        View decorView = dVar.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(dVar.getWindow().getAttributes().width, 1073741824), 0);
        d.o(dVar.O0, i);
        if (!(dVar.I0.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) dVar.I0.getDrawable()).getBitmap()) == null) {
            iL = 0;
        } else {
            iL = dVar.l(bitmap.getWidth(), bitmap.getHeight());
            dVar.I0.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int iM = dVar.m(dVar.i());
        int size = dVar.U0.size();
        boolean zN = dVar.n();
        xb8 xb8Var = dVar.x0;
        int size2 = zN ? Collections.unmodifiableList(xb8Var.u).size() * dVar.c1 : 0;
        if (size > 0) {
            size2 += dVar.e1;
        }
        int iMin = Math.min(size2, dVar.d1);
        if (!dVar.s1) {
            iMin = 0;
        }
        int iMax = Math.max(iL, iMin) + iM;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height() - (dVar.G0.getMeasuredHeight() - dVar.H0.getMeasuredHeight());
        if (iL <= 0 || iMax > iHeight) {
            if (dVar.O0.getMeasuredHeight() + dVar.S0.getLayoutParams().height >= dVar.H0.getMeasuredHeight()) {
                dVar.I0.setVisibility(8);
            }
            iMax = iMin + iM;
            iL = 0;
        } else {
            dVar.I0.setVisibility(0);
            d.o(dVar.I0, iL);
        }
        if (!dVar.i() || iMax > iHeight) {
            dVar.P0.setVisibility(8);
        } else {
            dVar.P0.setVisibility(0);
        }
        dVar.u(dVar.P0.getVisibility() == 0);
        int iM2 = dVar.m(dVar.P0.getVisibility() == 0);
        int iMax2 = Math.max(iL, iMin) + iM2;
        if (iMax2 > iHeight) {
            iMin -= iMax2 - iHeight;
        } else {
            iHeight = iMax2;
        }
        dVar.O0.clearAnimation();
        dVar.S0.clearAnimation();
        dVar.H0.clearAnimation();
        boolean z = this.a;
        if (z) {
            dVar.h(dVar.O0, iM2);
            dVar.h(dVar.S0, iMin);
            dVar.h(dVar.H0, iHeight);
        } else {
            d.o(dVar.O0, iM2);
            d.o(dVar.S0, iMin);
            d.o(dVar.H0, iHeight);
        }
        d.o(dVar.F0, rect.height());
        List listUnmodifiableList = Collections.unmodifiableList(xb8Var.u);
        if (listUnmodifiableList.isEmpty()) {
            dVar.U0.clear();
            dVar.T0.notifyDataSetChanged();
            return;
        }
        if (new HashSet(dVar.U0).equals(new HashSet(listUnmodifiableList))) {
            dVar.T0.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = dVar.S0;
            c cVar = dVar.T0;
            map = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i2 = 0; i2 < overlayListView.getChildCount(); i2++) {
                Object item = cVar.getItem(firstVisiblePosition + i2);
                View childAt = overlayListView.getChildAt(i2);
                map.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            map = null;
        }
        if (z) {
            OverlayListView overlayListView2 = dVar.S0;
            c cVar2 = dVar.T0;
            map2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView2.getChildCount(); i3++) {
                Object item2 = cVar2.getItem(firstVisiblePosition2 + i3);
                View childAt2 = overlayListView2.getChildAt(i3);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(bitmapCreateBitmap));
                map2.put(item2, new BitmapDrawable(dVar.y0.getResources(), bitmapCreateBitmap));
            }
        } else {
            map2 = null;
        }
        ArrayList arrayList = dVar.U0;
        HashSet hashSet = new HashSet(listUnmodifiableList);
        hashSet.removeAll(arrayList);
        dVar.V0 = hashSet;
        HashSet hashSet2 = new HashSet(dVar.U0);
        hashSet2.removeAll(listUnmodifiableList);
        dVar.W0 = hashSet2;
        dVar.U0.addAll(0, dVar.V0);
        dVar.U0.removeAll(dVar.W0);
        dVar.T0.notifyDataSetChanged();
        if (z && dVar.s1) {
            if (dVar.W0.size() + dVar.V0.size() > 0) {
                dVar.S0.setEnabled(false);
                dVar.S0.requestLayout();
                dVar.t1 = true;
                dVar.S0.getViewTreeObserver().addOnGlobalLayoutListener(new a(dVar, map, map2));
                return;
            }
        }
        dVar.V0 = null;
        dVar.W0 = null;
    }
}
