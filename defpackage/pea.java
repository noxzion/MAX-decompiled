package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class pea extends LinearLayout implements cxc {
    public final AppCompatTextView a;
    public final OneMeButton b;
    public final ArrayList c;
    public AnimatorSet o;
    public int w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public pea(Context context) {
        super(context, null);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(qhc.M0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView.setEllipsize(truncateAt);
        appCompatTextView.setTextColor(km4.y0.r(appCompatTextView).getText().e);
        appCompatTextView.setTextAlignment(5);
        appCompatTextView.setSingleLine();
        appCompatTextView.setEllipsize(truncateAt);
        appCompatTextView.setSingleLine();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 16;
        appCompatTextView.setLayoutParams(layoutParams);
        nte.x.b(appCompatTextView, yq4.b);
        this.a = appCompatTextView;
        OneMeButton oneMeButton = new OneMeButton(context, null);
        oneMeButton.setMode(u0a.o);
        oneMeButton.setSize(v0a.b);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setId(qhc.B0);
        oneMeButton.d(Integer.valueOf(phc.p0), true);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMarginEnd(a24.X(4 * dh4.c().getDisplayMetrics().density));
        oneMeButton.setLayoutParams(marginLayoutParams);
        this.b = oneMeButton;
        this.c = new ArrayList();
        this.w0 = 1;
        this.x0 = ez3.O(3, new my9(27));
        this.y0 = ez3.O(3, new my9(28));
        this.z0 = ez3.O(3, new t2a(context, 11));
        setElevation(dh4.c().getDisplayMetrics().density * 10.0f);
        setGravity(16);
        addView(oneMeButton);
        addView(appCompatTextView);
    }

    public static void d(pea peaVar, u16 u16Var, kea keaVar) {
        peaVar.getPopupWindow().dismiss();
        u16Var.invoke(Integer.valueOf(keaVar.a));
    }

    private final LinearInterpolator getAppearInterpolator() {
        return (LinearInterpolator) this.x0.getValue();
    }

    private final LinearInterpolator getDisappearInterpolator() {
        return (LinearInterpolator) this.y0.getValue();
    }

    private final PopupWindow getPopupWindow() {
        return (PopupWindow) this.z0.getValue();
    }

    @Override // defpackage.cxc
    public final void a() {
        this.w0 = 1;
        e(false);
    }

    @Override // defpackage.cxc
    public final boolean b() {
        return this.w0 == 2;
    }

    @Override // defpackage.cxc
    public final void c(String str, List list, s16 s16Var, u16 u16Var) {
        Collection<kea> collectionSingletonList;
        PopupWindow popupWindow;
        char c;
        OneMeButton oneMeButton;
        setSelectionTitle(str);
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
        arrayList.clear();
        List listN0 = o23.n0(list, 5);
        int size = list.size() - 5;
        if (size <= 0) {
            collectionSingletonList = hw4.a;
        } else if (size == 1) {
            collectionSingletonList = Collections.singletonList(o23.d0(list));
        } else {
            ArrayList arrayList2 = new ArrayList(size);
            if (list instanceof RandomAccess) {
                int size2 = list.size();
                for (int i = 5; i < size2; i++) {
                    arrayList2.add(list.get(i));
                }
            } else {
                ListIterator listIterator = list.listIterator(5);
                while (listIterator.hasNext()) {
                    arrayList2.add(listIterator.next());
                }
            }
            collectionSingletonList = arrayList2;
        }
        boolean z = false;
        if (!collectionSingletonList.isEmpty()) {
            b1b b1bVar = new b1b(getContext(), false);
            b1bVar.setId(qhc.J0);
            for (kea keaVar : collectionSingletonList) {
                a1b a1bVar = new a1b(b1bVar.getContext(), z);
                a1bVar.c(a1bVar, new hge(keaVar.b), null, true, true);
                a1bVar.b(Integer.valueOf(keaVar.c), Integer.valueOf(olb.global_icon_primary));
                a24.Z(a1bVar, 300L, new sx0(this, u16Var, keaVar, 2));
                b1bVar.addView(a1bVar, -1, -2);
                z = false;
            }
            popupWindow = getPopupWindow();
            popupWindow.setContentView(b1bVar);
        } else {
            popupWindow = null;
        }
        int i2 = 0;
        for (Object obj : listN0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                p23.G();
                throw null;
            }
            kea keaVar2 = (kea) obj;
            s0a s0aVar = s0a.o;
            v0a v0aVar = v0a.b;
            u0a u0aVar = u0a.o;
            if (i2 == 4 && (!collectionSingletonList.isEmpty())) {
                oneMeButton = new OneMeButton(getContext(), null);
                oneMeButton.setMode(u0aVar);
                oneMeButton.setSize(v0aVar);
                oneMeButton.setAppearance(s0aVar);
                oneMeButton.setId(qhc.I0);
                oneMeButton.d(Integer.valueOf(mnb.ic_more_vertical_filled_16), true);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMarginStart(a24.X(8 * dh4.c().getDisplayMetrics().density));
                oneMeButton.setLayoutParams(marginLayoutParams);
                a24.Z(oneMeButton, 300L, new eu5(21, popupWindow));
                c = 65534;
            } else {
                OneMeButton oneMeButton2 = new OneMeButton(getContext(), null);
                oneMeButton2.setMode(u0aVar);
                oneMeButton2.setSize(v0aVar);
                oneMeButton2.setAppearance(s0aVar);
                oneMeButton2.setId(qhc.C0);
                oneMeButton2.d(Integer.valueOf(keaVar2.c), true);
                c = 65534;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams2.setMarginStart(a24.X(8 * dh4.c().getDisplayMetrics().density));
                oneMeButton2.setLayoutParams(marginLayoutParams2);
                a24.Z(oneMeButton2, 300L, new xv5(u16Var, 20, keaVar2));
                oneMeButton = oneMeButton2;
            }
            arrayList.add(oneMeButton);
            x87.H(oneMeButton, a24.X(40 * dh4.c().getDisplayMetrics().density), a24.X(52 * dh4.c().getDisplayMetrics().density));
            addView(oneMeButton);
            i2 = i3;
        }
        if (this.w0 == 2) {
            return;
        }
        this.w0 = 2;
        setCloseListener(new zu4(this, 28, s16Var));
        e(true);
    }

    public final void e(boolean z) {
        AnimatorSet animatorSet = this.o;
        if (animatorSet != null) {
            vx3.f(animatorSet);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        float alpha = getAlpha();
        float f = z ? 1.0f : 0.0f;
        long jAbs = 200;
        if (alpha != 0.0f && alpha != 1.0f) {
            jAbs = (long) (Math.abs(alpha - f) * 200);
        }
        animatorSet2.setDuration(jAbs);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<pea, Float>) View.ALPHA, alpha, f);
        objectAnimatorOfFloat.setInterpolator(z ? getAppearInterpolator() : getDisappearInterpolator());
        objectAnimatorOfFloat.addListener(new tf2(this, alpha, z));
        boolean z2 = !z;
        final float f2 = z2 ? 1.0f : 0.0f;
        final LinearInterpolator appearInterpolator = z2 ? getAppearInterpolator() : getDisappearInterpolator();
        animatorSet2.playTogether(o23.j0(myc.U(new vqe(myc.L(new es(8, (ViewGroup) getParent()), new e98(11, this)), new u16() { // from class: oea
            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                View view = (View) obj;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), f2);
                objectAnimatorOfFloat2.setInterpolator(appearInterpolator);
                return objectAnimatorOfFloat2;
            }
        })), objectAnimatorOfFloat));
        animatorSet2.start();
        this.o = animatorSet2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return super.onTouchEvent(motionEvent);
        }
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View view = (View) it.next();
            TouchDelegate touchDelegate = view.getTouchDelegate();
            if (touchDelegate != null && touchDelegate.onTouchEvent(motionEvent)) {
                if (motionEvent.getAction() == 1) {
                    view.performClick();
                }
            }
        }
        return true;
    }

    public final void setCloseListener(s16 s16Var) {
        a24.Z(this.b, 300L, new q6(17, s16Var));
    }

    public final void setSelectionTitle(String str) {
        this.a.setText(str);
    }
}
