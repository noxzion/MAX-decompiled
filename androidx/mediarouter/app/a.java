package androidx.mediarouter.app;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import defpackage.afc;
import defpackage.oha;
import defpackage.xb8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Map a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ d c;

    public a(d dVar, HashMap map, HashMap map2) {
        this.c = dVar;
        this.a = map;
        this.b = map2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Map map;
        Map map2;
        oha ohaVar;
        xb8 xb8Var;
        d dVar = this.c;
        dVar.S0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = dVar.V0;
        if (hashSet == null || dVar.W0 == null) {
            return;
        }
        int size = hashSet.size() - dVar.W0.size();
        b bVar = new b(dVar);
        int firstVisiblePosition = dVar.S0.getFirstVisiblePosition();
        int i = 0;
        boolean z = false;
        while (true) {
            int childCount = dVar.S0.getChildCount();
            map = this.a;
            map2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = dVar.S0.getChildAt(i);
            xb8 xb8Var2 = (xb8) dVar.T0.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) map.get(xb8Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (dVar.c1 * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            HashSet hashSet2 = dVar.V0;
            if (hashSet2 == null || !hashSet2.contains(xb8Var2)) {
                xb8Var = xb8Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                xb8Var = xb8Var2;
                alphaAnimation.setDuration(dVar.w1);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(dVar.v1);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(dVar.y1);
            if (!z) {
                animationSet.setAnimationListener(bVar);
                z = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            xb8 xb8Var3 = xb8Var;
            map.remove(xb8Var3);
            map2.remove(xb8Var3);
            i++;
        }
        for (Map.Entry entry : map2.entrySet()) {
            xb8 xb8Var4 = (xb8) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(xb8Var4);
            if (dVar.W0.contains(xb8Var4)) {
                ohaVar = new oha(bitmapDrawable, rect2);
                ohaVar.h = 1.0f;
                ohaVar.i = 0.0f;
                ohaVar.e = dVar.x1;
                ohaVar.d = dVar.y1;
            } else {
                int i3 = dVar.c1 * size;
                oha ohaVar2 = new oha(bitmapDrawable, rect2);
                ohaVar2.g = i3;
                ohaVar2.e = dVar.v1;
                ohaVar2.d = dVar.y1;
                ohaVar2.m = new afc(dVar, xb8Var4, false);
                dVar.X0.add(xb8Var4);
                ohaVar = ohaVar2;
            }
            dVar.S0.a.add(ohaVar);
        }
    }
}
