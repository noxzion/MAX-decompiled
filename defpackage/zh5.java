package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Spanned;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class zh5 implements Drawable.Callback {
    public final /* synthetic */ bi5 X;
    public final WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ArrayList o = new ArrayList();

    public zh5(bi5 bi5Var, WeakHashMap weakHashMap) {
        this.X = bi5Var;
        this.a = weakHashMap;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        bi5 bi5Var;
        boolean z;
        Object[] spans;
        AtomicBoolean atomicBoolean = this.c;
        int i = 0;
        int i2 = 1;
        if (atomicBoolean.compareAndSet(false, true)) {
            WeakHashMap weakHashMap = this.a;
            Set setKeySet = weakHashMap.keySet();
            ArrayList arrayList = this.o;
            Iterator it = setKeySet.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                bi5Var = this.X;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                TextView textView = (TextView) next;
                ArrayList arrayList2 = tge.a;
                CharSequence text = textView.getText();
                Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
                if (spanned == null || (spans = spanned.getSpans(0, textView.length(), bi5Var.getClass())) == null) {
                    z = false;
                } else {
                    for (Object obj : spans) {
                        if (obj == bi5Var) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                if (!z) {
                    arrayList.add(next);
                }
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                bi5Var.c((TextView) arrayList.get(i3));
            }
            arrayList.clear();
            for (TextView textView2 : weakHashMap.keySet()) {
                if (!Looper.getMainLooper().isCurrentThread()) {
                    Handler handler = textView2.getHandler();
                    if (handler != null) {
                        handler.postAtFrontOfQueue(new wh5(bi5Var, textView2, this, i));
                    } else {
                        textView2.post(new wh5(bi5Var, textView2, this, i2));
                    }
                } else if (bi5Var.b) {
                    afa.a(textView2, new wh5(textView2, textView2, bi5Var, this));
                } else {
                    textView2.invalidate();
                    atomicBoolean.set(false);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        bi5 bi5Var = this.X;
        boolean z = bi5Var.b;
        WeakHashMap weakHashMap = this.a;
        if (!z) {
            TextView textView = (TextView) o23.W(weakHashMap.keySet());
            if (textView != null) {
                textView.postDelayed(runnable, j - SystemClock.uptimeMillis());
                return;
            }
            return;
        }
        px4 px4Var = new px4(runnable, this, bi5Var, 4);
        this.b.put(runnable, px4Var);
        TextView textView2 = (TextView) o23.W(weakHashMap.keySet());
        if (textView2 != null) {
            textView2.postDelayed(px4Var, j - SystemClock.uptimeMillis());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        boolean z = this.X.b;
        WeakHashMap weakHashMap = this.a;
        if (!z) {
            for (TextView textView : weakHashMap.keySet()) {
                if (Looper.getMainLooper().isCurrentThread()) {
                    textView.removeCallbacks(runnable);
                } else {
                    Handler handler = textView.getHandler();
                    if (handler != null) {
                        handler.postAtFrontOfQueue(new xh5(textView, runnable, 0));
                    } else {
                        textView.post(new yh5(textView, runnable, 0));
                    }
                }
            }
            return;
        }
        Runnable runnable2 = (Runnable) this.b.remove(runnable);
        for (TextView textView2 : weakHashMap.keySet()) {
            if (Looper.getMainLooper().isCurrentThread()) {
                textView2.removeCallbacks(runnable2);
            } else {
                Handler handler2 = textView2.getHandler();
                if (handler2 != null) {
                    handler2.postAtFrontOfQueue(new xh5(textView2, runnable2, 1));
                } else {
                    textView2.post(new yh5(textView2, runnable2, 1));
                }
            }
        }
    }
}
